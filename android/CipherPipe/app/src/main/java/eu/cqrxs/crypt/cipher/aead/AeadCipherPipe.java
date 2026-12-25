/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.*;
import eu.cqrxs.crypt.cipher.block.BlockCipherBC;
import eu.cqrxs.crypt.cipher.block.JAes;
import eu.cqrxs.crypt.cipher.block.ZenMatrix;
import eu.cqrxs.crypt.cipher.block.ZenMatrix3;
import eu.cqrxs.crypt.cipher.stream.StreamCipherBC;
import eu.cqrxs.crypt.encoding.EncodeEnum;
import eu.cqrxs.crypt.hash.KeyHash;
import eu.cqrxs.gui.ImageHelper;
import eu.cqrxs.util.CException;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.zip.ZipType;
import org.bouncycastle.crypto.InvalidCipherTextException;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;


/**
 * CipherPipe is symmetric block cipher encryption and decryption pipe line
 */
public class AeadCipherPipe  extends CipherPipe {


    protected AeadCipherEnum[] inAeadPipe;


    public AeadCipherEnum[] getAeadInPipe() { return inAeadPipe; }

    public AeadCipherEnum[] getAeadOutPipe() {
        AeadCipherEnum[] outEnums = new AeadCipherEnum[inAeadPipe.length];
        int outIdx = 0;
        for (int i = inPipe.length - 1; i >= 0; i--)
            outEnums[outIdx++] = inAeadPipe[i];

        return outEnums;
    }

    public String getPipeString() {
        String pipeString = "";
        for (AeadCipherEnum cipher : inAeadPipe)
            pipeString = pipeString + cipher.getCipherChar();
        return pipeString;
    }

    /**
     * parameterless constructor of CipherPipe
     */
    public AeadCipherPipe() {
        cipherKey = ""; //
        cipherHash = "";
        inAeadPipe = new AeadCipherEnum[0];
        encodeType = EncodeEnum.Base64;
        zType = ZipType.None;
        kHash = KeyHash.Hex;
        cMode2 = CipherMode2.ECB;
    }

    /**
     * CipherPipe constructor with following parameters
     * @param cipherEnums an array of {@link AeadCipherEnum}
     * @param maxpipe maximum pipeline size {@link Constants}.MAX_PIPE_LEN
     * @param encType {@link EncodeEnum}
     * @param zpType {@link ZipType}
     * @param kh {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     */
    public AeadCipherPipe(AeadCipherEnum[] cipherEnums,
                          int maxpipe,
                          EncodeEnum encType,
                          ZipType zpType,
                          KeyHash kh,
                          CipherMode2 cmode2) {

        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        int isize = Math.min(((int)cipherEnums.length), ((int)maxpipe));
        inAeadPipe = new AeadCipherEnum[isize];
        for (int ib = 0; (ib < cipherEnums.length && ib < isize); ib++) {
            inAeadPipe[ib] = cipherEnums[ib];
        }
        // System.arraycopy(cipherEnums, 0, inPipe, 0, isize);

        cMode2 = cmode2;
        encodeType = encType;
        zType = zpType;
        kHash = kh;
    }

    /**
     *  CipherPipe constructor with an array of String[] cipherAlgos as inpipe
     * @param cipherAlgos array of String[] as inpipe
     * @param maxpipe maximum length {@link Constants}
     * @param encType {@link EncodeEnum}
     * @param zpType {@link ZipType}
     * @param kh {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * */
    public AeadCipherPipe(String[] cipherAlgos, int maxpipe,
                          EncodeEnum encType,
                          ZipType zpType,
                          KeyHash kh,
                          CipherMode2 cmode2) {

        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        List<AeadCipherEnum> cipherEnums = new ArrayList<AeadCipherEnum>();
        int cnt = 0;
        for (String algo : cipherAlgos) {
            if (algo != null && algo.length() > 0) {
                AeadCipherEnum cipherAlgo = AeadCipherEnum.AesCcm;
                cipherAlgo = AeadCipherEnum.valueOf(algo);
                cipherEnums.add(cipherAlgo);

                if (++cnt > maxpipe)
                    break;
            }
        }

        inAeadPipe = cipherEnums.toArray(AeadCipherEnum[]::new);
        cMode2 = cmode2;
        encodeType = encType;
        kHash = kh;
        zType = zpType;
    }


