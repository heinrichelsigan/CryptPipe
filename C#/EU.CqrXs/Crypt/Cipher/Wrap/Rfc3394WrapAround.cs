using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    /// <summary>
    /// Rfc3394WrapAround uses <see cref="SkipjackEngine" /> inside <see cref="Rfc3394WrapEngine"/>
    /// </summary>
    public class Rfc3394WrapAround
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
            if ((WrapCipher.RestLen = (8 - (unwrapped.Length % 8))) > 0)
            {
                byte[] restBytes = new byte[WrapCipher.RestLen];
                unwrapped = unwrapped.TarBytes(restBytes.FillWithZeros(WrapCipher.RestLen));
            }

            IBlockCipher symmetricBlockCipher = new SkipjackEngine();
            Rfc3394WrapEngine wrapEngine = new Rfc3394WrapEngine(symmetricBlockCipher);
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
        public static byte[] UnWrap(ICipherParameters parameters, byte[] wrapped)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            IBlockCipher symmetricBlockCipher = new SkipjackEngine();
            Rfc3394WrapEngine wrapEngine = new Rfc3394WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            return EU.CqrXs.Crypt.EnDeCoding.EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
        }
    }
}
