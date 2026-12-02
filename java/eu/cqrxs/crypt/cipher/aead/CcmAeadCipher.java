package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.util.Constants;
import org.bouncycastle.crypto.*;
import org.bouncycastle.cms.*;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.ChaChaEngine;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

import java.nio.charset.StandardCharsets;

/**
 * CcmAeadCipher
 */
public class CcmAeadCipher {


    /**
     * ccmAEADNoPaddingEncrypt
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] ccmAEADNoPaddingEncrypt(CipherParameters parameters, byte[] plainData)  {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher symmetricBlockCipher = new AESEngine();
        int macSize = 8 * symmetricBlockCipher.getBlockSize();
        byte[] nonce = new byte[12];
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes(StandardCharsets.UTF_8);
        // byte[] ivNonce = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] ivNonce = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(ivNonce, 0, nonce, 0, nonce.length);

        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        CCMBlockCipher cipherMode = new CCMBlockCipher(symmetricBlockCipher);
        cipherMode.init(true, keyParamAead);
        cipherMode.processBytes(plainData, 0, plainData.length, null, 0);

        int outputSize = cipherMode.getOutputSize(0);
        byte[] cipherData = new byte[outputSize];
        try {
            cipherMode.doFinal(cipherData, 0);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return cipherData;
    }

    /**
     * ccmAEADNoPaddingDecrypt
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] ccmAEADNoPaddingDecrypt(CipherParameters parameters, byte[] cipherData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher symmetricBlockCipher = new AESEngine();
        int macSize = 8 * symmetricBlockCipher.getBlockSize();
        byte[] nonce = new byte[12];
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes(StandardCharsets.UTF_8);
        // byte[] ivNonce =  paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] ivNonce = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(ivNonce, 0, nonce, 0, nonce.length);

        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        CCMBlockCipher cipherMode = new CCMBlockCipher(symmetricBlockCipher);
        cipherMode.init(false, keyParamAead);
        cipherMode.processBytes(cipherData, 0, cipherData.length, null, 0);

        int outputSize = cipherMode.getOutputSize(0);
        byte[] plainData = new byte[outputSize];

        try {
            cipherMode.doFinal(plainData, 0);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return plainData;

    }


}