    /**
     * CipherPipe ctor with array of user key bytes
     * @param keyBytes user key bytes
     * @param maxpipe maximum length {@link Constants}.MAX_PIPE_LEN
     * @param encType {@link EncodeEnum}
     * @param zpType {@link ZipType}
     * @param kh {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     */
    public AeadCipherPipe(byte[] keyBytes,
                          int maxpipe,
                          EncodeEnum encType,
                          ZipType zpType,
                          KeyHash kh,
                          CipherMode2 cmode2,
                          boolean otherCiphers) {
        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        String dmsg = "";
        short scnt = 0;
        int modulo = AeadCipherEnum.getNames().length;

		List<AeadCipherEnum> pipeList = new ArrayList<AeadCipherEnum>();
        HashSet<Byte> hashBytes = new HashSet<Byte>();

        for (int i = 0; i < keyBytes.length && pipeList.size() < maxpipe; i++) {
            byte bb = (byte)((int)((int)keyBytes[i] % modulo));
            Byte cb = Byte.valueOf(bb);
            if (hashBytes.contains(cb))
                bb = (byte)((int)(cb + Math.pow(2, i) + keyBytes.length) % modulo);
            if (hashBytes.contains(cb))
                bb = (byte)((int)(cb + Math.pow(3, i) + keyBytes.length) % modulo);

            hashBytes.add(cb);
            AeadCipherEnum cipherEnm = AeadCipherEnum.getByteCipherDict().get(cb);
            dmsg += "keybyts[" + i + "]="+ keyBytes[i] + " byte bb = " + (int)bb + " CipherEnum: " + cipherEnm.getName() + "\n \t";
            pipeList.add(cipherEnm);
        }
        if (dmsg != null && !dmsg.isEmpty() && !dmsg.isBlank())
            DbgWriter.dbgmsg(dmsg, 2, false);

        try {
            inAeadPipe = new AeadCipherEnum[pipeList.size()];
            inAeadPipe = pipeList.toArray(AeadCipherEnum[]::new);
        } catch (Exception ex) {
            inAeadPipe = new AeadCipherEnum[pipeList.size()];
            for (int ib = 0; ib < pipeList.size(); ib++) {
                inAeadPipe[ib] = pipeList.get(ib);
            }
        }
        cMode2 = cmode2;
        zType = zpType;
        encodeType = encType;
        kHash = kh;
    }

    /**
     * Constructs a CipherPipe from key and hash
     * @param key users secret key per default email address
     * @param hash hashed users secret key
     * @param encType {@link EncodeEnum}
     * @param zpType {@link ZipType}
     * @param kh {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     */
    public AeadCipherPipe(String key, String hash,
                          EncodeEnum encType, ZipType zpType,
                          KeyHash kh, CipherMode2 cmode2,
                          boolean includeStreamCiphers) {

        this(CryptHelper.getKeyBytesSimple(key, hash, 16),
                Constants.MAX_PIPE_LEN, encType, zpType, kh, cmode2, includeStreamCiphers);
        cipherKey = key;
        cipherHash = hash;
    }

    /**
     * constructor with single users key argument
     * all other parameters are set to default
     * @param key only users secret key
     */
    public AeadCipherPipe(String key, boolean includeStreamCiphers) {
        this(key, KeyHash.Hex.hash(key), EncodeEnum.Base64, ZipType.None, KeyHash.Hex,
                CipherMode2.ECB, includeStreamCiphers);
        cipherKey = key;
    }
    /*
        /// <summary>
        /// ToJson
        /// </summary>
        /// <returns>serialized String</returns>
    public String ToJson() => JsonConvert.SerializeObject(this, Formatting.Indented);

        /// <summary>
        /// FromJson
        /// </summary>
        /// <param name="json">serialized json</param>
        /// <returns><see cref="CipherPipe"/></returns>
        public CipherPipe FromJson(String json)
        {
            CipherPipe pipe = JsonConvert.DeserializeObject<CipherPipe>(json);
            if (pipe == null)
            {
                this.inPipe = pipe.InPipe;
                this.encodeType = pipe.EncodeType;
                this.kHash = pipe.KHash;
                this.zType = pipe.ZType;
                this.cipherKey = pipe.cipherKey;
                this.cipherHash = pipe.cipherHash;
            }
            return pipe;
        }
        */



