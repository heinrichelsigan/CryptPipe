/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher;

import eu.cqrxs.crypt.cipher.aead.AeadCipher;
// import eu.cqrxs.crypt.cipher.asymmetric.RsaCipher;
import eu.cqrxs.crypt.cipher.stream.StreamCipherBC;
import eu.cqrxs.crypt.cipher.block.BlockCipherBC;
import eu.cqrxs.crypt.cipher.block.JAes;
import eu.cqrxs.crypt.cipher.block.ZenMatrix;
import eu.cqrxs.crypt.cipher.block.ZenMatrix2;
import eu.cqrxs.crypt.cipher.block.ZenMatrix3;
import eu.cqrxs.crypt.cipher.wrap.WrapCipher;
import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import eu.cqrxs.crypt.encoding.EncodeEnum;
import eu.cqrxs.crypt.hash.KeyHash;
import eu.cqrxs.util.CException;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.zip.ZipType;
import org.bouncycastle.crypto.InvalidCipherTextException;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * SecureCipherPipe is symmetric block cipher encryption and decryption pipe line
 */
public class SecureCipherPipe extends CipherPipe {

    String cipherKeyHash = "";

	final static KeyHash[] secureHashes = {
		KeyHash.BCrypt,  	// KeyHash.CShake, KeyHash.Dstu7564,
		KeyHash.MD5,
		KeyHash.Hex,        // KeyHash.Oct, 
		KeyHash.OpenBSDCrypt,
		KeyHash.SCrypt,     // KeyHash.Sha1,
		KeyHash.Sha256,     // KeyHash.Sha384, KeyHash.Sha512,
		KeyHash.RipeMD256,  // KeyHash.TupleHash,
		KeyHash.Whirlpool
	};

    /**
     * parameterless constructor of SecureCipherPipe
     */
    public SecureCipherPipe() {
        cipherKeyHash = "";
        inPipe = new CipherEnum[0];
        encodeType = EncodeEnum.Base64;
        zType = ZipType.GZip;
        cMode2 = CipherMode2.ECB;
    }

    /**
     * SecureCipherPipe constructor with following parameters
     * @param cipherEnums an array of {@link CipherEnum}
     * @param maxpipe maximum pipeline size {@link eu.cqrxs.util.Constants}.MAX_PIPE_LEN
     * @param cmode2 {@link CipherMode2}
     */
    public SecureCipherPipe(CipherEnum[] cipherEnums, int maxpipe, CipherMode2 cmode2) {

        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less

        int isize = Math.min(((int)cipherEnums.length), ((int)maxpipe));
        inPipe = new CipherEnum[isize];
        for (int ib = 0; (ib < cipherEnums.length && ib < isize); ib++) {
            inPipe[ib] = cipherEnums[ib];
        }
        // System.arraycopy(cipherEnums, 0, inPipe, 0, isize);

        cMode2 = cmode2;
        encodeType = EncodeEnum.Base64;
        zType = ZipType.GZip;
    }

    /**
     *  SecureCipherPipe constructor with an array of [@link String[]} cipherAlgos as inpipe
     *
     * @param cipherAlgos array of [@link String[]} as inpipe
     * @param maxpipe maximum length {@link Constants}.MAX_PIPE_LEN
     * @param cmode2 {@link CipherMode2}
     */
    public SecureCipherPipe(String[] cipherAlgos, int maxpipe, CipherMode2 cmode2) {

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
        encodeType = EncodeEnum.Base64;
        zType = ZipType.GZip;
    }


