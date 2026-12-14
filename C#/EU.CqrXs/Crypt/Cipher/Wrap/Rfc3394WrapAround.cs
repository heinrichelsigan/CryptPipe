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
        /// <param name="uwrp"><see cref="T:byte[]"/> unwrapped</param>
        /// <returns><see cref="T:byte[]"/> wrapped</returns>
        public static byte[] Wrap(ICipherParameters parameters, byte[] uwrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            
            int restlen = (8 - (uwrp.Length % 8));
            int fullLen = (restlen < 8) ? (uwrp.Length + restlen) : uwrp.Length;
            if (fullLen > uwrp.Length)
            {
                uwrp = uwrp.FillWithZeros(fullLen);
            }

            IBlockCipher symmetricBlockCipher = new TwofishEngine();
            Rfc3394WrapEngine wrapEngine = new Rfc3394WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(true, parmS.CipherParameters);
            byte[] wrapped = wrapEngine.Wrap(uwrp, 0, uwrp.Length);

            return wrapped;
        }

        /// <summary>
        /// unwraps wrapped data to unwrapped
        /// </summary>
        /// <param name="parameters"><see cref="ICipherParameters"/></param>
        /// <param name="wrp"><see cref="T:byte[]"/> wrapped</param>
        /// <returns><see cref="T:byte[]"/> unwrapped</returns>
        public static byte[] UnWrap(ICipherParameters parameters, byte[] wrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            IBlockCipher symmetricBlockCipher = new TwofishEngine();
            Rfc3394WrapEngine wrapEngine = new Rfc3394WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrp, 0, wrp.Length);

            return EU.CqrXs.Crypt.EnDeCoding.EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
        }
    }
}
