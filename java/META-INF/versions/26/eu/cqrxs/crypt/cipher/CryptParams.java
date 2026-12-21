/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher;

import eu.cqrxs.crypt.cipher.aead.*;
import eu.cqrxs.crypt.cipher.wrap.*;
import eu.cqrxs.crypt.cipher.stream.StreamCipherBC;
import eu.cqrxs.crypt.cipher.block.*;
// import eu.cqrxs.crypt.cipher.block.CryptBounceCastle;
// import eu.cqrxs.crypt.cipher.block.JAes;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix2;
// import eu.cqrxs.crypt.cipher.block.ZenMatrix3;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CipherPipe;
import eu.cqrxs.crypt.cipher.SecureCipherPipe;
import eu.cqrxs.crypt.hash.KeyHash;
import eu.cqrxs.util.Constants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

import java.nio.charset.StandardCharsets;

/**
 * Crypt Params
 */
@SuppressWarnings("deprecation")
public class CryptParams {

    public CipherEnum cipher;

    public String getAlgorithmName() {
        return cipher.getName();
    }

    public void setAlgorithmName(String algo) {
        cipher = CipherEnum.valueOf(algo);
    }

    /**
     * getMode()
     * @return {@link String} with 3 characters for {@link CipherMode2}
     */
    public String getMode() { return cmode2.getName(); }

    public String key, hash;

    public byte[] keyBytes, hashBytes;

    public CipherMode2 cmode2;

    public int size, blockSize;
    public int keyLen, ivLen;

    public KeyHash keyHashing;

    public BlockCipher blockCipher;
    public StreamCipher streamCipher;
    public CipherParameters cipherParameters;
    public KeyParameter keyParam;;


    /**
     * CryptParams(CipherEnum cparameter less default constructor
     */
    public CryptParams() {
        cipher = CipherEnum.Aes;
        size = 256;
        keyLen = 32;
        ivLen = 32;
        cmode2 = CipherMode2.ECB;
        //noinspection deprecation
        keyBytes = new byte[keyLen];
        hashBytes = new byte[ivLen];
        blockCipher = null;
        streamCipher = null;
        keyHashing = KeyHash.Hex;
        // blockSize = blockCipher.getBlockSize();
    }


