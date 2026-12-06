package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.modes.*;
import eu.cqrxs.util.Constants;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

import java.nio.charset.StandardCharsets;

/**
 * ChaChaPoly ChaCha20 Poly1305 AEAD
 */
public class ChaChaPoly {

    /**
     * chacha20poly1305AEADEncrypt
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] chacha20poly1305AEADEncrypt(CipherParameters parameters, byte[] plainData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        ChaCha20Poly1305 cipher = new ChaCha20Poly1305();
        int macSize = 128;
        byte[] nonce = new byte[12];
        // byte[] nonceIv = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(nonceIv, 0, nonce, 0,12);
        byte[] associatedText =  Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);

        cipher.init(true, keyParamAead);

        int outputSize = cipher.getOutputSize(plainData.length);
        byte[] cipherTextData = new byte[outputSize];
        int result = cipher.processBytes(plainData, 0, plainData.length, cipherTextData, 0);
        try {
            cipher.doFinal(cipherTextData, result);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return cipherTextData;
    }

    /**
     * chacha20poly1305AEADDecrypt
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] chacha20poly1305AEADDecrypt(CipherParameters parameters, byte[] cipherData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        ChaCha20Poly1305 cipher = new ChaCha20Poly1305();
        int macSize = 128;
        byte[] nonce = new byte[12];
        // byte[] nonceIv =  paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(nonceIv, 0, nonce, 0,12);
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);

        cipher.init(false, keyParamAead);
        int outputSize = cipher.getOutputSize(cipherData.length);
        byte[] plainTextData = new byte[outputSize];
        int result = cipher.processBytes(cipherData, 0, cipherData.length, plainTextData, 0);
        try {
            cipher.doFinal(plainTextData, result);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return plainTextData;
    }

}
