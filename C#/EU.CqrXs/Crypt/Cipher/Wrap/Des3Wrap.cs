using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    
    /// <summary>
    /// Des3Wrap uses <see cref="DesEdeWrapEngine" />
    /// </summary>
    public class Des3Wrap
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

            int restlen = (8 - (unwrapped.Length % 8));
            int fullLen = (restlen < 8) ? (unwrapped.Length + restlen) : unwrapped.Length;
            if (fullLen > unwrapped.Length)
            {
                unwrapped = unwrapped.FillWithZeros(fullLen);
            }

            DesEdeWrapEngine wrapEngine = new DesEdeWrapEngine();            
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
            
            DesEdeWrapEngine wrapEngine = new DesEdeWrapEngine();
            wrapEngine.Init(false, parmS.keyParameter);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            byte[] unwrappedTrimmedNulls = EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
            return unwrappedTrimmedNulls;
        }

    }
}