    /**
     *  Generic encrypt bytes to bytes
     * @param inBytes array of bytes
     * @param aeadCipherAlgo {@link AeadCipherEnum}
     * @param secretKey users secret key for encryption
     * @param hashedKey users key hashed
     * @param cmode2 {@link CipherMode2}
     * @return byte array of encrypted bytes
     */
    public static byte[] encryptBytesFast(
            byte[] inBytes,
            AeadCipherEnum aeadCipherAlgo,
            String secretKey, String hashedKey,
            KeyHash keyHash,
            CipherMode2 cmode2)
        throws InvalidCipherTextException {

        if (secretKey == null || secretKey.length() < 1)
            throw new IllegalArgumentException("seretkey");
        if (hashedKey == null || hashedKey.length() == 0)
            hashedKey = "";
            // throw new IllegalArgumentException("hashedKey");

        byte[] encryptBytes = inBytes;
        CryptParams cpParams = new CryptParams(aeadCipherAlgo, secretKey, hashedKey, keyHash, cmode2);
        DbgWriter.msg(String.format("Now algo is %s ", aeadCipherAlgo.toString()), false);

        if (aeadCipherAlgo == AeadCipherEnum.AesCcm ||
                aeadCipherAlgo == AeadCipherEnum.AesGcm ||
                aeadCipherAlgo == AeadCipherEnum.Ascon ||
                aeadCipherAlgo == AeadCipherEnum.AsconAead128 ||
                aeadCipherAlgo == AeadCipherEnum.ChachaPoly) {

            encryptBytes = new AeadCipher(cpParams, true).encrypt(inBytes);
        }

        return encryptBytes;
    }


    /**
     * Generic decrypt bytes to bytes
     * @param cipherBytes enrypted bytes
     * @param aeadCpherAlgo {@link AeadCipherEnum}
     * @param secretKey users secret key
     * @param hash users key hashed
     * @param cmode2 {@link CipherMode2}
     * @return decrypted bytes for one cipher algo
     */
    public static byte[] decryptBytesFast(
            byte[] cipherBytes,
            AeadCipherEnum aeadCpherAlgo,
            String secretKey,
            String hash,
            KeyHash keyHash,
            CipherMode2 cmode2)
            throws InvalidCipherTextException {
        if (secretKey == null || secretKey.length() == 0)
            throw new IllegalArgumentException("seretkey");
        if (hash == null || hash.length() == 0)
            hash = "";
            // throw new IllegalArgumentException("hash");

        byte[] decryptBytes = cipherBytes;
        CryptParams cpParams = new CryptParams(aeadCpherAlgo, secretKey, hash, keyHash, cmode2);
        DbgWriter.msg(String.format("Now algo is %s ", aeadCpherAlgo.toString()), false);

        if (aeadCpherAlgo == AeadCipherEnum.AesCcm ||
                aeadCpherAlgo == AeadCipherEnum.AesGcm ||
                aeadCpherAlgo == AeadCipherEnum.Ascon ||
                aeadCpherAlgo == AeadCipherEnum.AsconAead128 ||
                aeadCpherAlgo == AeadCipherEnum.ChachaPoly) {

            decryptBytes = new AeadCipher(cpParams, false).decrypt(cipherBytes);
        }

        return decryptBytes; // TODO: EnDeCodeHelper.GetBytesTrimNulls(decryptBytes);
    }


