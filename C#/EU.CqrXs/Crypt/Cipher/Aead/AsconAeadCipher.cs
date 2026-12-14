using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;
using Org.BouncyCastle.Crypto.Modes;
using Org.BouncyCastle.Crypto.Parameters;
using System.Text;

namespace EU.CqrXs.Crypt.Cipher.Aead
{

    /// <summary>
    /// Ascon Aead Cipher
    /// </summary>
    public class AsconAeadCipher
    {

        /// <summary>
        /// asconAEADEncrypt encrypts using obsolete <see cref="AsconEngine"/> 
        /// use <see cref="AsconAeadCipher.asconAEAD128Encrypt(ICipherParameters, byte[])"/> instead
        /// </summary>
        /// <param name="parameters"></param>
        /// <param name="plainData">data to encrypt</param>
        /// <returns><see cref="T:byte[]"/> encrypted data</returns>
        [Obsolete("use AsconAeadCipher.asconAEAD128Encrypt(ICipherParameters, byte[]) instead", false)]
        public static byte[] asconAEADEncrypt(ICipherParameters parameters, byte[] plainData)
        {
            ParamStruct paramS = CryptHelper.GetKeyIvParams(parameters);
           
            AsconEngine cipher = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
            int macSize = 8 * cipher.GetKeyBytesSize();
            byte[] nonce = new byte[cipher.GetIVBytesSize()];
            // byte[] nonceIv = paramS.ivBytes.Length == 0 ? Encoding.UTF8.GetBytes(Constants.AUTHOR_IV) : paramS.ivBytes;
            byte[] nonceIv = Encoding.UTF8.GetBytes(Constants.AUTHOR_IV);
            
            Array.Copy(nonceIv, nonce, cipher.GetIVBytesSize());
            byte[] associatedText = Encoding.UTF8.GetBytes(Constants.AUTHOR_EMAIL);
            AeadParameters keyParamAead = new AeadParameters(paramS.keyParameter, macSize, nonce, associatedText);
            cipher.Init(true, keyParamAead);

            int outputSize = cipher.GetOutputSize(plainData.Length);
            byte[] cipherTextData = new byte[outputSize];
            int result = cipher.ProcessBytes(plainData, 0, plainData.Length, cipherTextData, 0);
            cipher.DoFinal(cipherTextData, result);

            return cipherTextData;
        }


        /// <summary>
        /// asconAEAD128Encrypt encrypt using <see cref="AsconAead128"/>
        /// </summary>
        /// <param name="parameters"></param>
        /// <param name="plainData"></param>
        /// <returns><see cref="T:byte[]"/> encrypted data</returns>
        public static byte[] asconAEAD128Encrypt(ICipherParameters parameters, byte[] plainData)
        {
            ParamStruct paramS = CryptHelper.GetKeyIvParams(parameters);

            AsconAead128 cipherAead = new AsconAead128();
            int macSize = 8 * cipherAead.GetKeyBytesSize();
            byte[] nonce = new byte[cipherAead.GetIVBytesSize()];
            // byte[] nonceIv = paramS.ivBytes.Length == 0 ? Encoding.UTF8.GetBytes(Constants.AUTHOR_IV) : paramS.ivBytes;
            byte[] nonceIv = Encoding.UTF8.GetBytes(Constants.AUTHOR_IV);

            Array.Copy(nonceIv, nonce, cipherAead.GetIVBytesSize());
            byte[] associatedText = Encoding.UTF8.GetBytes(Constants.AUTHOR_EMAIL);
            AeadParameters keyParamAead = new AeadParameters(paramS.keyParameter, macSize, nonce, associatedText);
            cipherAead.Init(true, keyParamAead);

            int outputSize = cipherAead.GetOutputSize(plainData.Length);
            byte[] cipherTextData = new byte[outputSize];
            int result = cipherAead.ProcessBytes(plainData, 0, plainData.Length, cipherTextData, 0);
            cipherAead.DoFinal(cipherTextData, result);

            return cipherTextData;
        }



        /// <summary>
        /// asconAEADDecrypt decrypts using obsolete <see cref="AsconEngine"/> 
        /// use <see cref="AsconAeadCipher.asconAEAD128Decrypt(ICipherParameters, byte[])"/> instead
        /// </summary>
        /// <param name="parameters"></param>
        /// <param name="cipherData">encrypted cipher data</param>
        /// <returns>decrypted data <see cref="T:byte[]"/> </returns>
        [Obsolete("use AsconAeadCipher.asconAEAD128Decrypt(ICipherParameters, byte[]) instead", false)]
        public static byte[] asconAEADDecrypt(ICipherParameters parameters, byte[] cipherData)
        {            
            ParamStruct paramS = CryptHelper.GetKeyIvParams(parameters);

            AsconEngine cipher = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
            int macSize = 8 * cipher.GetKeyBytesSize();
            byte[] nonce = new byte[cipher.GetIVBytesSize()];
            // byte[] nonceIv = paramS.ivBytes.Length == 0 ? Encoding.UTF8.GetBytes(Constants.AUTHOR_IV) : paramS.ivBytes;
            byte[] nonceIv = Encoding.UTF8.GetBytes(Constants.AUTHOR_IV);

            Array.Copy(nonceIv, nonce, cipher.GetIVBytesSize());
            byte[] associatedText = Encoding.UTF8.GetBytes(Constants.AUTHOR_EMAIL);
            AeadParameters keyParamAead = new AeadParameters(paramS.keyParameter, macSize, nonce, associatedText);
            cipher.Init(false, keyParamAead);

            int outputSize = cipher.GetOutputSize(cipherData.Length);
            byte[] plainTextData = new byte[outputSize];
            int result = cipher.ProcessBytes(cipherData, 0, cipherData.Length, plainTextData, 0);
            cipher.DoFinal(plainTextData, result);

            return plainTextData;
        }


        /// <summary>
        /// asconAEAD128Decrypt decrypt using <see cref="AsconAead128"/>
        /// </summary>
        /// <param name="parameters"></param>
        /// <param name="cipherData">encrypted cipher data</param>
        /// <returns>decrypted data <see cref="T:byte[]"/> </returns>
        public static byte[] asconAEAD128Decrypt(ICipherParameters parameters, byte[] cipherData)
        {
            ParamStruct paramS = CryptHelper.GetKeyIvParams(parameters);

            AsconAead128 cipherAead = new AsconAead128();
            int macSize = 8 * cipherAead.GetKeyBytesSize();
            byte[] nonce = new byte[cipherAead.GetIVBytesSize()];
            // byte[] nonceIv = paramS.ivBytes.Length == 0 ? Encoding.UTF8.GetBytes(Constants.AUTHOR_IV) : paramS.ivBytes;
            byte[] nonceIv = Encoding.UTF8.GetBytes(Constants.AUTHOR_IV);

            Array.Copy(nonceIv, nonce, cipherAead.GetIVBytesSize());
            byte[] associatedText = Encoding.UTF8.GetBytes(Constants.AUTHOR_EMAIL);
            AeadParameters keyParamAead = new AeadParameters(paramS.keyParameter, macSize, nonce, associatedText);
            cipherAead.Init(false, keyParamAead);

            int outputSize = cipherAead.GetOutputSize(cipherData.Length);
            byte[] plainTextData = new byte[outputSize];
            int result = cipherAead.ProcessBytes(cipherData, 0, cipherData.Length, plainTextData, 0);
            cipherAead.DoFinal(plainTextData, result);

            return plainTextData;
        }

    }

}