    /**
     * CryptParams(CipherEnum constructor
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey user key for encryption {@link String}
     * @param keyHashed hashed user key
     * @param keyHash {@link KeyHash}
     * @param cMode2 {@link CipherMode2}
     */
    public CryptParams(CipherEnum cipherAlgo,
                       String secretKey,
                       String keyHashed,
                       KeyHash keyHash,
                       CipherMode2 cMode2
                    ) {
        this();
        cipher = cipherAlgo;
        keyHashing = keyHash;
        key = (secretKey == null || secretKey.isEmpty()) ? Constants.AUTHOR_EMAIL : secretKey;
        hash = (keyHashed == null || keyHashed.isEmpty()) ? keyHashing.hash(secretKey) : keyHashed;
        cmode2 = cMode2;


        setCipherEngineWithKeyIvSize(cipher,
                secretKey.getBytes(StandardCharsets.UTF_8),
                hash.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * CryptParams(CipherEnum constructor
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey user key for encryption {@link String}
     * @param keyHash {@link KeyHash}
     * @param cMode2 {@link CipherMode2}
     */
    public CryptParams(CipherEnum cipherAlgo,
                       String secretKey,
                       KeyHash keyHash,
                       CipherMode2 cMode2) {
        this(cipherAlgo, secretKey, keyHash.hash(secretKey), keyHash, cMode2);
    }

    /***
     * constructs a  CryptParams object by {@link CipherEnum}
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey user key for encryption {@link String}
     * @param keyHashed hashed user key
     * @param cMode2 {@link CipherMode2}
     */
    public CryptParams(CipherEnum cipherAlgo,
                       String secretKey,
                       String keyHashed,
                       CipherMode2 cMode2) {
        this(cipherAlgo, secretKey, keyHashed, KeyHash.Hex, cMode2);
    }

    /***
     * constructs a  CryptParams object by {@link CipherEnum}
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey user key for encryption {@link String}
     * @param keyHashed hashed user key
     */
    public CryptParams(CipherEnum cipherAlgo,
                       String secretKey,
                       String keyHashed) {
        this(cipherAlgo, secretKey, keyHashed, CipherMode2.ECB);
    }

    /***
     * Constructs instance via another object instance
     * @param cryptParams another instance
     */
    public CryptParams(CryptParams cryptParams) {
        this(cryptParams.cipher, cryptParams.key, cryptParams.hash,
            cryptParams.keyHashing, cryptParams.cmode2);
    }


    /**
     * setCipherEngineWithKeyIvSize
     * creates a blockCipherEngine or StreamCipherEngine with correct sizes
     * @param cipher {@link CipherEnum}
     * @param keyed byze[]  array of key
     * @param hashed byze[]  array of hash iv
     */
    public void setCipherEngineWithKeyIvSize(
            CipherEnum cipher, byte[] keyed, byte[] hashed)  {

		setSizeKeyIvLen(256, 32, 32);

        switch (cipher) {
            case CipherEnum.Aes:
                blockCipher = new AESEngine();
                break;
            case CipherEnum.JAes:
                blockCipher = new JAes(size);
                size = 128;
                break;
            case CipherEnum.AesLight:
				setSizeKeyIvLen(128, 32, 32);
                blockCipher = new AESLightEngine();
                break;
            case CipherEnum.Aria:
				setSizeKeyIvLen(128, 32, 32);
                blockCipher = new ARIAEngine();
                break;
            case CipherEnum.BlowFish: ;
                setSizeKeyIvLen(64, 8,  8);
				blockCipher = new BlowfishEngine();               
                break;
            case CipherEnum.Fish2:
                setSizeKeyIvLen(128, 16,  16);
				blockCipher = new TwofishEngine();                
                break;
            case CipherEnum.Fish3:
				setSizeKeyIvLen(256, 32,  32);
                blockCipher = new ThreefishEngine(size);
                break;
            case CipherEnum.Camellia:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new CamelliaEngine();                
                break;
            case CipherEnum.CamelliaLight:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new CamelliaLightEngine();                
                break;
            case CipherEnum.Cast5:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new CAST5Engine();                
                break;
            case CipherEnum.Cast6:
				setSizeKeyIvLen(256, 32,  32);
                blockCipher = new CAST6Engine();
                break;
            case CipherEnum.Des:
                blockCipher = new DESEngine();
                setSizeKeyIvLen(64, 8, 8);
                break;
            case CipherEnum.Des3:
				setSizeKeyIvLen(128, 16,  8);
                blockCipher = new DESedeEngine();                
                break;
            case CipherEnum.Dstu7624:
                setSizeKeyIvLen(128, 16,  16);
                blockCipher = new DSTU7624Engine(size);
                break;
            case CipherEnum.Gost28147:
                blockCipher = new GOST28147Engine();
                break;
            case CipherEnum.Idea:
                blockCipher = new IDEAEngine();
                break;
            case CipherEnum.Noekeon:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new NoekeonEngine();                
                break;
            case CipherEnum.RC2:
				setSizeKeyIvLen(128, 32,  32);
                blockCipher = new RC2Engine();
                break;
            case CipherEnum.RC532:
                blockCipher = new RC532Engine();
                break;
            case CipherEnum.RC564:
				setSizeKeyIvLen(64, 32,  32);
				blockCipher = new RC564Engine();                
                break;
            case CipherEnum.RC6:
				// size = 128;
                blockCipher = new RC6Engine();                
                break;
            case CipherEnum.Rijndael:
                blockCipher = new RijndaelEngine();
                break;
            case CipherEnum.Seed:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new SEEDEngine();                
                break;
            case CipherEnum.Serpent:
                setSizeKeyIvLen(128, 16,  16);
				blockCipher = new org.bouncycastle.crypto.engines.SerpentEngine();                
                break;
            case CipherEnum.SM4:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new SM4Engine();                
                break;
            case CipherEnum.SkipJack:
                blockCipher = new SkipjackEngine();
                break;
            case CipherEnum.Tea:
				setSizeKeyIvLen(128, 16,  16);
                blockCipher = new TEAEngine();                
                break;
            case CipherEnum.Tnepres:
				setSizeKeyIvLen(128, 32,  32);
                blockCipher = new TnepresEngine();                
                break;
            case CipherEnum.XTea:
                size = 128;
				setSizeKeyIvLen(128, 16, 16);
                blockCipher = new XTEAEngine();                
                break;
            case CipherEnum.ZenMatrix:
                setSizeKeyIvLen(16, 16,  16);
                // TODO: port it to java
                blockCipher = new ZenMatrix(size);
                break;
            /*)
            case ZenMatrix2:
                // throw new NotImplementedException("ZenMatrix2 IBlockCipher interface not implemented");)
                size = 32;
                keyLen = 16;
                // TODO: port it to java
                // blockCipher = new ZenMatrix2();
                // break;
             */
            case CipherEnum.ChaCha:
				setKeyIvLen(32, 8);
                streamCipher = new ChaChaEngine();                
                break;
            case CipherEnum.ChaCha7539:
				setKeyIvLen(32, 12);
                streamCipher = new ChaCha7539Engine();                
                break;
            case CipherEnum.XChaCha20:
				setKeyIvLen(32, 24);
                streamCipher = new XChaCha20Engine();                
                break;
            case CipherEnum.HC128:
				setKeyIvLen(16, 16);
                streamCipher = new HC128Engine();                
                break;
            case CipherEnum.HC256:
				setKeyIvLen(32, 16);
                streamCipher = new HC256Engine();                
                break;
            case CipherEnum.RC4:
                streamCipher = new RC4Engine();
                break;
            case CipherEnum.Isaac:
                streamCipher = new ISAACEngine();
                break;
            case CipherEnum.Salsa20:
				setKeyIvLen(32, 8);
                streamCipher = new Salsa20Engine();                
                break;
            case CipherEnum.XSalsa20:
				setKeyIvLen(32, 24);
                streamCipher = new XSalsa20Engine();                
                break;
            case CipherEnum.Vmpc: // VmpcK
                streamCipher = new VMPCEngine();
                break;
            case CipherEnum.VmpcKsa3: // VmpcK
                streamCipher = new VMPCKSA3Engine();
                break;

            case CipherEnum.AesCcm:
            case CipherEnum.AesGcm:
            case CipherEnum.Ascon:
            case CipherEnum.AsconAead128:
                blockCipher = new AESEngine();
                setKeyIvLen(16, 16);
                break;

            case CipherEnum.ChachaPoly:
                blockCipher = new AESEngine();
                setKeyIvLen(32, 12);
                break;

			case CipherEnum.AesWrapPad:
			case CipherEnum.AriaWrapPad:
                blockCipher = new AESEngine();
                setKeyIvLen(16, 4);
                break;

			case CipherEnum.CamelliaWrap:
			case CipherEnum.Des3Wrap:
			case CipherEnum.RC2Wrap:
			case CipherEnum.Rfc3211Wrap:
			case CipherEnum.Rfc3394Wrap:
			case CipherEnum.Rfc5649Wrap:               
			case CipherEnum.SeedWrap:
                blockCipher = new AESEngine();
                setKeyIvLen(16, 8);
                break;
				

			case CipherEnum.DstuWrap:
				blockCipher = new AESEngine();
				setKeyIvLen(32, 16);
				break;				

            default:
                blockCipher = new AESEngine();
                break;
        }

        if (streamCipher == null) {
            try {
                blockSize = blockCipher.getBlockSize();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        keyBytes = new byte[keyLen];
        hashBytes = new byte[ivLen];

        if (keyLen > 0)
            keyed = CryptHelper.stretchCutToLength(keyed, keyLen);
        if (ivLen > 0)
            hashed = CryptHelper.stretchCutToLength(hashed, ivLen);

        System.arraycopy(keyed, 0, keyBytes, 0, keyLen);
        System.arraycopy(hashed, 0, hashBytes, 0, ivLen);

        keyParam = new KeyParameter(keyBytes);
        cipherParameters =  new ParametersWithIV(keyParam, hashBytes);

        if (streamCipher != null)  {
            cipherParameters = (cipher == CipherEnum.Isaac || cipher == CipherEnum.RC4) ?
                    keyParam : new ParametersWithIV(keyParam, hashBytes);
        }

        // return ;

    }


    protected void setKeyIvLen(int keylen, int ivlen) {
        keyLen = (keylen < 1) ? 32 : keylen;
        ivLen = (ivlen < 1) ? 32 : ivlen;
    }

    protected void setSizeKeyIvLen(int blocksize, int keylen, int ivlen) {
        setKeyIvLen(keylen, ivlen);
        size = (blocksize < 0) ? 256 : blocksize;
    }

}