    /**
     * merryGoRoundEncrpyt starts merry to go arround from left to right in clock hour cycle
     * @param inBytes plain byte[] to encrypt
     * @param secretKey user secret key to use for all symmetric cipher algorithms in the pipe
     * @param hashIv hash key iv relational to secret key
     * @param cmode2 {@link CipherMode2}
     * @return encrypted byte[]
     */
    public byte[] merryGoRoundEncrpyt(
                byte[] inBytes,
                String secretKey,
                String hashIv,
                CipherMode2 cmode2)
            throws InvalidCipherTextException {

        if (inPipe.length == 0)
            return inBytes;

        if ((secretKey == null && cipherKey == null) || (secretKey.length() == 0 && cipherKey.length() == 0))
            throw new IllegalArgumentException("seretkey");

        String hash = (hashIv != null && hashIv.length() > 0) ? hashIv : (kHash != null) ? kHash.hash(secretKey) : KeyHash.Hex.hash(secretKey);
        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        cipherHash = hash;
		cMode2 = cmode2;

        byte[] encryptedBytes = new byte[inBytes.length];
        System.arraycopy(inBytes, 0, encryptedBytes, 0, inBytes.length);

        for (AeadCipherEnum cipher : inAeadPipe)
        {
            encryptedBytes = encryptBytesFast(inBytes, cipher, cipherKey, cipherHash, getKeyHash(), cmode2);
            inBytes = encryptedBytes;
        }

        return encryptedBytes;
    }

    /**
     * decrpytRoundGoMerry against clock turn -
     *    starts merry to turn arround from right to left against clock hour cycle
     * @param cipherBytes encrypted byte array
     * @param secretKey user secret key, normally email address
     * @param hashIv hash relational to secret key
     * @param cmode2 {@link CipherMode2}
     * @return byte[]
     */
    public byte[] decrpytRoundGoMerry(
                byte[] cipherBytes,
                String secretKey,
                String hashIv,
                CipherMode2 cmode2)
            throws InvalidCipherTextException {

        if (inPipe.length == 0)
            return cipherBytes;

        if ((secretKey == null && cipherKey == null) || (secretKey.length() == 0 && cipherKey.length() == 0))
            throw new IllegalArgumentException("seretkey");

        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        String hash = (hashIv != null && hashIv.length() > 0) ? hashIv : (kHash != null) ? kHash.hash(secretKey) : KeyHash.Hex.hash(cipherKey);
        cipherHash = hash;
		cMode2 = cmode2;

        byte[] decryptedBytes = new byte[cipherBytes.length];
        for (AeadCipherEnum cipher : getAeadOutPipe()) {
            decryptedBytes = decryptBytesFast(cipherBytes, cipher, cipherKey, cipherHash, getKeyHash(), cmode2);
            cipherBytes = decryptedBytes;
        }

        return decryptedBytes;
    }

