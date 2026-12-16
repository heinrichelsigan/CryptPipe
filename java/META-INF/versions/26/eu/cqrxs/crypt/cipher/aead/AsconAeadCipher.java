/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 1.0.1
 * @since            API 27 Oreo 8.1
 *
 *
 * Coded 2021-2026 by
 * <a href="mailto:he@area23.at">Heinrich.Elsigan</a><a href="https://area23.at">area23.at</a>
 */

package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AsconAEAD128;
import org.bouncycastle.crypto.engines.AsconEngine;
import org.bouncycastle.crypto.params.AEADParameters;

/**
 * 	AsconAeadCipher
 */
public class AsconAeadCipher {


    /**
     * asconAEADEncrypt uses {@link AsconCipher}
     *
     * @param parameters {@link CipherParameters}
     * @param plainData  {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] asconAEADEncrypt(CipherParameters parameters, byte[] plainData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        AsconEngine cipher = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
        int macSize = 8 * cipher.getKeyBytesSize();
        byte[] nonce = new byte[cipher.getIVBytesSize()];
        // byte[] nonceIv = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes() : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes();

        System.arraycopy(nonceIv, 0, nonce, 0, cipher.getIVBytesSize());
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        cipher.init(true, keyParamAead);

        int outputSize = cipher.getOutputSize(plainData.length);
        byte[] cipherTextData = new byte[outputSize];
        int result = cipher.processBytes(plainData, 0, plainData.length, cipherTextData, 0);
        try {
            cipher.doFinal(cipherTextData, result);
        } catch (InvalidCipherTextException e) {
            DbgWriter.msgInfoEx("Exception on ascon encrypt", e, false);
        }

        return cipherTextData;
    }

    /**
     * asconAEAD128Encrypt uses {@link AsconAEAD128} instead of {@link AsconCipher}
     *
     * @param parameters {@link CipherParameters}
     * @param plainData  {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] asconAEAD128Encrypt(CipherParameters parameters, byte[] plainData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        AsconAEAD128 cipherAEAD = new AsconAEAD128();
        int macSize = 8 * cipherAEAD.getKeyBytesSize();
        byte[] nonce = new byte[cipherAEAD.getIVBytesSize()];
        // byte[] nonceIv = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes() : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes();

        System.arraycopy(nonceIv, 0, nonce, 0, cipherAEAD.getIVBytesSize());
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        cipherAEAD.init(true, keyParamAead);

        int outputSize = cipherAEAD.getOutputSize(plainData.length);
        byte[] cipherTextData = new byte[outputSize];
        int result = cipherAEAD.processBytes(plainData, 0, plainData.length, cipherTextData, 0);
        try {
            cipherAEAD.doFinal(cipherTextData, result);
        } catch (InvalidCipherTextException e) {
            DbgWriter.msgInfoEx("Exception on ascon encrypt", e, false);
        }

        return cipherTextData;
    }


    /**
     * asconAEADDecrypt uses {@link AsconCipher} to decrypt
     *
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] asconAEADDecrypt(CipherParameters parameters, byte[] cipherData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        AsconEngine cipher = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
        int macSize = 8 * cipher.getKeyBytesSize();
        byte[] nonce = new byte[cipher.getIVBytesSize()];
        // byte[] nonceIv = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes() : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes();

        System.arraycopy(nonceIv, 0, nonce, 0, cipher.getIVBytesSize());
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        cipher.init(false, keyParamAead);

        int outputSize = cipher.getOutputSize(cipherData.length);
        byte[] plainTextData = new byte[outputSize];
        int result = cipher.processBytes(cipherData, 0, cipherData.length, plainTextData, 0);
        try {
            cipher.doFinal(plainTextData, result);
        } catch (InvalidCipherTextException e) {
            DbgWriter.msgInfoEx("Exception on ascon decrypt", e, false);
        }

        return plainTextData;
    }


    /**
     * asconAEAD128Decrypt uses {@link AsconAEAD128}  instead of {@link AsconCipher} to decrypt
     *
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] asconAEAD128Decrypt(CipherParameters parameters, byte[] cipherData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        AsconAEAD128 cipherAEAD = new AsconAEAD128();
        int macSize = 8 * cipherAEAD.getKeyBytesSize();
        byte[] nonce = new byte[cipherAEAD.getIVBytesSize()];
        // byte[] nonceIv = paramS.ivBytes.length == 0 ? Constants.AUTHOR_IV.getBytes() : paramS.ivBytes;
        byte[] nonceIv = Constants.AUTHOR_IV.getBytes();

        System.arraycopy(nonceIv, 0, nonce, 0, cipherAEAD.getIVBytesSize());
        byte[] associatedText = Constants.AUTHOR_EMAIL.getBytes();
        AEADParameters keyParamAead = new AEADParameters(paramS.keyParameter, macSize, nonce, associatedText);
        cipherAEAD.init(false, keyParamAead);

        int outputSize = cipherAEAD.getOutputSize(cipherData.length);
        byte[] plainTextData = new byte[outputSize];
        int result = cipherAEAD.processBytes(cipherData, 0, cipherData.length, plainTextData, 0);
        try {
            cipherAEAD.doFinal(plainTextData, result);
        } catch (InvalidCipherTextException e) {
            DbgWriter.msgInfoEx("Exception on ascon decrypt", e, false);
        }

        return plainTextData;
    }

}

