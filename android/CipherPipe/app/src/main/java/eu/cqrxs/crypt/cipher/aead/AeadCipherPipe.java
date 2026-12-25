/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.cipherpipe.R;
import eu.cqrxs.crypt.cipher.*;
import eu.cqrxs.crypt.cipher.block.BlockCipherBC;
import eu.cqrxs.crypt.cipher.block.JAes;
import eu.cqrxs.crypt.cipher.block.ZenMatrix;
import eu.cqrxs.crypt.cipher.block.ZenMatrix3;
import eu.cqrxs.crypt.cipher.stream.StreamCipherBC;
import eu.cqrxs.crypt.encoding.EncodeEnum;
import eu.cqrxs.crypt.hash.KeyHash;
// import eu.cqrxs.gui.ImageHelper;
import eu.cqrxs.util.CException;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.zip.ZipType;
import org.bouncycastle.crypto.InvalidCipherTextException;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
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
     * @param context the specific context
     * @return {@link Bitmap}
     */
    public Bitmap drawCipherPipe(Context context) {
        // String path = "eu/cqrxs/gui/img/";
        Bitmap imgPipeBlank = BitmapFactory.decodeResource(context.getResources(), R.drawable.cipherpipeblank);

        int width = Constants.ANDROID_PIPE_IMG_WIDTH;
        int h = Constants.ANDROID_PIPE_IMG_HEIGHT, w = Constants.ANDROID_PIPE_IMG_WIDTH_OFFSET;
        ;
        int xoffset = 0, zoffset = Constants.ANDROID_PIPE_IMG_WIDTH_OFFSET;
        Paint paint = new Paint();

        Bitmap combined = Bitmap.createBitmap(width, h, Bitmap.Config.ARGB_8888);
        // paint both images, preserving the alpha channels
        Canvas cv = new Canvas(combined);
        // Canvas cv = new Canvas(imgPipeBlank);

        try {
            Bitmap imgZ;
            if (getZipType() == ZipType.GZip) {
                imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.gz);
            } else if (getZipType() == ZipType.BZip2) {
                imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.bz2);
            } else if (getZipType() == ZipType.Zip) {
                imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.zip);
            } else {
                imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.pipestartblock);
                zoffset = 8;
            }
            Rect rectSrc = new Rect(0, 0, zoffset, h);
            Rect rectDest = new Rect(xoffset, 0, xoffset + zoffset, h);
            cv.drawBitmap(imgZ, rectSrc, rectDest, paint);
            xoffset += zoffset;
        } catch (Exception exStart) {
            DbgWriter.msgex(exStart, true);
        }


        CipherEnum[] inPipe = getInPipe();
        if (inPipe != null && inPipe.length > 0) {
            for (int i = 0; i < inPipe.length; i++) {

                CipherEnum cipher = inPipe[i];

                try {
                    Bitmap imgAes = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                    try {
                        int idAesBmp = context.getResources().getIdentifier(cipher.getName().toLowerCase(), "drawable", context.getPackageName());
                        imgAes = BitmapFactory.decodeResource(context.getResources(), idAesBmp);
                    } catch (Exception ex3) {
                        DbgWriter.msgex(ex3, true);
                        try {
                            imgAes = BitmapFactory.decodeResource(context.getResources(), R.drawable.cipheralgo);
                        } catch (Exception ioex4) {
                            DbgWriter.msgex(ioex4, true);
                        }
                    }
                    Rect rectSrc = new Rect(0, 0, w, h);
                    Rect rectDest = new Rect(xoffset, 0, xoffset + w, h);
                    cv.drawBitmap(imgAes, rectSrc, rectDest, paint);
                    // cv.saveLayer(xoffset , 0, xoffset + w, h, paint);
                    xoffset += h;
                } catch (Exception exStage) {
                    DbgWriter.msgex(exStage, true);
                }
            }
        }

        if (getEncodeType() != EncodeEnum.None) {
            Bitmap imgEncoding =  Bitmap.createBitmap(80, h, Bitmap.Config.ARGB_8888);
            String encodeFileName = "encode_";
            imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_0);
            try {
                switch (encodeType) {
                    case EncodeEnum.Hex16:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_hex16);
                        break;
                    case EncodeEnum.Hex32:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_hex32);
                        break;
                    case EncodeEnum.Hex64:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_hex64);
                        break;
                    case EncodeEnum.Base16:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_base16);
                        break;
                    case EncodeEnum.Base32:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_base32);
                        break;
                    case EncodeEnum.Base64:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_base64);
                        break;
                    case EncodeEnum.Uu:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_uu);
                        break;
                    case EncodeEnum.Xx:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_xx);
                        break;
                    case EncodeEnum.Ascii85:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_ascii85);
                        break;
                    default:
                        imgEncoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.encode_0);
                        break;
                }

                Rect rectSrc = new Rect(0, 0, w, h);
                Rect rectDest = new Rect(xoffset, 0, xoffset + w, h);
                cv.drawBitmap(imgEncoding, rectSrc, rectDest, paint);
                // cv.saveLayer(xoffset , 0, xoffset + w, h, paint);
                xoffset += w;
            } catch (Exception exLoadEncodeImage) {
                DbgWriter.msgex(exLoadEncodeImage, true);
            }
        }

        // cv.saveLayer(0 , 0, xoffset, h, paint);
        // double sx = (double)((double)4/(double)10);
        // cv.scale((float)sx, (float)sx, (float)width, (float)h);
        cv.save();
        //  cv.setBitmap(combined);
        // Save as new image
        // ImageIO.write(combined, "PNG", new File(path, "combined.png"));
        return combined;
    }

    /**
     * drawDecryptCipherPipe draws a cipher pipe image for a specified pipe
     * state of method: prototype (not fully working)
     * @param context the specific  {@link Context}
     * @return {@link Bitmap}
     */
    public Bitmap drawDecryptCipherPipe(Context context) {

        int xoffset = 0;
        int width = Constants.ANDROID_PIPE_IMG_WIDTH;
        int h = Constants.ANDROID_PIPE_IMG_HEIGHT, w = Constants.ANDROID_PIPE_IMG_WIDTH_OFFSET;
        Bitmap imgPipeBlank = BitmapFactory.decodeResource(context.getResources(), R.drawable.cipherpipempty);
        Bitmap combined = Bitmap.createBitmap(width, h, Bitmap.Config.ARGB_8888);
        // paint both images, preserving the alpha channels
        Canvas g = new Canvas(combined);

        if (getEncodeType() != EncodeEnum.None) {
            Bitmap imgDecoding = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
            try {
                imgDecoding = BitmapFactory.decodeResource(context.getResources(), R.drawable.decodingasciitobin);
            } catch (Exception exImageDecoding) {
                DbgWriter.msgex(exImageDecoding, true);
            }
            Rect rectSrc = new Rect(0, 0, w, h);
            Rect rectDest = new Rect(xoffset, 0, xoffset + w, h);
            g.drawBitmap(imgDecoding, rectSrc, rectDest, null);
            xoffset += w;
        } else {
            Bitmap imgStart = Bitmap.createBitmap(32, h, Bitmap.Config.ARGB_8888);
            try {
                imgStart = BitmapFactory.decodeResource(context.getResources(), R.drawable.pipestartblock);
            } catch (Exception exIMageStartBlank) {
                DbgWriter.msgex(exIMageStartBlank, true);
            }
            Rect rectSrc = new Rect(0, 0, 6, h);
            Rect rectDest = new Rect(xoffset, 0, xoffset + 6, h);
            g.drawBitmap(imgStart, rectSrc, rectDest, null);
            xoffset += 32;
        }

        CipherEnum[] outPipe = getOutPipe();
        if (outPipe != null && outPipe.length > 0) {
            for (int j = 0; j < outPipe.length; j++) {
                CipherEnum cipher = outPipe[j];
                Bitmap imgAes = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                try {
                    int idAesBmp = context.getResources().getIdentifier(cipher.getName().toLowerCase(), "drawable", context.getPackageName());
                    imgAes = BitmapFactory.decodeResource(context.getResources(), idAesBmp);
                } catch (Exception exImageAlgo) {
                    DbgWriter.msgex(exImageAlgo, true);
                    try {
                        imgAes = BitmapFactory.decodeResource(context.getResources(), R.drawable.cipheralgo);
                    } catch (Exception exImageFileAlgo) {
                        DbgWriter.msgex(exImageFileAlgo, true);
                    }
                }
                Rect rectSrc = new Rect(0, 0, w, h);
                Rect rectDest = new Rect(xoffset, 0, xoffset + w, h);
                g.drawBitmap(imgAes, rectSrc, rectDest, null);
                xoffset += w;
            }
        }

        if (getZipType() != ZipType.None) {
            Bitmap imgZ = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
            if (getZipType() == ZipType.GZip) { // finish image with gunzip
                try {
                    imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.gunzip);
                } catch (Exception exImageGunzip) {
                    DbgWriter.msgex(exImageGunzip, true);
                }
            }
            else if (getZipType() == ZipType.BZip2) { // finish image with gunzip
                try {
                    imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.bunzip2);
                } catch (Exception exImageGunzip) {
                    DbgWriter.msgex(exImageGunzip, true);
                }
            }
            else if (getZipType() == ZipType.Zip) { // finish image with gunzip
                try {
                    imgZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.unzip);
                } catch (Exception exImageGunzip) {
                    DbgWriter.msgex(exImageGunzip, true);
                }
            }
            Rect rectSrc = new Rect(0, 0, w, h);
            Rect rectDest = new Rect(xoffset, 0, xoffset + w, h);
            g.drawBitmap(imgZ, rectSrc, rectDest, null);
            xoffset += w;
        }

        // double sx = (double)((double)5/(double)10);
        // g.scale((float)sx, (float)sx, (float)width, (float)h);
        g.save();

        // Save as new image
        // ImageIO.write(combined, "PNG", new File(path, "combined.png"));
        return combined;
    }

}
