/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;

import eu.cqrxs.crypt.cipher.aead.AeadCipher;
import eu.cqrxs.crypt.cipher.asymmetric.RsaCipher;
import eu.cqrxs.crypt.cipher.stream.StreamCipherBC;
import eu.cqrxs.crypt.cipher.block.*;
// import eu.cqrxs.crypt.cipher.block.CryptBounceCastle;
// import eu.cqrxs.crypt.cipher.block.JAes;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix2;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix3;
import eu.cqrxs.crypt.cipher.wrap.WrapCipher;
import eu.cqrxs.crypt.encoding.EncodeEnum;
import eu.cqrxs.crypt.hash.KeyHash;
import eu.cqrxs.util.CException;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.gui.ImageHelper;
import eu.cqrxs.zip.ZipType;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

/**
 * CipherPipe is symmetric block cipher encryption and decryption pipe line
 */
public class CipherPipe {

    String cipherKey = "", cipherHash = "";
    protected ZipType zType = ZipType.None;
    protected CipherEnum[] inPipe;
    protected EncodeEnum  encodeType = EncodeEnum.Base64;
    private KeyHash kHash = KeyHash.Hex;
    protected CipherMode2 cMode2 = CipherMode2.ECB;

	public ZipType getZipType() { return zType; }

    public EncodeEnum getEncodeType() { return encodeType; }

    public KeyHash getKeyHash() { return kHash; }

    public CipherEnum[] getInPipe() { return inPipe; }

    public CipherEnum[] getOutPipe() {
        CipherEnum[] outEnums = new CipherEnum[inPipe.length];
        int outIdx = 0;
        for (int i = inPipe.length - 1; i >= 0; i--)
            outEnums[outIdx++] = inPipe[i];

        return outEnums;
    }

    public String getPipeString() {
        String pipeString = "";
        for (CipherEnum cipher : inPipe)
            pipeString = pipeString + cipher.getCipherChar();
        return pipeString;
    }

    /**
     * parameterless constructor of CipherPipe
     */
    public CipherPipe() {
        cipherKey = ""; //
        cipherHash = "";
        inPipe = new CipherEnum[0];
        encodeType = EncodeEnum.Base64;
        zType = ZipType.None;
        kHash = KeyHash.Hex;
        cMode2 = CipherMode2.ECB;
    }

