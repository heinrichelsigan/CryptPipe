/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 1.0.1
 * @since            API 27 Oreo 8.1
 *
 *
 * Coded 2021-2026 by
 * <a href="mailto:he@area23.at">Heinrich.Elsigan</a><a href="https://area23.at">area23.at</a>
 */

package eu.cqrxs.crypt.cipher.block;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.block.BlockCipherBC;
import eu.cqrxs.crypt.encoding.EncodeEnum;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import eu.cqrxs.util.DbgWriter;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.CTSBlockCipher;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.modes.GOFBBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 * CryptBouncyCastle generic crypt wrapper class
 * great thanks to the legion of bouncycastle.com
 */
public class CryptBounceCastle  {

    private String privateKey = "";

    private String privateHash = "";

    private byte[] tmpKey, tmpIv;

    static byte[] key, iv;

    public int size, keyLen, ivLen;
    public String mode;

    public CipherMode2 cmode2;

    public BlockCipher cryptoBlockCipher;
    public CipherParameters cipherParameters;
    public BlockCipherPadding CryptoBlockCipherPadding;
	
	protected BufferedBlockCipher bufBlockChiph;

    protected PaddedBufferedBlockCipher padBufBlockCiph;


    /**
     * parameterless default constructor
     */
    public CryptBounceCastle()  {
        cryptoBlockCipher = null;
        CryptoBlockCipherPadding = null;
        keyLen = 32;
        ivLen = 32;
        size = 256;
        mode = "ECB";
        cmode2 = CipherMode2.ECB;

        initKeys();
    }

    public void initKeys() {

        privateKey = "";
        privateHash = "";
        tmpKey = new byte[keyLen];
        tmpIv = new byte[ivLen];

        key = new byte[keyLen];
        iv = new byte[ivLen];
		/*
		for (int i = 0; i < keyLen; i++) {
			key[i] = (byte)0;
			tmpKey[i] = (byte)0;
			if (i < ivLen) {
				iv[i] = (byte)0;
				tmpIv[i] = (byte)0;
			}
		}
		*/
    }

