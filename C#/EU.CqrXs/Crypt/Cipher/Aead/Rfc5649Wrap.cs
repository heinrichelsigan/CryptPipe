using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Generators;
using Org.BouncyCastle.Crypto.Fpe;
using Org.BouncyCastle.Crypto.Engines;
using Org.BouncyCastle.Crypto.Modes;
using Org.BouncyCastle.Crypto.Parameters;

namespace EU.CqrXs.Crypt.Cipher.Aead
{
    
    public class Rfc5649Wrap
    {

        public static byte[] wrapRfc5649(ICipherParameters parameters, byte[] unwrappedData)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);

            int restLen = (8 - (unwrappedData.Length % 8));
            if (restLen > 0)
            {
                byte[] restBytes = new byte[restLen];
                unwrappedData = unwrappedData.TarBytes(restBytes.FillWithZeros(restLen));
            }
            
            IBlockCipher symmetricBlockCipher = new AesEngine();
            Rfc5649WrapEngine wrapEngine = new Rfc5649WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(true, parmS.CipherParameters);
            return wrapEngine.Wrap(unwrappedData, 0, unwrappedData.Length);
        }

        public static byte[] unwrapRfc5649(ICipherParameters parameters,  byte[] wrappedData)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            
            IBlockCipher symmetricBlockCipher = new AesEngine();
            Rfc5649WrapEngine wrapEngine = new Rfc5649WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwraooedBytes = wrapEngine.Unwrap(wrappedData, 0, wrappedData.Length);

            return EnDeCodeHelper.GetBytesTrimNulls(unwraooedBytes);
        }

    }
}
