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
                case CipherEnum.Rfc3211Wrap:
                    return Rfc3211Wrap.wrapRfc3211(parameters,  plainTextData);
                case CipherEnum.Rfc3394Wrap:
                    return Rfc3394Wrap.wrapRfc3394(parameters,  plainTextData);
                case CipherEnum.Rfc5649Wrap:
                    return Rfc5649Wrap.wrapRfc5649(parameters,  plainTextData);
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
                case CipherEnum.Rfc3211Wrap:
                    return Rfc3211Wrap.unwrapRfc3211(parameters,  cipherTextData);
                case CipherEnum.Rfc3394Wrap:
                    return Rfc3394Wrap.unwrapRfc3394(parameters, cipherTextData);
                case CipherEnum.Rfc5649Wrap:
                    return Rfc5649Wrap.unwrapRfc5649(parameters,  cipherTextData);
                default:
                    throw new System.Exception("Unsupported AEAD cipher");
            }
        }

    }
}