    /**
     * SecureCipherPipe ctor with array of user key bytes
     * @param keyBytes user key bytes
     * @param maxpipe maximum length {@link Constants}.MAX_PIPE_LEN
     * @param cmode2 {@link CipherMode2}
     * @param bMask byte mask for {@link CipherTypeEnum}
     */
    public SecureCipherPipe(byte[] keyBytes, int maxpipe, CipherMode2 cmode2, byte bMask) {
        // What ever is entered here as parameter, maxpipe has to be not greater 8, because of no such agency
        maxpipe = ((maxpipe > Constants.MAX_PIPE_LEN) ? Constants.MAX_PIPE_LEN : maxpipe); // if somebody wants more, he/she/it gets less
        short scnt = 0;
        if (bMask < 1)
            bMask = 1;
        CipherTypeEnum[] cTypes = CipherTypeEnum.getCipherTypes(bMask);
        CipherEnum[] ciphers = CipherTypeEnum.getCiphers(cTypes);
        int modulo = ciphers.length;
		String dmsg = "";

        List<CipherEnum> pipeList = new ArrayList<CipherEnum>();
        HashSet<Byte> hashBytes = new HashSet<Byte>();

        for (int i = 0; i < keyBytes.length && pipeList.size() < maxpipe; i++) {
            byte bb = (byte)((int)((int)keyBytes[i] % modulo));
            Byte cb = Byte.valueOf(bb);
            if (hashBytes.contains(cb)) {
                bb = (byte)((int)(cb + Math.pow(2, i) + keyBytes.length) % modulo);
                cb = Byte.valueOf(bb);
            }
            // if (!hashBytes.contains(cb)) {
			if (pipeList.size() < maxpipe) {
				if (!hashBytes.contains(cb))
					hashBytes.add(cb);
                CipherEnum cipher = ciphers[(int)bb];
                dmsg += "keybyts[" + i + "]="+ keyBytes[i] + " byte bb = " + (int)bb + " CipherEnum: " + cipher.getName() + "\n \t";
                pipeList.add(cipher);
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
        encodeType = EncodeEnum.Base64;
        zType = ZipType.GZip;
    }

    /**
     * Constructs a SecureCipherPipe from key and hash
     * @param key users secret key per default email address
     * @param cmode2 {@link CipherMode2}
     * @param byteMask byte mask for {@link CipherTypeEnum}
     */
    public SecureCipherPipe(String key, CipherMode2 cmode2, byte byteMask) {

        this(CryptHelper.getKeyBytesSingle(key, 16), Constants.MAX_PIPE_LEN, cmode2, byteMask);
        cipherKeyHash = key;
    }

    /**
     * SecureCipherPipe constructor with single users key argument
     * all other parameters are set to default
     * @param key only users secret key
     * @param byteMask byte mask for {@link CipherTypeEnum}
     */
    public SecureCipherPipe(String key,  byte byteMask) {

		this(key, CipherMode2.ECB, byteMask);
        cipherKeyHash = key;
    }


    /**
     * encryptBytesFast generic encrypt bytes to bytes
     * @param inBytes array of bytes
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey users secret key for encryption
     * @param cmode2 {@link CipherMode2}
     * @return byte array of encrypted bytes
     */
    public static byte[] encryptBytesFast(byte[] inBytes, CipherEnum cipherAlgo, String secretKey, CipherMode2 cmode2)
                                throws InvalidCipherTextException {

        if (secretKey == null || secretKey.length() < 1)
            throw new IllegalArgumentException("hashKey");

        DbgWriter.msg(String.format("E: %-20s %d", cipherAlgo.toString(), inBytes.length), false);

        byte[] encryptBytes = inBytes;
        CryptParams cpParams = new CryptParams(cipherAlgo, secretKey, secretKey, cmode2);

        switch (cipherAlgo) {
            case CipherEnum.JAes:
                encryptBytes = new JAes(128, secretKey).encrypt(inBytes);
				break;
            // case Rsa:
            //    encryptBytes = new RsaCipher(Constants.RSA_PUB, Constants.RSA_PRV).encrypt(inBytes);
            //    break;
            case ZenMatrix:
                encryptBytes = (new ZenMatrix(secretKey, secretKey, false, KeyHash.Hex)).encrypt(inBytes, true);
                break;
            case ZenMatrix2:
                encryptBytes = (new ZenMatrix2(secretKey, secretKey, false)).encrypt(inBytes, true);
                break;


            case AesCcm:
            case AesGcm:
            case Ascon:
            case AsconAead128:
            case ChachaPoly:
            // case Ff3_1Fpe:
                 encryptBytes = new AeadCipher(cpParams, true).encrypt(inBytes);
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
                 encryptBytes = new WrapCipher(cpParams, true).encrypt(inBytes);
                 break;

            case ChaCha:
            case ChaCha7539:
            case HC128:
            case HC256:
            case Isaac:
            case RC4:
            case Salsa20:
            case Vmpc:
            case VmpcKsa3:
            case XChaCha20:
            case XSalsa20:
                encryptBytes = new StreamCipherBC(cpParams, true).encrypt(inBytes);
                break;


            default:
				// if (cipherAlgo != CipherEnum.XTea) {
                    encryptBytes = new BlockCipherBC(cpParams, true).encrypt(inBytes);
                // }
                // else {
                //     CryptBounceCastle cryptBounceCastle = new CryptBounceCastle(cpParams, true);
                //     encryptBytes = cryptBounceCastle.encrypt(inBytes);
                // }
                break;
        }

        DbgWriter.msg(String.format("E: %-20s %d", cipherAlgo.toString(), encryptBytes.length), false);
        return encryptBytes;
    }


    /**
     * Generic decrypt bytes to bytes
     * @param cipherBytes enrypted bytes
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey users secret key
     * @param cmode2 {@link CipherMode2}
     * @return decrypted bytes for one cipher algo
     */
    public static byte[] decryptBytesFast(byte[] cipherBytes, CipherEnum cipherAlgo, String secretKey, CipherMode2 cmode2)
                            throws InvalidCipherTextException {

        if (secretKey == null || secretKey.length() == 0)
            throw new IllegalArgumentException("secretKey");

        byte[] decryptBytes = cipherBytes; 
        CryptParams cpParams = new CryptParams(cipherAlgo, secretKey, secretKey, cmode2);
        DbgWriter.msg(String.format("E: %-20s %d", cipherAlgo.toString(), cipherBytes.length), false);


        switch (cipherAlgo) {
            case CipherEnum.JAes:
                decryptBytes = new JAes(128, secretKey).decrypt(cipherBytes);
                break;
            // case Rsa:
            //    decryptBytes = new RsaCipher(Constants.RSA_PUB, Constants.RSA_PRV).decrypt(cipherBytes);
            //    break;
            case ZenMatrix:
                decryptBytes = (new ZenMatrix(secretKey, secretKey, false, KeyHash.Hex)).decrypt(cipherBytes);
                break;
            case ZenMatrix2:
                decryptBytes = (new ZenMatrix2(secretKey, secretKey, false)).decrypt(cipherBytes);
                break;

            case AesCcm:
            case AesGcm:
            case Ascon:
            case AsconAead128:
            case ChachaPoly:
            // case Ff3_1Fpe:
                 decryptBytes =  new AeadCipher(cpParams, false).decrypt(cipherBytes);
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
                decryptBytes = new WrapCipher(cpParams, false).decrypt(cipherBytes);
                break;

            case ChaCha:
            case ChaCha7539:
            case HC128:
            case HC256:
            case Isaac:
            case RC4:
            case Salsa20:
            case Vmpc:
            case VmpcKsa3:
            case XChaCha20:
            case XSalsa20:
                decryptBytes = new StreamCipherBC(cpParams, false).decrypt(cipherBytes);
                break;


            default:
				// if (cipherAlgo != CipherEnum.XTea) {
                    decryptBytes = new BlockCipherBC(cpParams, false).decrypt(cipherBytes, true);
                //else {
                //    CryptBounceCastle cryptBounceCastle = new CryptBounceCastle(cpParams, true);
                //    decryptBytes = cryptBounceCastle.decrypt(cipherBytes);
                //}
                break;
        }

        DbgWriter.msg(String.format("E: %-20s %d", cipherAlgo.toString(), decryptBytes.length), false);
        // return EnDeCodeHelper.getBytesTrimNulls(decryptBytes);
        return decryptBytes; // TODO: EnDeCodeHelper.GetBytesTrimNulls(decryptBytes);
    }


    /**
     * merryGoRoundEncrpyt starts merry to go arround from left to right in clock hour cycle
     * @param inBytes plain byte[] to encrypt
     * @param hashKey user secret key to use for all symmetric cipher algorithms in the pipe
     * @param cmode2 {@link CipherMode2}
     * @return encrypted byte[]
     */
    public byte[] merryGoRoundEncrpyt(byte[] inBytes, String hashKey, CipherMode2 cmode2)
                    throws InvalidCipherTextException {

        if (inPipe.length == 0)
            return inBytes;

        if ((hashKey == null && cipherKeyHash == null) || (hashKey.length() == 0 && cipherKeyHash.length() == 0))
            throw new IllegalArgumentException("hashKey");

        int merry = 0;
        byte[] encryptedBytes = new byte[inBytes.length];
        System.arraycopy(inBytes, 0, encryptedBytes, 0, inBytes.length);
        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;

        for (CipherEnum cipher : inPipe) {

            String cipherHashKey = secureHashes[(merry % inPipe.length)].hash(cipherKeyHash);
            if ((++merry) > (inPipe.length -1)) merry = 0;

            encryptedBytes = encryptBytesFast(inBytes, cipher, cipherHashKey, cmode2); 
            inBytes = encryptedBytes;
        }

        return encryptedBytes;
    }

    /**
     * decrpytRoundGoMerry against clock turn -
     *    starts merry to turn arround from right to left against clock hour cycle
     * @param cipherBytes encrypted byte array
     * @param hashKey user secret key, normally email address
     * @param cmode2 {@link CipherMode2}
     * @return byte[]
     */
    public byte[] decrpytRoundGoMerry(byte[] cipherBytes, String hashKey, CipherMode2 cmode2) 
                    throws InvalidCipherTextException {

        if (inPipe.length == 0)
            return cipherBytes;

        if ((hashKey == null && cipherKeyHash == null) || (hashKey.length() == 0 && cipherKeyHash.length() == 0))
            throw new IllegalArgumentException("hashKey");

        cipherKeyHash = (hashKey != null && !hashKey.isEmpty()) ? hashKey : cipherKeyHash;        
        int roundsGo = inPipe.length - 1;

        byte[] decryptedBytes = new byte[cipherBytes.length];
        for (CipherEnum cipher : getOutPipe()) {

            String cipherHashKey = secureHashes[(roundsGo % inPipe.length)].hash(cipherKeyHash);
            if ((--roundsGo) < 0) roundsGo =  inPipe.length - 1;
            decryptedBytes = decryptBytesFast(cipherBytes, cipher, cipherHashKey, cmode2);
            cipherBytes = decryptedBytes;
        }

        return decryptedBytes;
    }

    /**
     * EncrpytTextGoRounds encrypts text with cipher pipe pipeline
     * @param inString plain text to encrypt
     * @param hashKey private hash key
     * @param cmode2 {@link CipherMode2}
     * @return UTF8 encoded encrypted String without binary data
     */
    public String encrpytTextGoRounds(String inString, String hashKey, CipherMode2 cmode2)
                                throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && !hashKey.isEmpty()) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        // Transform String to bytes
        byte[] inBytes = inString.getBytes(StandardCharsets.UTF_8);

		try {
            byte[] zippedBytes = (zType != ZipType.None) ? zType.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }
        // use EncrpytFileBytesGoRounds for operations zip before and pipe cycöe encryption
        byte[] encryptedBytes = merryGoRoundEncrpyt(inBytes, cipherKeyHash, cMode2);                

        // Encode pipes by encodingType, e.g. base64, uu, hex16, ...
        String encrypted = encodeType.encodeBytesToString(encryptedBytes);

        return encrypted;
    }