    /**
     * drawCipherPipe draws a cipher pipe image for a specified pipe
     * state of method: prototype (not fully working)
     * @param pipe the specific chipher pipe
     * @return {@link BufferedImage}
     */
    public static BufferedImage drawCipherPipe(AeadCipherPipe pipe) {
        String path = "eu/cqrxs/gui/img/"; // base path of the images

        if (pipe == null) {
            BufferedImage imgPipeBlank = new BufferedImage(640, 96, BufferedImage.TYPE_INT_ARGB);
            try {
                imgPipeBlank = ImageHelper.toBufferedImage(ImageHelper.getJarImage(path + "cipherpipeblank.png"), 640, 96);
            } catch (Exception ioex1) {
                DbgWriter.msgex(ioex1, true);
            }
            return imgPipeBlank;
        }

        int xoffset = 0;
        int width_full = Constants.PIPE_IMG_WIDTH;
        int woff = Constants.PIPE_IMG_WIDTH_OFFSET;
        int h = Constants.PIPE_IMG_HEIGHT;
        BufferedImage combined = new BufferedImage(width_full, h, BufferedImage.TYPE_INT_ARGB);
        // paint both images, preserving the alpha channels
        Graphics g = combined.getGraphics();

        BufferedImage imgZip = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
        try {
            if (pipe.zType == ZipType.Zip)
                imgZip = ImageHelper.getJarIncludedImage(path + "zip.png");
            else if (pipe.zType == ZipType.GZip)
                imgZip =  ImageHelper.getJarIncludedImage(path + "gz.png");
            else if (pipe.zType == ZipType.BZip2)
                imgZip =  ImageHelper.getJarIncludedImage(path + "bz2.png");
            else
                imgZip = ImageHelper.getJarIncludedImage(path + "pipestartblock.png");
        } catch (Exception ioex2) {
            DbgWriter.msgex(ioex2, true);
        }
        g.drawImage(imgZip, xoffset, 0, null);
        xoffset += (pipe.zType == ZipType.None) ? 32 :  woff;

        AeadCipherEnum[] iPipe = pipe.getAeadInPipe();
        if (iPipe != null && iPipe.length > 0) {
            for (int i = 0; i < iPipe.length; i++) {
                AeadCipherEnum cipher = iPipe[i];
                BufferedImage imgAes = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
                try {
                    imgAes = ImageHelper.getJarIncludedImage(path + cipher.getName().toLowerCase() + ".png");
                } catch (Exception ex3) {
                    DbgWriter.msgex(ex3, true);
                    try {
                        imgAes = ImageHelper.getJarIncludedImage(path + "cipheralgo.png");
                    } catch (Exception ioex4) {
                        DbgWriter.msgex(ioex4, true);
                    }
                }

               g.drawImage(imgAes, xoffset, 0, null);
               xoffset += Constants.PIPE_IMG_WIDTH_OFFSET;
           }
        }
        if (pipe.encodeType != EncodeEnum.None) {
            BufferedImage imgEncoding = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
            String encodeFileName = "encode_";
            try {
                if (pipe.encodeType  == EncodeEnum.Hex16) encodeFileName += "hex16.png";
                else if (pipe.encodeType  == EncodeEnum.Hex32)  encodeFileName += "hex32.png";
                else if (pipe.encodeType  == EncodeEnum.Hex64)  encodeFileName += "hex64.png";
                else if (pipe.encodeType  == EncodeEnum.Base16)  encodeFileName += "base16.png";
                else if (pipe.encodeType  == EncodeEnum.Base32) encodeFileName += "base32.png";
                else if (pipe.encodeType  == EncodeEnum.Base64) encodeFileName += "base64.png";
                else if (pipe.encodeType  == EncodeEnum.Uu)  encodeFileName += "uu.png";
                else if (pipe.encodeType  == EncodeEnum.Xx)  encodeFileName += "xx.png";
                else if (pipe.encodeType  == EncodeEnum.Ascii85)  encodeFileName += "ascii85.png";
                else encodeFileName += "0.png";

                imgEncoding = ImageHelper.getJarIncludedImage(path + encodeFileName);
            } catch (Exception exLoadEncodeImage) {
                DbgWriter.msgex(exLoadEncodeImage, true);
            }
            g.drawImage(imgEncoding, xoffset, 0, null);
        }

        g.dispose();

        // Save as new image
        // ImageIO.write(combined, "PNG", new File(path, "combined.png"));
        return combined;
    }


