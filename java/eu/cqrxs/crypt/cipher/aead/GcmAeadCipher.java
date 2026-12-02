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
 *  GcmAeadCipher
 */
public class GcmAeadCipher {


    /**
     * gcmAEADEncrypt
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] gcmAEADEncrypt(CipherParameters parameters, byte[] plainData)  {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher cipher = new AESEngine();
        int macSize = 8 * cipher.getBlockSize();
        // byte[] nonce = (paramS.ivBytes.length == 0) ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] nonce = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes(StandardCharsets.UTF_8);

        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        GCMBlockCipher cipherMode = new GCMBlockCipher(cipher);
        cipherMode.init(true, keyParamAead);

        int outputSize = cipherMode.getOutputSize(plainData.length);
        byte[] cipherData = new byte[outputSize];
        int result = cipherMode.processBytes(plainData, 0, plainData.length, cipherData, 0);
        try {
            cipherMode.doFinal(cipherData, result);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return cipherData;
    }

    /**
     * gcmAEADDecrypt
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] gcmAEADDecrypt(CipherParameters parameters, byte[] cipherData)  {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher cipher = new AESEngine();
        int macSize = 8 * cipher.getBlockSize();
        // byte[] nonce = (paramS.ivBytes.length == 0) ? Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8) : paramS.ivBytes;
        byte[] nonce = Constants.AUTHOR_IV.getBytes(StandardCharsets.UTF_8);
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes(StandardCharsets.UTF_8);

        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        GCMBlockCipher cipherMode = new GCMBlockCipher(cipher);
        cipherMode.init(false, keyParamAead);

        int outputSize = cipherMode.getOutputSize(cipherData.length);
        byte[] plainData = new byte[outputSize];
        int result = cipherMode.processBytes(cipherData, 0, cipherData.length, plainData, 0);
        try {
            cipherMode.doFinal(plainData, result);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        return plainData;
    }

}