    public CryptBounceCastle(CryptParams cparams) {


        switch (cparams.cipher) {
            case CipherEnum.Aes:
                cryptoBlockCipher = new AESEngine();
                break;
            // case CipherEnum.JAes:
            //     cryptoBlockCipher = new JAes(size);
            //     size = 128;
            //     break;
            case CipherEnum.AesLight:
                cipherParameters = cparams.setSizeKeyIvLen(128, 32, 32, false);
                cryptoBlockCipher = new AESLightEngine();
                break;
            case CipherEnum.Aria:
                cipherParameters = cparams.setSizeKeyIvLen(128, 32, 32, false);
                cryptoBlockCipher = new ARIAEngine();
                break;
            case CipherEnum.BlowFish:
                cipherParameters = cparams.setSizeKeyIvLen(64, 8, 8, false);
                cryptoBlockCipher = new BlowfishEngine();
                break;
            case CipherEnum.Fish2:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new TwofishEngine();
                break;
            case CipherEnum.Fish3:
                cipherParameters = cparams.setSizeKeyIvLen(256, 32, 32, false);
                cryptoBlockCipher = new ThreefishEngine(size);
                break;
            case CipherEnum.Camellia:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new CamelliaEngine();
                break;
            case CipherEnum.CamelliaLight:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new CamelliaLightEngine();
                break;
            case CipherEnum.Cast5:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new CAST5Engine();
                break;
            case CipherEnum.Cast6:
                cipherParameters = cparams.setSizeKeyIvLen(256, 32, 32, false);
                cryptoBlockCipher = new CAST6Engine();
                break;
            case CipherEnum.Des:
                cryptoBlockCipher = new DESEngine();
                cipherParameters = cparams.setSizeKeyIvLen(64, 8, 8, false);
                break;
            case CipherEnum.Des3:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 8, false);
                cryptoBlockCipher = new DESedeEngine();
                break;
            case CipherEnum.Dstu7624:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new DSTU7624Engine(size);
                break;
            case CipherEnum.Gost28147:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new GOST28147Engine();
                break;
            case CipherEnum.Idea:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new IDEAEngine();
                break;
            case CipherEnum.Noekeon:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new NoekeonEngine();
                break;
            case CipherEnum.RC2:
                cipherParameters = cparams.setSizeKeyIvLen(128, 32, 32, false);
                cryptoBlockCipher = new RC2Engine();
                break;
            case CipherEnum.RC532:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new RC532Engine();
                break;
            case CipherEnum.RC564:
                cipherParameters = cparams.setSizeKeyIvLen(64, 32, 32, false);
                cryptoBlockCipher = new RC564Engine();
                break;
            case CipherEnum.RC6:
                // size = 128;
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new RC6Engine();
                break;
            case CipherEnum.Rijndael:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new RijndaelEngine();
                break;
            case CipherEnum.Seed:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new SEEDEngine();
                break;
            case CipherEnum.Serpent:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new SerpentEngine();
                break;
            case CipherEnum.SM4:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new SM4Engine();
                break;
            case CipherEnum.SkipJack:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new SkipjackEngine();
                break;
            case CipherEnum.Tea:
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new TEAEngine();
                break;
            case CipherEnum.Tnepres:
                cipherParameters = cparams.setSizeKeyIvLen(128, 32, 32, false);
                cryptoBlockCipher = new TnepresEngine();
                break;
            case CipherEnum.XTea:
                size = 128;
                cipherParameters = cparams.setSizeKeyIvLen(128, 16, 16, false);
                cryptoBlockCipher = new XTEAEngine();
                break;
            // case CipherEnum.ZenMatrix:
            //     cipherParameters = cparams.setSizeKeyIvLen(16, 16, 16, false);
            //     // TODO: port it to java
            //     cryptoBlockCipher = new ZenMatrix(size);
            //     break;
            default:
                cipherParameters = cparams.setCipherParameters(false);
                cryptoBlockCipher = new AESEngine();
                break;
        }
        size = Math.min(cparams.size, cryptoBlockCipher.getBlockSize());
    }

    /**
     * Generic CryptBounceCastle constructor
     * @param cparams parameters to crypt
     * @param init init first time with a new key
     */
    @SuppressWarnings("deprecation")
    public CryptBounceCastle(CryptParams cparams, boolean init)  {

        this(cparams);
        if (cryptoBlockCipher.getAlgorithmName() == "RC564" || cryptoBlockCipher.getAlgorithmName() == "RC5-64")
            cryptoBlockCipher = new RC564Engine();

        CryptoBlockCipherPadding = new org.bouncycastle.crypto.paddings.ZeroBytePadding();
        keyLen = cparams.keyLen;
        ivLen = cparams.ivLen;
        size = Math.min(cparams.size, cryptoBlockCipher.getBlockSize());
        // size = cparams.size;
        mode = cparams.getMode();
        cmode2 = cparams.cmode2;

        if (init) {
            initKeys();

            if (cparams.key == null || cparams.key.isEmpty())
                throw new IllegalArgumentException("cparams.Key");

            privateKey = cparams.key;
            privateHash = (cparams.hash == null || cparams.hash.isEmpty()) ? "" : cparams.hash;

            tmpKey = privateKey.getBytes(Charset.forName("UTF-8"));
            tmpIv = privateHash.getBytes(Charset.forName("UTF-8"));

            int minKeyLen = (keyLen < tmpKey.length) ? keyLen : tmpKey.length;
            int minIvLen = (ivLen < tmpIv.length) ? ivLen : tmpIv.length;
            System.arraycopy(tmpKey, 0, key, 0, minKeyLen);
            System.arraycopy(tmpIv, 0, iv, 0, minIvLen);
        }
        else {
            if (tmpKey == null || tmpIv == null || tmpKey.length <= 1 || tmpIv.length <= 1)
            {
                tmpKey = new byte[keyLen];
                tmpIv = new byte[ivLen];
                System.arraycopy(key, 0, tmpKey, 0, keyLen);
                System.arraycopy(iv, 0, tmpIv, 0, ivLen);
            }
        }
    }


    /**
     * getUserKeyBytes gets symmetric cipher private byte[KeyLen] encryption / decryption key
     * @param secretKey user secret key, default email address
     * @param secretHash user host ip address
     * @return array of bytes with length keyLen
     */
    protected byte[] getUserKeyBytes(String secretKey, String secretHash) {
        privateKey = secretKey;
        privateHash = secretHash;

        tmpKey = new byte[keyLen];
        tmpKey = secretKey.getBytes(Charset.forName("UTF-8"));

        if (tmpKey.length < keyLen)
            throw new IllegalArgumentException("key tmpKey.ToHexString() is shorten then KeyLen " + keyLen);

        tmpIv = new byte[ivLen];
        tmpIv = secretHash.getBytes(Charset.forName("UTF-8"));

        int maxKeyLen = (keyLen > tmpKey.length) ? tmpKey.length : keyLen;
        int maxIvLen = (ivLen > tmpIv.length) ? tmpIv.length : ivLen;

        key = new byte[keyLen];
        iv = new byte[ivLen];
        for (int i = 0; i < keyLen; i++) {
            key[i] = (byte)0;
            if (i < ivLen) {
                iv[i] = (byte)0;
            }
        }

        System.arraycopy(tmpKey, 0, key, 0, maxKeyLen);
        System.arraycopy(tmpIv, 0, iv, 0, maxIvLen);

        byte[] keyBytes = CryptHelper.tarBytes(key, iv);
        return keyBytes;
    }


    /**
     * canAlgoKeyIV
     * @param cryptoBlockCipher {@link BlockCipher}
     * @return true, if algo handles initialization with key and initialization vector
     */
    protected boolean canAlgoKeyIV(BlockCipher cryptBlockCipher) {
        if (cryptBlockCipher == null)
            cryptBlockCipher = cryptoBlockCipher;
        String algoName = cryptoBlockCipher.getAlgorithmName().toUpperCase();
        if (algoName.startsWith("AES") || algoName.startsWith("RIJNDAEL"))
            return false;
        if (algoName.startsWith("ARIA") || algoName.startsWith("ASCON"))
            return false;
        if (algoName.startsWith("CAST") || algoName.startsWith("GOST"))
            return false;
        if (algoName.startsWith("RC") || algoName.startsWith("IDEA"))
            return false;
        if (algoName.startsWith("SKIPJACK") || algoName == "DESEDE")
            return false;
        if (algoName.startsWith("TEA") || algoName.startsWith("XTEA"))
            return false;
        return true;
    }

	/**
     * switchCipherMode2
     * @param padBufChffre {@link PaddedBufferedBlockCipher} initial
	 * @param cMode {@link CipherMode2}
     * @return PaddedBufferedBlockCipher modified {@link PaddedBufferedBlockCipher}
     */
    private PaddedBufferedBlockCipher switchCipherMode2(
					PaddedBufferedBlockCipher padBufChffre, 
					CipherMode2 cMode) {
						
		return BlockCipherBC.switchPadBufCiphByCipherMode2(
						padBufChffre, 
						cryptoBlockCipher,
						CryptoBlockCipherPadding, 
						cMode,
						size);
	}        

    /***
     *  Generic CryptBounceCastle encrypt member function
     *  difference between out parameter encryptedData and return value, are 2 different encryption methods, but with the same result at the end
     * @param plainData plain data byte[] array
     * @return encrypted byte[] array
     */
    @SuppressWarnings("deprecation")
    public byte[] encrypt(byte[] plainData)  throws InvalidCipherTextException {
        var cipher = cryptoBlockCipher;
        plainData = (cryptoBlockCipher.getAlgorithmName() == "RC564" ||
					cryptoBlockCipher.getAlgorithmName() == "RC5-64") ?
						EnDeCodeHelper.getBytesFromBytes(plainData, 64, true) : plainData;

		
		padBufBlockCiph = new PaddedBufferedBlockCipher(
								cryptoBlockCipher, CryptoBlockCipherPadding);
		if (CryptHelper.isNullByteArray(iv)) {
			cmode2 = CipherMode2.ECB; 
		}
		padBufBlockCiph = BlockCipherBC.switchPadBufCiphByCipherMode2(
							padBufBlockCiph, 
							cryptoBlockCipher,
							CryptoBlockCipherPadding, 
							cmode2,
							size);
						
		bufBlockChiph = (BufferedBlockCipher)padBufBlockCiph;

        CipherParameters keyParam;
        if (cryptoBlockCipher.getAlgorithmName() == "RC564" ||
			cryptoBlockCipher.getAlgorithmName() == "RC5-64")
			keyParam = new org.bouncycastle.crypto.params.RC5Parameters(key, 2);
        else
            keyParam = new org.bouncycastle.crypto.params.KeyParameter(key);
        
		CipherParameters keyParamIV = new org.bouncycastle.crypto.params.ParametersWithIV(keyParam, iv);

        if (cmode2 == CipherMode2.ECB || !canAlgoKeyIV(cryptoBlockCipher))
            bufBlockChiph.init(true, keyParam);
        else
            bufBlockChiph.init(true, keyParamIV);
        
        // encryptedData = bufBlockChiph.ProcessBytes(plainData);

        int outputSize = bufBlockChiph.getOutputSize(plainData.length);
        byte[] cipherData = new byte[outputSize];
        int result = bufBlockChiph.processBytes(plainData, 0, plainData.length, cipherData, 0);
        bufBlockChiph.doFinal(cipherData, result);

        return cipherData;
    }

    /**
     * Generic CryptBounceCastle decrypt member function
     * difference between out parameter decryptedData and return value, are 2 different decryption methods, but with the same result at the end
     * @param cipherData encrypted byte[] arrey
     * @return decrypted plain byte[] data
     */
    @SuppressWarnings("deprecation")
    public byte[] decrypt(byte[] cipherData) throws InvalidCipherTextException {
        var cipher = cryptoBlockCipher;
       
		padBufBlockCiph = new PaddedBufferedBlockCipher(
                        cryptoBlockCipher, CryptoBlockCipherPadding);
		if (CryptHelper.isNullByteArray(iv)) {
			cmode2 = CipherMode2.ECB; 
		}
		padBufBlockCiph = BlockCipherBC.switchPadBufCiphByCipherMode2(
							padBufBlockCiph,
                            cryptoBlockCipher,
							CryptoBlockCipherPadding, 
							cmode2,
							size);
        // bufBlockChiph.Reset()
		
		bufBlockChiph = (BufferedBlockCipher)padBufBlockCiph;

        CipherParameters keyParam;
        if (cryptoBlockCipher.getAlgorithmName() == "RC564" || cryptoBlockCipher.getAlgorithmName() == "RC5-64")
            keyParam = new org.bouncycastle.crypto.params.RC5Parameters(key, 2);
        else
            keyParam = new org.bouncycastle.crypto.params.KeyParameter(key);

        CipherParameters keyParamIV = new ParametersWithIV(keyParam, iv);

        // Decrypt with initialization vector only when !ECB + algorithm is IV capable

        if (cmode2 == CipherMode2.ECB || !canAlgoKeyIV(cryptoBlockCipher))
            bufBlockChiph.init(false, keyParam);
        else
            bufBlockChiph.init(false, keyParamIV);

        // decryptedData = bufBlockChiph.ProcessBytes(cipherData);        

        int result = 0, bs = 0;
        int outputSize = bufBlockChiph.getOutputSize(cipherData.length);
        byte[] plainData = new byte[outputSize];
        byte[] decryptedData = new byte[outputSize];
        try
        {
            result = bufBlockChiph.processBytes(cipherData, 0, cipherData.length, plainData, 0);
            bufBlockChiph.doFinal(plainData, result);
        }
        catch (Exception exDecrypt)
        {
            DbgWriter.msg("CryptBounceCastle " + cryptoBlockCipher.getAlgorithmName() + ": Exceptíon on decrypting final block" + exDecrypt.toString(), false);
            try
            {
                plainData = new byte[outputSize];
                result = bufBlockChiph.processBytes(cipherData, 0, cipherData.length, plainData, 0);
            }
            catch (Exception exDecrypt2)
            {
                DbgWriter.msg("CryptBounceCastle " + cryptoBlockCipher.getAlgorithmName() + ": Exceptíon on 2x decrypting final block: " + exDecrypt2.toString(), false);
                // plainData = new byte[outputSize];
                bs = bufBlockChiph.doFinal(plainData, result);
            }
        }

        if (cryptoBlockCipher.getAlgorithmName() == "RC564" || cryptoBlockCipher.getAlgorithmName() == "RC5-64")
            return EnDeCodeHelper.getBytesTrimNulls(plainData);

        return plainData;
    }

    /***
     * Generic CryptBounceCastle encryptString method
     * @param inString plain String to encrypt
     * @param encodingType {@link EncodeEnum} beware to use uu in TestWebForm in C#
     *                                       because Form validation thinks,
     *                                       that brackets are HTML, XML injection
     * @return encoded encrypted String, default base64 encoded
     */
    public String encryptString(String inString, EncodeEnum encodingType)
            throws InvalidCipherTextException, IOException {

        byte[] plainTextData = inString.getBytes(StandardCharsets.UTF_8);
        byte[] encryptedBytes = encrypt(plainTextData);
        String crypteds = encodingType.encodeBytesToString(encryptedBytes);

        return crypteds;
    }


    /***
     * Generic CryptBounceCastle decryptString method
     * @param inCryptString encoded encrypted String, default base64 encoded
     * @param encodingType {@link EncodeEnum}
     * @return plain text decrypted String
     */
    public String decryptString(String inCryptString, EncodeEnum encodingType)
            throws InvalidCipherTextException, IOException {

        byte[] cipherBytes = encodingType.decodeStringToBytes(inCryptString);
        byte[] plainData = decrypt(cipherBytes);
        String plaintexts = plainData.toString();
        // nDeCodeHelper.GetString(plainData).TrimEnd('\0');

        return plaintexts;
    }


    public boolean IsNullByteArray(byte[] bytes) {
        if (bytes == null || bytes.length < 1)
            return true;
        for (int i = 0; i < bytes.length; i++) {
            if (bytes[i] != (byte)0)
                return false;
        }

        return true;
    }


}