    /**
     * CipherPipe constructor with following parameters
     * @param cipherEnums an array of {@link CipherEnum}
     * @param maxpipe maximum pipeline size {@link Constants}.MAX_PIPE_LEN
     * @param encType {@link EncodeEnum}
     * @param zpType {@link ZipType}
     * @param kh {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     */
    public CipherPipe(CipherEnum[] cipherEnums,
                      int maxpipe,
                      EncodeEnum encType,
                      ZipType zpType,
                      KeyHash kh,
                      CipherMode2 cmode2) {

        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        int isize = Math.min(((int)cipherEnums.length), ((int)maxpipe));
        inPipe = new CipherEnum[isize];
        for (int ib = 0; (ib < cipherEnums.length && ib < isize); ib++) {
            inPipe[ib] = cipherEnums[ib];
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
    public CipherPipe(String[] cipherAlgos, int maxpipe,
                      EncodeEnum encType,
                      ZipType zpType,
                      KeyHash kh,
                      CipherMode2 cmode2) {

        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        List<CipherEnum> cipherEnums = new ArrayList<CipherEnum>();
        int cnt = 0;
        for (String algo : cipherAlgos) {
            if (algo != null && algo.length() > 0) {
                CipherEnum cipherAlgo = CipherEnum.Aes;
                cipherAlgo = CipherEnum.valueOf(algo);
                cipherEnums.add(cipherAlgo);

                if (++cnt > maxpipe)
                    break;
            }
        }

        inPipe = cipherEnums.toArray(CipherEnum[]::new);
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
    public CipherPipe(byte[] keyBytes,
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
        int modulo = otherCiphers ?
                Constants.PIPE_MODULO_STREAMCIPHER :
                // Constants.PIPE_MODULO_ALL :
                Constants.PIPE_MODULO_BLOCKCIPHER;
				
		List<CipherEnum> pipeList = new ArrayList<CipherEnum>();
        HashSet<Byte> hashBytes = new HashSet<Byte>();
		
        for (int i = 0; i < keyBytes.length && pipeList.size() < maxpipe; i++) {
            byte bb = (byte)((int)((int)keyBytes[i] % modulo));
            Byte cb = Byte.valueOf(bb);
            if (hashBytes.contains(cb) && otherCiphers) {
				bb = (byte)((int)(cb + Math.pow(2, i) + keyBytes.length) % modulo);
				cb = Byte.valueOf(bb);
			}
			if (!hashBytes.contains(cb)) {
                hashBytes.add(cb);
                CipherEnum cipherEnm = CipherEnum.getByteCipherDict().get(cb);
                dmsg += "keybyts[" + i + "]="+ keyBytes[i] + " byte bb = " + (int)bb + " CipherEnum: " + cipherEnm.getName() + "\n \t";
                pipeList.add(cipherEnm);
            }
        }
        if (dmsg != null && !dmsg.isEmpty() && !dmsg.isBlank())
            DbgWriter.dbgmsg(dmsg, 2, false);

        try {
            inPipe = new CipherEnum[pipeList.size()];
            inPipe = pipeList.toArray(CipherEnum[]::new);
        } catch (Exception ex) {
            inPipe = new CipherEnum[pipeList.size()];
            for (int ib = 0; ib < pipeList.size(); ib++) {
                inPipe[ib] = pipeList.get(ib);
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
    public CipherPipe(String key, String hash,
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
    public CipherPipe(String key, boolean includeStreamCiphers) {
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
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey users secret key for encryption
     * @param hashedKey users key hashed
     * @param cmode2 {@link CipherMode2}
     * @return byte array of encrypted bytes
     */
    public static byte[] encryptBytesFast(
            byte[] inBytes,
            CipherEnum cipherAlgo,
            String secretKey, String hashedKey,
            CipherMode2 cmode2)
        throws InvalidCipherTextException {

        if (secretKey == null || secretKey.length() < 1)
            throw new IllegalArgumentException("seretkey");
        if (hashedKey == null || hashedKey.length() == 0)
            hashedKey = "";
            // throw new IllegalArgumentException("hashedKey");

        byte[] encryptBytes = inBytes;
        CryptParams cpParams = new CryptParams(cipherAlgo, secretKey, hashedKey, cmode2);
        DbgWriter.msg(String.format("Now algo is %s ", cipherAlgo.toString()), false);

        switch (cipherAlgo) {
            case CipherEnum.JAes:
                JAes jAes = new JAes(128, secretKey);
                encryptBytes = jAes.encrypt(inBytes);
				break;
            case Rsa:
                RsaCipher rsa = new RsaCipher(Constants.RSA_PUB, Constants.RSA_PRV);
                encryptBytes = rsa.encrypt(inBytes);
                break;
            case ZenMatrix:
                encryptBytes = (new ZenMatrix(secretKey, hashedKey, false, KeyHash.Hex)).encrypt(inBytes, true);
                break;
            case ZenMatrix3:
                encryptBytes = (new ZenMatrix3(secretKey, hashedKey, false)).encrypt(inBytes, true);
                break;

            case ChaCha:
            case ChaCha7539:
            case Salsa20:
            case XChaCha20:
            case XSalsa20:
            case HC128:
            case HC256:
            case Isaac:
            case RC4:
            case Vmpc:
            case VmpcKsa3:
                cpParams = new CryptParams(cipherAlgo, secretKey, hashedKey, cmode2);
                StreamCipherBC sbc = new StreamCipherBC(cpParams, true);
                encryptBytes = sbc.encrypt(inBytes);
                break;

            case AesCcm:
            case AesGcm:
            case Ascon:
            case AsconAead128:
            case ChachaPoly:
            // case Ff3_1Fpe:
                cpParams = new CryptParams(cipherAlgo, secretKey, hashedKey, cmode2);
                AeadCipher aeadCipher = new AeadCipher(cipherAlgo, cpParams.cipherParameters, true);
                encryptBytes = aeadCipher.encrypt(inBytes);
                break;

            case AesWrapPad:
            case Des3Wrap:
            case SeedWrap:
            case Rfc3211Wrap:
            case Rfc3394Wrap:
            case Rfc5649Wrap:
            case CamelliaWrap:
            case AriaWrapPad:
            case DstuWrap:
            case RC2Wrap:
                cpParams = new CryptParams(cipherAlgo, secretKey, hashedKey, cmode2);
                WrapCipher wrapCipher = new WrapCipher(cipherAlgo, cpParams.cipherParameters, true);
                encryptBytes = wrapCipher.encrypt(inBytes);
                break;


            case Aes:
            case AesLight:
            case Aria:
            case BlowFish:
            case Camellia:
            case Cast5:
            case Cast6:
            case Des:
            case Des3:
            case Dstu7624:
            case Fish2:
            case Fish3:
            case Gost28147:
            case Idea:
            case Noekeon:
            case RC2:
            case RC532:
			case RC564:
            case RC6:
            case Rijndael:
            case Seed:
            case Serpent:
            case SM4:
            case SkipJack:
            case Tea:
            case Tnepres:
            case XTea:
            case ZenMatrix2:
            default:
                // if (cipherAlgo != CipherEnum.XTea) {
                //     BlockCipherBC bcbc = new BlockCipherBC(cpParams, true);
                //     encryptBytes = bcbc.encrypt(inBytes);
                // }
                // else {
                    CryptBounceCastle cryptBounceCastle = new CryptBounceCastle(cpParams, true);
                    encryptBytes = cryptBounceCastle.encrypt(inBytes);
                // }
                break;
        }

        return encryptBytes;
    }


    /**
     * Generic decrypt bytes to bytes
     * @param cipherBytes enrypted bytes
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey users secret key
     * @param hash users key hashed
     * @param cmode2 {@link CipherMode2}
     * @return decrypted bytes for one cipher algo
     */
    public static byte[] decryptBytesFast(
            byte[] cipherBytes,
            CipherEnum cipherAlgo,
            String secretKey,
            String hash,
            CipherMode2 cmode2)
            throws InvalidCipherTextException {
        if (secretKey == null || secretKey.length() == 0)
            throw new IllegalArgumentException("seretkey");
        if (hash == null || hash.length() == 0)
            hash = "";
            // throw new IllegalArgumentException("hash");

        byte[] decryptBytes = cipherBytes; 
        CryptParams cpParams = new CryptParams(cipherAlgo, secretKey, hash, cmode2);
        DbgWriter.msg(String.format("Now algo is %s ", cipherAlgo.toString()), false);

        switch (cipherAlgo) {
            case CipherEnum.JAes:
                JAes jAes = new JAes(128, secretKey);
                decryptBytes = jAes.decrypt(cipherBytes);
                break;            
            case ZenMatrix:
                decryptBytes = (new ZenMatrix(secretKey, hash, false, KeyHash.Hex)).decrypt(cipherBytes);
                break;
            case ZenMatrix3:
                 decryptBytes = (new ZenMatrix3(secretKey, hash, false)).decrypt(cipherBytes);
                 break;
            case Rsa:
                RsaCipher rsa = new RsaCipher(Constants.RSA_PUB, Constants.RSA_PRV);
                decryptBytes = rsa.decrypt(cipherBytes);
                break;

            case ChaCha:
            case ChaCha7539:
            case Salsa20:
            case XChaCha20:
            case XSalsa20:
            case HC128:
            case HC256:
            case Isaac:
            case RC4:
            case Vmpc:
            case VmpcKsa3:
                cpParams = new CryptParams(cipherAlgo, secretKey, hash, cmode2);
                StreamCipherBC sbc = new StreamCipherBC(cpParams, false);
                decryptBytes = sbc.decrypt(cipherBytes);
                break;

            case AesCcm:
            case AesGcm:
            case Ascon:
            case AsconAead128:
            case ChachaPoly:
            // case Ff3_1Fpe:
                cpParams = new CryptParams(cipherAlgo, secretKey, hash, cmode2);
                AeadCipher aeadCipher = new AeadCipher(cipherAlgo, cpParams.cipherParameters, false);
                decryptBytes = aeadCipher.decrypt(cipherBytes);
                break;

            case AesWrapPad:
            case Des3Wrap:
            case SeedWrap:
            case Rfc3211Wrap:
            case Rfc3394Wrap:
            case Rfc5649Wrap:
            case CamelliaWrap:
            case AriaWrapPad:
            case DstuWrap:
            case RC2Wrap:
                cpParams = new CryptParams(cipherAlgo, secretKey, hash, cmode2);
                WrapCipher wrapCipher = new WrapCipher(cipherAlgo, cpParams.cipherParameters, true);
                decryptBytes = wrapCipher.decrypt(cipherBytes);
                break;

            case Aes:
            case AesLight:
            case Aria:
            case BlowFish:
            case Camellia:
            case Cast5:
            case Cast6:
            case Des:
            case Des3:
            case Dstu7624:
            case Fish2:
            case Fish3:
            case Gost28147:
            case Idea:
            case Noekeon:
            case RC2:
            case RC532:
            case RC564:
            case RC6:
            case Rijndael:
            case Seed:
            case Serpent:
            case SM4:
            case SkipJack:
            case Tea:
            case Tnepres:
            case XTea:
            // case ZenMatrix:
            case ZenMatrix2:
            default:
                // if (cipherAlgo != CipherEnum.XTea) {
                //     BlockCipherBC bcbc = new BlockCipherBC(cpParams, false);
                //     decryptBytes = bcbc.decrypt(cipherBytes);
                // }
                // else {
                    CryptBounceCastle cryptBounceCastle = new CryptBounceCastle(cpParams, true);
                    decryptBytes = cryptBounceCastle.decrypt(cipherBytes);
                // }
                break;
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

        for (CipherEnum cipher : inPipe)
        {
            encryptedBytes = encryptBytesFast(inBytes, cipher, cipherKey, cipherHash, cmode2);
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
        for (CipherEnum cipher : getOutPipe())
        {
            decryptedBytes = decryptBytesFast(cipherBytes, cipher, cipherKey, cipherHash, cmode2);
            cipherBytes = decryptedBytes;
        }

        return decryptedBytes;
    }

    /**
     * EncrpytTextGoRounds encrypts text with cipher pipe pipeline
     * @param inString plain text to encrypt
     * @param cryptKey prviate key for encryption
     * @param hashIv private hash for encryption
     * @param encoding {@link EncodeEnum}
     * @param zipBefore {@link ZipType}
     * @param keyHash {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * @return UTF8 encoded encrypted String without binary data
     */
    public String encrpytTextGoRounds(
                String inString,
                String cryptKey,
                String hashIv,
                EncodeEnum encoding,
                ZipType zipBefore,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException, IOException {

        // Transform String to bytes
        byte[] inBytes = inString.getBytes(StandardCharsets.UTF_8);

        // use EncrpytFileBytesGoRounds for operations zip before and pipe cycöe encryption
        byte[] encryptedBytes = encrpytFileBytesGoRounds(inBytes, cryptKey, hashIv,
                encoding, zipBefore, keyHash, cmode2);

        // Encode pipes by encodingType, e.g. base64, uu, hex16, ...
        String encrypted = encoding.encodeBytesToString(encryptedBytes);

        return encrypted;
    }

	/**
     *  decryptTextRoundsGo
     * @param cryptedEncodedMsg encoded byte array
     * @param cryptKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *      	and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
	 * @param hashIv key hash
     * @param decoding {@link EncodeEnum} type for encoding encrypted bytes back in plain text
     * @param unzipAfter zip bytes with {@link ZipType}
     * @param keyHash {@link KeyHash} hashing enum => use hash(...) for hashing
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException
	 * @throws IOException
     */
    public String decryptTextRoundsGo(
                String cryptedEncodedMsg,
                String cryptKey,
                String hashIv,
                EncodeEnum decoding,
                ZipType unzipAfter,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException, IOException {

        byte[] cipherBytes = decoding.decodeStringToBytes(cryptedEncodedMsg);

        // perform multi crypt pipe stages
        byte[] decryptedBytes = decryptFileBytesRoundsGo(cipherBytes, cryptKey, hashIv,
                decoding, unzipAfter, keyHash, cmode2);

        // Get String from decrypted bytes

        String decrypted = (inPipe.length == 0) ?
                    new String(decryptedBytes, "UTF8") :
                new String(decryptedBytes, StandardCharsets.UTF_8);

        // find first \0 = NULL char in String and truncate all after first \0 apperance in String
		for (int ix = 0; ix < decrypted.length(); ix++) {
			if (decrypted.charAt(ix) == '\0' && ix > 0) {
				decrypted = decrypted.substring(0, ix);
				break; 
			}
		}

        return decrypted;
    }


    /**
     * encrpytFileBytesGoRounds encrypts a data byte[] array
     * @param inBytes binary data
     * @param cryptKey prviate key for encryption
     * @param hashIv hashed private key
     * @param encoding {@link EncodeEnum}
     * @param zipBefore {@link ZipType}
     * @param keyHash {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * @return binary data
     */
    public byte[] encrpytFileBytesGoRounds(
                byte[] inBytes,
                String cryptKey,
                String hashIv,
                EncodeEnum encoding,
                ZipType zipBefore,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException {

        // hashIv if empty hash secretKey with keyHash hashing variant
        hashIv = (hashIv == null || hashIv.length() == 0) ? keyHash.hash(cryptKey) : hashIv;
        cipherKey = cryptKey;
        cipherHash = hashIv;
        kHash = keyHash;
        zType = zipBefore;
        encodeType = encoding;
		cMode2 = cmode2;
		
        try {
            byte[] zippedBytes = (zipBefore != ZipType.None) ? zipBefore.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }
        // perform multi crypt pipe stages
        byte[] encryptedBytes = merryGoRoundEncrpyt(inBytes, cryptKey, hashIv, cMode2);

        return encryptedBytes;
    }


    /**
     *  decodeDecrpytBytes
     * @param cipherBytes encoded byte array
     * @param cryptKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *      	and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
	 * @param hashIv key hash
     * @param decoding {@link EncodeEnum} type for encoding encrypted bytes back in plain text
     * @param unzipAfter zip bytes with {@link ZipType}
     * @param keyHash {@link KeyHash} hashing enum => use hash(...) for hashing
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException
     */
    public byte[] decryptFileBytesRoundsGo(
                byte[] cipherBytes,
                String cryptKey,
                String hashIv,
                EncodeEnum decoding,
                ZipType unzipAfter,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException  {

        // hashIv if empty hash secretKey with keyHash hashing variant
        hashIv = (hashIv == null || hashIv.length() == 0) ? keyHash.hash(cryptKey) : hashIv;
        cipherKey = cryptKey;
        cipherHash = hashIv;
        kHash = keyHash;
        zType = unzipAfter;
        encodeType = decoding;
        cMode2 = cmode2;
        // perform multi crypt pipe stages
        byte[] decryptedBytes = decrpytRoundGoMerry(cipherBytes, cryptKey, hashIv, cMode2);
        try {
            byte[] unzipBytes = (unzipAfter != ZipType.None) ?
                    unzipAfter.unzip(decryptedBytes) : decryptedBytes;
            decryptedBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }
        return decryptedBytes;
    }


	/**
     * encrpytGoRounds encrypts a data byte[] array
     * @param inBytes binary data
     * @param secretKey prviate key for encryption
     * @param zipBefore {@link ZipType}
     * @param keyHash {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * @return encrypted binary data bytes
     */
    public byte[] encrpytGoRounds(
                byte[] inBytes,
                String secretKey,
                ZipType zipBefore,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException {

        // if ((secretKey == null && cipherKey == null) || (secretKey.length() == 0 && cipherKey.length() == 0))
        //     throw new IllegalArgumentException("seretkey");

        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        cipherHash = keyHash.hash(cipherKey);
        zType = zipBefore;
        kHash = keyHash;
        cMode2 = cmode2;
        try {
            byte[] zippedBytes = (zipBefore != ZipType.None) ? zipBefore.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }
        return merryGoRoundEncrpyt(inBytes, cipherKey, cipherHash, cMode2);
    }

	/**
     * decrpytRoundsGo decrypts encrypted bytes
     * @param cipherBytes encrypted binary data
     * @param secretKey prviate key for encryption
     * @param unzipAfter {@link ZipType}
     * @param keyHash {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * @return decrypted bytes
     */
    public byte[] decrpytRoundsGo(
                byte[] cipherBytes,
                String secretKey,
                ZipType unzipAfter,
                KeyHash keyHash,
                CipherMode2 cmode2)
            throws InvalidCipherTextException {

        zType = unzipAfter;
        kHash = keyHash;
        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        cipherHash = keyHash.hash(cipherKey);
        cMode2 = cmode2;
        byte[] decryptedBytes = decrpytRoundGoMerry(cipherBytes, cipherKey, cipherHash, cMode2);
        try {
            byte[] unzipBytes = (unzipAfter != ZipType.None) ?
                    unzipAfter.unzip(decryptedBytes) : decryptedBytes;
            decryptedBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }
        return decryptedBytes;
    }


    /**
     * cryptCodeBytes encrypt or decrypt bytes
     * @param inBytes bytes to transform
     * @param secretKey user's key
     * @param directionDecrypt true for decrypt, false for encrypt
     * @param encType {@link EncodeEnum}
     * @param zip {@link ZipType}
     * @param keyHash {@link KeyHash}
     * @param cmode2 {@link CipherMode2}
     * @return transformed bytes
     */
    public byte[] cryptCodeBytes(byte[] inBytes, String secretKey, String hashIV,
                                    boolean directionDecrypt, EncodeEnum encType, ZipType zip,
                                    KeyHash keyHash,  CipherMode2 cmode2) {
        byte[] outBytes;
        try {
            outBytes = (!directionDecrypt) ?
                    encryptEncodeBytes(inBytes, secretKey, hashIV, encType, zip, keyHash, cmode2) :
                    decodeDecrpytBytes(inBytes, secretKey, hashIV, encType, zip, keyHash, cmode2);
        } catch (Exception exc) {
            throw new CException("Exception in CryptCodeBytes", (Throwable)exc);
        }
        return outBytes;
    }


    /**
     *  encryptEncodeBytes
     * @param inBytes String to encrypt multiple times
     * @param secretKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *     /// and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
	 * @param hashIV key hash	 
     * @param encType {@link EncodeEnum} type for encoding encrypted bytes back in plain text
     * @param zipBefore zip bytes with {@link ZipType}
     * @param keyHash {@link KeyHash} hashing enum => use hash(...) for hashing
     * @param cmode2 {@link CipherMode2}
     * @return encrypted byte array
     * @throws InvalidCipherTextException
     * @throws IllegalArgumentException
	 * @throws IOException
     */
    public byte[] encryptEncodeBytes(
            byte[] inBytes, String secretKey, String hashIV,
            EncodeEnum encType, ZipType zipBefore, KeyHash keyHash,
            CipherMode2 cmode2)
            throws InvalidCipherTextException, IOException {

        // if ((secretKey == null && cipherKey == null) || (secretKey.length() == 0 && cipherKey.length() == 0))
        //    throw new IllegalArgumentException("seretkey");

        encodeType = encType;
        zType = zipBefore;
        kHash = keyHash;
        cMode2 = cmode2;
        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        String hash = (hashIV != null && hashIV.length() > 0) ? hashIV : (kHash != null) ? kHash.hash(secretKey) : KeyHash.Hex.hash(secretKey);
        cipherHash = hash;

        try {
            byte[] zippedBytes = (zipBefore != ZipType.None) ? zipBefore.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }
        byte[] outBytes = merryGoRoundEncrpyt(inBytes, cipherKey, cipherHash, cMode2);
        byte[] encryptedBytes = new byte[0];
        if (encType != EncodeEnum.None)
        {
            String cryptedEncoded = encType.encodeBytesToString(outBytes);
            encryptedBytes = cryptedEncoded.getBytes(Charset.forName("UTF-8"));
        }
        else
            encryptedBytes = outBytes;


        return encryptedBytes;
    }

    /**
     *  decodeDecrpytBytes
     * @param encodedBytes encoded byte array
     * @param secretKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *      	and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
	 * @param hashIV key hash
     * @param encType {@link EncodeEnum} type for encoding encrypted bytes back in plain text
     * @param unzipAfter zip bytes with {@link ZipType}
     * @param keyHash {@link KeyHash} hashing enum => use hash(...) for hashing
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException
     * @throws IllegalArgumentException
	 * @throws IOException
     */
    public byte[] decodeDecrpytBytes(
            byte[] encodedBytes, String secretKey, String hashIV,
            EncodeEnum encType, ZipType unzipAfter, KeyHash keyHash,
            CipherMode2 cmode2)
            throws InvalidCipherTextException, IOException {
        cMode2 = cmode2;
        encodeType = encType;
        zType = unzipAfter;
        kHash = keyHash;

        cipherKey = (secretKey != null && secretKey.length() > 0) ? secretKey : cipherKey;
        String hash = (hashIV != null && hashIV.length() > 0) ? hashIV : (kHash != null) ? kHash.hash(secretKey) : KeyHash.Hex.hash(secretKey);
        cipherHash = hash;

        byte[] cipherBytes =encodedBytes;
        if (encType != EncodeEnum.None)  {
            String encoded =  new String(encodedBytes, StandardCharsets.UTF_8);
            cipherBytes = encodeType.decodeStringToBytes(encoded);
        }

        byte[] outBytes = decrpytRoundGoMerry(cipherBytes, secretKey, hashIV, cMode2);
        try {
            byte[] unzipBytes = (unzipAfter != ZipType.None) ?
                    unzipAfter.unzip(outBytes) : outBytes;
            outBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }

        return outBytes;
}


    /**
     * drawCipherPipe draws a cipher pipe image for a specified pipe
     * state of method: prototype (not fully working)
     * @param pipe the specific chipher pipe
     * @return {@link BufferedImage}
     */
    public static BufferedImage drawCipherPipe(CipherPipe pipe) {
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
            switch (pipe.zType) {
                case Zip -> imgZip = ImageHelper.getJarIncludedImage(path + "zip.png");
                case GZip -> imgZip =  ImageHelper.getJarIncludedImage(path + "gz.png");
                case BZip2 -> imgZip =  ImageHelper.getJarIncludedImage(path + "bz2.png");
                default -> imgZip = ImageHelper.getJarIncludedImage(path + "pipestartblock.png");
            }
        } catch (Exception ioex2) {
            DbgWriter.msgex(ioex2, true);
        }
        g.drawImage(imgZip, xoffset, 0, null);
        xoffset += (pipe.zType == ZipType.None) ? 32 :  woff;

        CipherEnum[] inPipe = pipe.getInPipe();
        if (inPipe != null && inPipe.length > 0) {
            for (int i = 0; i < inPipe.length; i++) {
                CipherEnum cipher = inPipe[i];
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
                switch (pipe.encodeType) {
                    case EncodeEnum.Hex16:  encodeFileName += "hex16.png"; break;
                    case EncodeEnum.Hex32:  encodeFileName += "hex32.png"; break;
                    case EncodeEnum.Hex64:  encodeFileName += "hex64.png"; break;
                    case EncodeEnum.Base16:  encodeFileName += "base16.png"; break;
                    case EncodeEnum.Base32:  encodeFileName += "base32.png"; break;
                    case EncodeEnum.Base64:  encodeFileName += "base64.png"; break;
                    case EncodeEnum.Uu:  encodeFileName += "uu.png"; break;
                    case EncodeEnum.Xx:  encodeFileName += "xx.png"; break;
                    case EncodeEnum.Ascii85:  encodeFileName += "ascii85.png"; break;
                    default: encodeFileName += "0.png"; break;
                }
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
    public static BufferedImage drawDecryptCipherPipe(CipherPipe pipe) {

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
                switch (pipe.encodeType) {
                    case EncodeEnum.Hex16:  decodeFileName += "hex16.png"; break;
                    case EncodeEnum.Hex32:  decodeFileName += "hex32.png"; break;
                    case EncodeEnum.Hex64:  decodeFileName += "hex64.png"; break;
                    case EncodeEnum.Base16:  decodeFileName += "base16.png"; break;
                    case EncodeEnum.Base32:  decodeFileName += "base32.png"; break;
                    case EncodeEnum.Base64:  decodeFileName += "base64.png"; break;
                    case EncodeEnum.Uu:  decodeFileName += "uu.png"; break;
                    case EncodeEnum.Xx:  decodeFileName += "xx.png"; break;
                    case EncodeEnum.Ascii85:  decodeFileName += "ascii85.png"; break;
                    default: decodeFileName = "decodingasciitobin.png"; break;
                }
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

        CipherEnum[] outPipe = pipe.getOutPipe();
        if (outPipe != null && outPipe.length > 0) {
            for (int j = 0; j < outPipe.length; j++) {
                CipherEnum cipher = outPipe[j];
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
                switch (pipe.zType) {
                    case Zip -> imgUnZip = ImageHelper.getJarIncludedImage(path + "unzip.png");
                    case GZip -> imgUnZip = ImageHelper.getJarIncludedImage(path + "gunzip.png");
                    case BZip2 -> imgUnZip = ImageHelper.getJarIncludedImage(path + "bunzip2.png");
                    default -> imgUnZip = ImageHelper.getJarIncludedImage(path + "pipestartblock.png");
                }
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
