package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CipherEnum;
import org.bouncycastle.crypto.*;

import java.nio.charset.StandardCharsets;

public class AeadCipher {

    static char[] alfaBetaGammaDelta = ((String)("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz._@!:#$'´` \\\t\r\n\"")).toCharArray();

    /**
     * encrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] encrypt(CipherEnum cipher, CipherParameters parameters, byte[] plainData)  {

        if (cipher == CipherEnum.AesCcm)
            return CcmGcmAeadCipher.ccmAEADNoPaddingEncrypt(parameters, plainData);
        if (cipher == CipherEnum.AesGcm)
            return CcmGcmAeadCipher.gcmAEADEncrypt(parameters, plainData);
        else if (cipher == CipherEnum.Ascon)
            return AsconAeadCipher.asconAEADEncrypt(parameters, plainData);
        else if (cipher == CipherEnum.AsconAead128)
            return AsconAeadCipher.asconAEAD128Encrypt(parameters, plainData);
        else if (cipher == CipherEnum.ChachaPoly)
            return ChaChaPoly.chacha20poly1305AEADEncrypt(parameters, plainData);
        // else if (cipher == CipherEnum.Ff3_1Fpe) {
        //     char[] plainTextChars = plainData.toString().toCharArray();
        //     char[] encryptedChars = FF3_1_FPE.ff3_1FPEEncrypt(parameters, alfaBetaGammaDelta, plainTextChars);
        //     return encryptedChars.toString().getBytes(StandardCharsets.UTF_8);
        // }
        throw new RuntimeException("Unsupported AEAD cipher for encrypt");

    }

    /**
     * decrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] decrypt(CipherEnum cipher, CipherParameters parameters, byte[] cipherData) {

        if (cipher == CipherEnum.AesCcm)
            return CcmGcmAeadCipher.ccmAEADNoPaddingDecrypt(parameters, cipherData);
        if (cipher == CipherEnum.AesGcm)
            return CcmGcmAeadCipher.gcmAEADDecrypt(parameters, cipherData);
        else if (cipher == CipherEnum.Ascon)
            return AsconAeadCipher.asconAEADDecrypt(parameters, cipherData);
        else if (cipher == CipherEnum.AsconAead128)
            return AsconAeadCipher.asconAEAD128Decrypt(parameters, cipherData);
        else if (cipher == CipherEnum.ChachaPoly)
            return ChaChaPoly.chacha20poly1305AEADDecrypt(parameters, cipherData);
        // else if (cipher == CipherEnum.Ff3_1Fpe) {
        //     char[] cipherTextChars = cipherData.toString().toCharArray();
        //     char[] decryptedChars = FF3_1_FPE.ff3_1FPEDecrypt(parameters, alfaBetaGammaDelta, cipherTextChars);
        //     return decryptedChars.toString().getBytes(StandardCharsets.UTF_8);
        // }
        throw new RuntimeException("Unsupported AEAD cipher for decrypt");

    }

}
