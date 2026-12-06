using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Generators;
using Org.BouncyCastle.Crypto.Fpe;
using Org.BouncyCastle.Crypto.Engines;
using Org.BouncyCastle.Crypto.Modes;
using Org.BouncyCastle.Crypto.Parameters;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    
    /// <summary>
    /// SeedWrap uses <see cref="Org.BouncyCastle.Crypto.Engines.SeedWrapEngine" />
    /// </summary>
    public class SeedWrap
    {

        /// <summary>
        /// wraps unwrapped data to wrapped
        /// </summary>
        /// <param name="parameters"><see cref="ICipherParameters"/></param>
        /// <param name="unwrapped"><see cref="T:byte[]"/> unwrapped</param>
        /// <returns><see cref="T:byte[]"/> wrapped</returns>
        public static byte[] Wrap(ICipherParameters parameters, byte[] unwrapped)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);

            int restLen = (8 - (unwrapped.Length % 8));
            if (restLen > 0) {
                byte[] restBytes = new byte[restLen];
                unwrapped = unwrapped.TarBytes(restBytes.FillWithZeros(restLen));
            }
            
            IBlockCipher symmetricBlockCipher = new SeedEngine();
            SeedWrapEngine wrapEngine = new SeedWrapEngine();
            
            wrapEngine.Init(true, parmS.CipherParameters);
            byte[] wrapped = wrapEngine.Wrap(unwrapped, 0, unwrapped.Length);

            return wrapped;
        }

        /// <summary>
        /// unwraps wrapped data to unwrapped
        /// </summary>
        /// <param name="parameters"><see cref="ICipherParameters"/></param>
        /// <param name="wrapped"><see cref="T:byte[]"/> wrapped</param>
        /// <returns><see cref="T:byte[]"/> unwrapped</returns>
        public static byte[] UnWrap(ICipherParameters parameters,  byte[] wrapped)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            
            IBlockCipher symmetricBlockCipher = new DesEdeEngine();
            SeedWrapEngine wrapEngine = new SeedWrapEngine();
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            byte[] unwrappedTrimmedNulls = EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
            return unwrappedTrimmedNulls;
        }

    }
}
