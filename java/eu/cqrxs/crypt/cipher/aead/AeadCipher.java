package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CryptParams;
import org.bouncycastle.crypto.*;
import org.bouncycastle.cms.*;
import org.bouncycastle.crypto.engines.ChaChaEngine;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.params.KeyParameter;

import java.nio.charset.Charset;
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

        switch (cipher) {
            case CipherEnum.AesCcm:
                return CcmAeadCipher.ccmAEADNoPaddingEncrypt(parameters, plainData);
            case CipherEnum.AesGcm:
                return GcmAeadCipher.gcmAEADEncrypt(parameters, plainData);
            case CipherEnum.Ascon:
                return AsconCipher.asconAEADEncrypt(parameters, plainData);
            case CipherEnum.ChachaPoly:
                return ChaChaPoly.chacha20poly1305AEADEncrypt(parameters, plainData);
            case CipherEnum.Ff3_1Fpe:
                char[] plainTextChars = plainData.toString().toCharArray();
                char[] encryptedChars = FF3_1_FPE.ff3_1FPEEncrypt(parameters, alfaBetaGammaDelta, plainTextChars);
                return encryptedChars.toString().getBytes(StandardCharsets.UTF_8);
            case CipherEnum.Rfc3211Wrap:
                return Rfc3211Wrap.wrapRfc3211(parameters, plainData);
            case CipherEnum.Rfc3394Wrap:
                    return Rfc3394Wrap.wrapRfc3394(parameters, plainData);
            case CipherEnum.Rfc5649Wrap:
                    return Rfc5649Wrap.wrapRfc5649(parameters, plainData);
            default:
                throw new RuntimeException("Unsupported AEAD cipher");
        }

    }

    /**
     * decrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] decrypt(CipherEnum cipher, CipherParameters parameters, byte[] cipherData) {

        switch (cipher) {
            case CipherEnum.AesCcm:
                return CcmAeadCipher.ccmAEADNoPaddingDecrypt(parameters, cipherData);
            case CipherEnum.AesGcm:
                return GcmAeadCipher.gcmAEADDecrypt(parameters, cipherData);
            case CipherEnum.Ascon:
                return AsconCipher.asconAEADDecrypt(parameters, cipherData);
            case CipherEnum.ChachaPoly:
                return ChaChaPoly.chacha20poly1305AEADDecrypt(parameters, cipherData);
            case CipherEnum.Ff3_1Fpe:
                char[] cipherTextChars = cipherData.toString().toCharArray();
                char[] decryptedChars = FF3_1_FPE.ff3_1FPEDecrypt(parameters, alfaBetaGammaDelta, cipherTextChars);
                return decryptedChars.toString().getBytes(StandardCharsets.UTF_8);
            case CipherEnum.Rfc3211Wrap:
                return Rfc3211Wrap.unwrapRfc3211(parameters, cipherData);
            case CipherEnum.Rfc3394Wrap:
                return Rfc3394Wrap.unwrapRfc3394(parameters, cipherData);
            case CipherEnum.Rfc5649Wrap:
                return Rfc5649Wrap.unwrapRfc5649(parameters, cipherData);
            default:
                throw new RuntimeException("Unsupported AEAD cipher");
        }
    }

}
