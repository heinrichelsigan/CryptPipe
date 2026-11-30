using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using System.Text;
using Org.BouncyCastle.Crypto.Parameters;
using Org.BouncyCastle.Cms;
using System.Net.Http.Headers;

namespace EU.CqrXs.Crypt.Cipher.Aead
{
    public class AeadCipher
    {
        static char[] alfaBetaGammaDelta = ((string)("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz._@!:#$'´` \\\t\r\n\"")).ToCharArray();

        
        public static byte[] Encrypt(CipherEnum cipher, ICipherParameters parameters, byte[] plainTextData)
        {
            switch (cipher)
            {
                case CipherEnum.AesCcm:
                    return CcmAeadCipher.ccmAEADNoPaddingEncrypt(parameters, plainTextData);
                case CipherEnum.AesGcm:
                    return GcmAeadCipher.gcmAEADEncrypt(parameters, plainTextData);
                case CipherEnum.Ascon:
                    return AsconAeadCipher.asconAEADEncrypt(parameters, plainTextData);
                case CipherEnum.ChachaPoly:
                    return ChaChaPoly.chacha20poly1305AEADEncrypt(parameters, plainTextData);
                case CipherEnum.Ff3_1Fpe:
                    char[] plainTextChars = Encoding.UTF8.GetString(plainTextData).ToCharArray();
                    char[] encryptedChars = FF3_1_FPE.ff3_1FPEEncrypt(parameters, alfaBetaGammaDelta, plainTextChars);
                    return Encoding.UTF8.GetBytes(encryptedChars);
                case CipherEnum.WrapKeyRfc3394:
                    return WrapKeyRFC3394.wrapKeyRFC3394WithIV(parameters,  plainTextData);
                default:
                    throw new System.Exception("Unsupported AEAD cipher");
            }
            
        }

        public static byte[] Decrypt(CipherEnum cipher, ICipherParameters parameters, byte[] cipherTextData)
        {
            switch (cipher)
            {
                case CipherEnum.AesCcm:
                    return CcmAeadCipher.ccmAEADNoPaddingDecrypt(parameters, cipherTextData);
                case CipherEnum.AesGcm:
                    return GcmAeadCipher.gcmAEADDecrypt(parameters, cipherTextData);
                case CipherEnum.Ascon:
                    return AsconAeadCipher.asconAEADDecrypt(parameters, cipherTextData);
                case CipherEnum.ChachaPoly:
                    return ChaChaPoly.chacha20poly1305AEADDecrypt(parameters, cipherTextData);
                case CipherEnum.Ff3_1Fpe:
                    char[] cipherTextChars = Encoding.UTF8.GetString(cipherTextData).ToCharArray();            
                    char[] decryptedChars = FF3_1_FPE.ff3_1FPEDecrypt(parameters, alfaBetaGammaDelta, cipherTextChars);
                    return Encoding.UTF8.GetBytes(decryptedChars);
                case CipherEnum.WrapKeyRfc3394:
                    return WrapKeyRFC3394.unwrapKeyRFC3394WithIV(parameters, cipherTextData);
                default:
                    throw new System.Exception("Unsupported AEAD cipher");
            }
        }

    }
}