    /**
     * drawDecryptCipherPipe draws a cipher pipe image for a specified pipe
     * state of method: prototype (not fully working)
     * @param pipe the specific chipher pipe
     * @return {@link BufferedImage}
     */
    public static BufferedImage drawDecryptCipherPipe(AeadCipherPipe pipe) {

        String path = "eu/cqrxs/gui/img/"; // base path of the images

        if (pipe == null) {
            BufferedImage imgStartPipeBlank = new BufferedImage(640, 96, BufferedImage.TYPE_INT_ARGB);
            try {
                imgStartPipeBlank = ImageHelper.getJarIncludedImage(path + "decryptcipherpipe.png");
            } catch (Exception exImageStartBlank) {
                DbgWriter.msgex(exImageStartBlank, true);
            }
            return imgStartPipeBlank;
        }

        int xoffset = 4;
        int width_full = Constants.PIPE_IMG_WIDTH;
        int woff = Constants.PIPE_IMG_WIDTH_OFFSET;
        int h = Constants.PIPE_IMG_HEIGHT;

        BufferedImage combined = new BufferedImage(width_full, h, BufferedImage.TYPE_INT_ARGB);
        // paint both images, preserving the alpha channels
        Graphics g = combined.getGraphics();

        if (pipe.encodeType != EncodeEnum.None) {
            BufferedImage imgDecoding = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
            String decodeFileName = "decode_";
			try {
                if (pipe.encodeType  == EncodeEnum.Hex16) decodeFileName += "hex16.png";
                else if (pipe.encodeType  == EncodeEnum.Hex32)  decodeFileName += "hex32.png";
                else if (pipe.encodeType  == EncodeEnum.Hex64)  decodeFileName += "hex64.png";
                else if (pipe.encodeType  == EncodeEnum.Base16)  decodeFileName += "base16.png";
                else if (pipe.encodeType  == EncodeEnum.Base32) decodeFileName += "base32.png";
                else if (pipe.encodeType  == EncodeEnum.Base64) decodeFileName += "base64.png";
                else if (pipe.encodeType  == EncodeEnum.Uu)  decodeFileName += "uu.png";
                else if (pipe.encodeType  == EncodeEnum.Xx)  decodeFileName += "xx.png";
                else if (pipe.encodeType  == EncodeEnum.Ascii85)  decodeFileName += "ascii85.png";
                else decodeFileName = "decodingasciitobin.png";

                imgDecoding = ImageHelper.getJarIncludedImage(path + decodeFileName);
            } catch (Exception exImageDecoding) {
                DbgWriter.msgex(exImageDecoding, true);
            }			
            g.drawImage(imgDecoding, xoffset, 0, null);
            xoffset += woff;
        } else {
            BufferedImage imgStart = new BufferedImage(32, 96, BufferedImage.TYPE_INT_ARGB);
            try {
                imgStart = ImageHelper.getJarIncludedImage(path + "pipestartblock.png");
            } catch (Exception exIMageStartBlank) {
                DbgWriter.msgex(exIMageStartBlank, true);
            }
            g.drawImage(imgStart, xoffset, 0, null);
            xoffset += 32;
        }

        AeadCipherEnum[] oPipe = pipe.getAeadOutPipe();
        if (oPipe != null && oPipe.length > 0) {
            for (int j = 0; j < oPipe.length; j++) {
                AeadCipherEnum cipher = oPipe[j];
                BufferedImage imgAes = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
                try {
                    imgAes = ImageHelper.getJarIncludedImage(path +  cipher.getName().toLowerCase() + ".png");
                } catch (Exception exImageAlgo) {
                    DbgWriter.msgex(exImageAlgo, true);
                    try {
                        imgAes = ImageHelper.getJarIncludedImage(path + "cipheralgo.png");
                    } catch (Exception exImageFileAlgo) {
                        DbgWriter.msgex(exImageFileAlgo, true);
                    }
                }
                g.drawImage(imgAes, xoffset, 0, null);
                xoffset += woff;
            }
        }

        if (pipe.zType != ZipType.None) { // finish image with gunzip, bunzip2, unzip

            BufferedImage imgUnZip = new BufferedImage(woff, h, BufferedImage.TYPE_INT_ARGB);
            try {
                if (pipe.zType == ZipType.Zip)
                    imgUnZip = ImageHelper.getJarIncludedImage(path + "unzip.png");
                else if (pipe.zType == ZipType.GZip)
                    imgUnZip =  ImageHelper.getJarIncludedImage(path + "gunzip.png");
                else if (pipe.zType == ZipType.BZip2)
                    imgUnZip =  ImageHelper.getJarIncludedImage(path + "bunzip2.png");
                else
                    imgUnZip = ImageHelper.getJarIncludedImage(path + "pipestartblock.png");

            } catch (Exception exImageGunzip) {
                DbgWriter.msgex(exImageGunzip, true);
            }
            g.drawImage(imgUnZip, xoffset, 0, null);
            xoffset += Constants.PIPE_IMG_WIDTH_OFFSET;
        }

        g.dispose();

        // Save as new image
        // ImageIO.write(combined, "PNG", new File(path, "combined.png"));
        return combined;
    }

}
