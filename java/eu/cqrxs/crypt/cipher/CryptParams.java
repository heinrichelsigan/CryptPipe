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
	public AeadCipherEnum aeadCipher;
	public WrapCipherEnum wrapCipher;

    public String getAlgorithmName() {
        return cipher.getName();
    }

    public void setAlgorithmName(String algo) {
        cipher = CipherEnum.valueOf(algo);
    }

    /**
     * getMode()
     *
     * @return {@link String} with 3 characters for {@link CipherMode2}
     */
    public String getMode() {
        return cmode2.getName();
    }

    public String key, hash;

    public byte[] keyBytes, hashBytes;

    public CipherMode2 cmode2;

    public int size, blockSize;
    public int keyLen, ivLen;

    public KeyHash keyHashing;

    public CipherParameters cipherParameters;
    public KeyParameter keyParam;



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
        // blockCipher = null;
        // streamCipher = null;
        keyHashing = KeyHash.Hex;
        // blockSize = blockCipher.getBlockSize();
    }


    /**
     * CryptParams(CipherEnum constructor
     *
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey  user key for encryption {@link String}
     * @param keyHashed  hashed user key
     * @param keyHash    {@link KeyHash}
     * @param cMode2     {@link CipherMode2}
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
        keyBytes = key.getBytes(StandardCharsets.UTF_8);
        hashBytes = hash.getBytes(StandardCharsets.UTF_8);
        cmode2 = cMode2;

        // cipherParameters = setCipherEngineWithKeyIvSize(cipher, keyBytes, hashBytes);
        cipherParameters = setCipherParameters(false);
    }
	
	
	/**
     * CryptParams(AeadCipherEnum constructor
     *
     * @param aeadCipherAlgo {@link AeadCipherEnum}
     * @param secretKey  user key for encryption {@link String}
     * @param keyHashed  hashed user key
     * @param keyHash    {@link KeyHash}
     * @param cMode2     {@link CipherMode2}
     */
    public CryptParams(AeadCipherEnum aeadCipherAlgo,
                       String secretKey,
                       String keyHashed,
                       KeyHash keyHash,
                       CipherMode2 cMode2
    ) {
        this();
        aeadCipher = aeadCipherAlgo;
        keyHashing = keyHash;
        key = (secretKey == null || secretKey.isEmpty()) ? Constants.AUTHOR_EMAIL : secretKey;
        hash = (keyHashed == null || keyHashed.isEmpty()) ? keyHashing.hash(secretKey) : keyHashed;
        keyBytes = key.getBytes(StandardCharsets.UTF_8);
        hashBytes = hash.getBytes(StandardCharsets.UTF_8);
        cmode2 = cMode2;
        cipherParameters = setCipherParameters(false);
    }

/**
     * CryptParams(WrapCipherEnum constructor
     *
     * @param wrapCipherAlgo {@link WrapCipherEnum}
     * @param secretKey  user key for encryption {@link String}
     * @param keyHashed  hashed user key
     * @param keyHash    {@link KeyHash}
     * @param cMode2     {@link CipherMode2}
     */
    public CryptParams(WrapCipherEnum wrapCipherAlgo,
                       String secretKey,
                       String keyHashed,
                       KeyHash keyHash,
                       CipherMode2 cMode2
    ) {
        this();
        wrapCipher = wrapCipherAlgo;
        keyHashing = keyHash;
        key = (secretKey == null || secretKey.isEmpty()) ? Constants.AUTHOR_EMAIL : secretKey;
        hash = (keyHashed == null || keyHashed.isEmpty()) ? keyHashing.hash(secretKey) : keyHashed;
        keyBytes = key.getBytes(StandardCharsets.UTF_8);
        hashBytes = hash.getBytes(StandardCharsets.UTF_8);
        cmode2 = cMode2;
        cipherParameters = setCipherParameters(false);
    }



    /**
     * CryptParams(CipherEnum constructor
     *
     * @param cipherAlgo {@link CipherEnum}
     * @param secretKey  user key for encryption {@link String}
     * @param keyHash    {@link KeyHash}
     * @param cMode2     {@link CipherMode2}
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
        this();
		cipher = cryptParams.cipher;
        wrapCipher = cryptParams.wrapCipher;
		aeadCipher = cryptParams.aeadCipher;
        keyHashing = cryptParams.keyHashing;
        key = (cryptParams.key == null || cryptParams.key.isEmpty()) ? 
					Constants.AUTHOR_EMAIL : cryptParams.key;
        hash = (cryptParams.hash == null || cryptParams.hash.isEmpty()) ? 
			keyHashing.hash(key) : cryptParams.hash;
        keyBytes = key.getBytes(StandardCharsets.UTF_8);
        hashBytes = hash.getBytes(StandardCharsets.UTF_8);
        cmode2 = cryptParams.cmode2;
        cipherParameters = setCipherParameters(false);
    }

    //region helper members

    public CipherParameters setCipherParameters(boolean keyOnly) {

        KeyParameter keyParam = new KeyParameter(keyBytes);
        cipherParameters = (keyOnly) ? keyParam : new ParametersWithIV(keyParam, hashBytes);

        return cipherParameters;
    }


    public CipherParameters setMinMaxLen(int blocksize, int keyMinLen, int keyMaxLen,
                                         int ivMinLen, int ivMaxLen) {

        boolean keyOnly = (ivMinLen < 1 && ivMaxLen < 1);
        size = (blocksize < 1) ? 256 : blocksize;

        if (keyBytes.length < keyMinLen)
            keyLen = keyMinLen;
        if (keyBytes.length > keyMaxLen && keyMaxLen > 0 && keyMaxLen > keyMinLen)
            keyLen = keyMaxLen;
        if (keyLen != keyBytes.length)
            keyBytes = CryptHelper.stretchCutToLength(keyBytes, keyLen);

        if (hashBytes.length < ivMinLen)
            ivLen = ivMinLen;
        if (hashBytes.length > ivMaxLen && ivMaxLen > 0 && ivMaxLen > ivMinLen)
            ivLen = ivMaxLen;
        if (ivLen != hashBytes.length)
            hashBytes = CryptHelper.stretchCutToLength(hashBytes, ivLen);

        cipherParameters = setCipherParameters(keyOnly);
        return cipherParameters;
    }



    public CipherParameters setSizeKeyIvLen(int blocksize, int klen, int hlen, boolean keyOnly) {
        size = (blocksize < 1) ? 256 : blocksize;
        keyLen = (klen < 1) ? 32 : klen;
        ivLen = (hlen < 1)  ? 32 : hlen;
        if (keyLen > 0)
            keyBytes = CryptHelper.stretchCutToLength(keyBytes, keyLen);
        if (ivLen > 0)
            hashBytes = CryptHelper.stretchCutToLength(hashBytes, ivLen);

        cipherParameters = setCipherParameters(keyOnly);
        return cipherParameters;
    }


    public CipherParameters setKeyIvLen(int klen, int hlen, boolean keyOnly) {
        return setSizeKeyIvLen(256, klen, hlen, keyOnly);
    }

    //endregion helper members

}