    /**
     * encrpytFileBytesGoRounds encrypts a data byte[] array
     * @param inBytes binary data
     * @param hashKey private key to be hashed in symmetric merry go round karusell with 8 different hash algos
     * @param cmode2 {@link CipherMode2}
     * @return binary data
     */
    public byte[] encrpytFileBytesGoRounds(byte[] inBytes, String hashKey, CipherMode2 cmode2)
                                throws InvalidCipherTextException {

        cipherKeyHash = (hashKey != null && !hashKey.isEmpty()) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        try {
            byte[] zippedBytes = (zType != ZipType.None) ? zType.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }
        // perform multi crypt pipe stages
        byte[] encryptedBytes = merryGoRoundEncrpyt(inBytes, cipherKeyHash, cMode2);

        return encryptedBytes;
    }


	/**
     * decryptTextRoundsGo
     * @param cryptedEncodedMsg encoded byte array
	 * @param hashKey  Unique deterministic key which will be hashed at each stage of with a different secure hash {@link KeyHash}.secureHashes
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException from bouncy-castle
	 * @throws IOException Input/OutputException
     */
    public String decryptTextRoundsGo(String cryptedEncodedMsg, String hashKey, CipherMode2 cmode2)
                            throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && !hashKey.isEmpty()) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        byte[] cipherBytes = encodeType.decodeStringToBytes(cryptedEncodedMsg);

        // perform multi crypt pipe stages
        byte[] intermediatBytes = decrpytRoundGoMerry(cipherBytes, cipherKeyHash, cMode2);

		// Unzip after all, if it's necessary
		byte[] decryptedBytes = (zType != ZipType.None) ? zType.unzip(intermediatBytes) : intermediatBytes;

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
     *  decodeDecrpytBytes
     * @param cipherBytes encoded byte array
	 * @param hashKey Unique deterministic key, which will be hashed with a different {@link KeyHash} secure hash at each stage of the pipe
     *                to generate a secure hashed key
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException
     */
    public byte[] decryptFileBytesRoundsGo(byte[] cipherBytes, String hashKey, EncodeEnum decoding, ZipType unzipAfter, CipherMode2 cmode2)
                                    throws InvalidCipherTextException  {

        cipherKeyHash = (hashKey == null || hashKey.length() == 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        // perform multi crypt pipe stages
        byte[] decryptedBytes = decrpytRoundGoMerry(cipherBytes, cipherKeyHash, cmode2);

        try {
            byte[] unzipBytes = (unzipAfter != zType.None) ?
                    zType.unzip(decryptedBytes) : decryptedBytes;
            decryptedBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }

        return decryptedBytes;
    }

	/**
     * encrpytGoRounds encrypts a data byte[] array
     * @param inBytes binary data
     * @param hashKey prviate key for encryption, will be hashed to a different hashKey at each stage of pipe
     * @param cmode2 {@link CipherMode2}
     * @return encrypted binary data bytes
     */
    public byte[] encrpytGoRounds(byte[] inBytes, String hashKey, CipherMode2 cmode2)
                            throws InvalidCipherTextException {

        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        try {
            byte[] zippedBytes = (zType != ZipType.None) ? zType.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }

        return merryGoRoundEncrpyt(inBytes, cipherKeyHash, cMode2);
    }


	/**
     * decrpytRoundsGo decrypts encrypted bytes
     * @param cipherBytes encrypted binary data
     * @param hashKey prviate key for encryption
     * @param cmode2 {@link CipherMode2}
     * @return decrypted bytes
     */
    public byte[] decrpytRoundsGo(byte[] cipherBytes, String hashKey, ZipType unzipAfter, CipherMode2 cmode2)
            throws InvalidCipherTextException {
        
        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;
        byte[] decryptedBytes = decrpytRoundGoMerry(cipherBytes, cipherKeyHash, cMode2);
        try {
            byte[] unzipBytes = (zType != ZipType.None) ?
                    zType.unzip(decryptedBytes) : decryptedBytes;
            decryptedBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }
        return decryptedBytes;
    }

    @Deprecated
    public String encrpytEncode(byte[] inBytes, String hashKey, CipherMode2 cmode2)
                        throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        try {
            byte[] zippedBytes = (zType != ZipType.None) ? zType.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }

        byte[] outBytes = merryGoRoundEncrpyt(inBytes, cipherKeyHash, cMode2);

        String cryptedEncoded = encodeType.encodeBytesToString(outBytes);
        return cryptedEncoded;
    }


    /**
     *  encryptEncodeBytes
     * @param inBytes String to encrypt multiple times
     * @param hashKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *     /// and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
     * @param cmode2 {@link CipherMode2}
     * @return encrypted byte array
     * @throws InvalidCipherTextException
     * @throws IllegalArgumentException
	 * @throws IOException
     */
    public byte[] encryptEncodeBytes(byte[] inBytes, String hashKey, CipherMode2 cmode2)
            throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        try {
            byte[] zippedBytes = (zType != ZipType.None) ? zType.zip(inBytes) : inBytes;
            inBytes = zippedBytes;
        } catch (Exception exZip) {
            DbgWriter.msgex(exZip, true);
        }

        byte[] outBytes = merryGoRoundEncrpyt(inBytes, cipherKeyHash, cMode2);

        byte[] encryptedBytes = new byte[0];
        if (encodeType != EncodeEnum.None)
        {
            String cryptedEncoded = encodeType.encodeBytesToString(outBytes);
            encryptedBytes = cryptedEncoded.getBytes(Charset.forName("UTF-8"));
        }
        else
            encryptedBytes = outBytes;

        return encryptedBytes;
    }


    @Deprecated
    public byte[] decodeDecrpyt(String encoded, String hashKey, CipherMode2 cmode2)
                        throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && !hashKey.isEmpty()) ? hashKey : cipherKeyHash;
        cMode2 = cmode2;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;

        byte[] cipherBytes = encodeType.decodeStringToBytes(encoded);
        byte[] outBytes = decrpytRoundGoMerry(cipherBytes, cipherKeyHash, cMode2);

        try {
            byte[] unzipBytes = (zType != ZipType.None) ?
                    zType.unzip(outBytes) : outBytes;
            outBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }
        return outBytes;
    }


    /**
     *  decodeDecrpytBytes
     * @param encodedBytes encoded byte array
     * @param hashKey Unique deterministic key for either generating the mix of symmetric cipher algorithms in the crypt pipeline
     *      	and unique crypt key for each symmetric cipher algorithm in each stage of the pipe
     * @param cmode2 {@link CipherMode2}
     * @return plain bytes
     * @throws InvalidCipherTextException
     * @throws IllegalArgumentException
	 * @throws IOException
     */
    public byte[] decodeDecrpytBytes(byte[] encodedBytes, String hashKey, CipherMode2 cmode2)
                                throws InvalidCipherTextException, IOException {

        cipherKeyHash = (hashKey != null && hashKey.length() > 0) ? hashKey : cipherKeyHash;
        zType = ZipType.GZip;
        encodeType = EncodeEnum.Base64;
        cMode2 = cmode2;

        byte[] cipherBytes = encodedBytes;
        if (encodeType != EncodeEnum.None)  {
            String encoded =  new String(encodedBytes, StandardCharsets.UTF_8);
            cipherBytes = encodeType.decodeStringToBytes(encoded);
        }

        byte[] outBytes = decrpytRoundGoMerry(cipherBytes, cipherKeyHash, cMode2);

        try {
            byte[] unzipBytes = (zType != ZipType.None) ?
                    zType.unzip(outBytes) : outBytes;
            outBytes = unzipBytes;
        } catch (Exception exUnzip) {
            DbgWriter.msgex(exUnzip, true);
        }

        return outBytes;
    }


    /**
     * cryptCodeBytes encrypt or decrypt bytes
     * @param inBytes bytes to transform
     * @param secretKey user's key
     * @param directionDecrypt true for decrypt, false for encrypt
     * @param cmode2 {@link CipherMode2}
     * @return transformed bytes
     */
    public byte[] cryptCodeBytes(byte[] inBytes, String secretKey,
                                 boolean directionDecrypt, CipherMode2 cmode2) {
        byte[] outBytes;
        try {
            outBytes = (!directionDecrypt) ?
                    encryptEncodeBytes(inBytes, secretKey, cmode2) :
                    decodeDecrpytBytes(inBytes, secretKey, cmode2);
        } catch (Exception exc) {
            throw new CException("Exception in CryptCodeBytes", (Throwable)exc);
        }
        return outBytes;
    }

}
