using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    
    /// <summary>
    /// DstuWrap uses <see cref="Dstu7624WrapEngine" />
    /// </summary>
    public class DstuWrap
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

            // int restlen = (8 - (unwrapped.Length % 8));
            // int fullLen = unwrapped.Length + restlen;
            // byte[] fullBytes = new byte[fullLen];
            // fullBytes = (restlen > 0) ? unwrapped.FillWithZeros(fullLen) : unwrapped;

            Dstu7624WrapEngine wrapEngine = new Dstu7624WrapEngine(16);            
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
            
            Dstu7624WrapEngine wrapEngine = new Dstu7624WrapEngine(16);
            wrapEngine.Init(false, parmS.keyParameter);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);
            
            return unwrapped; // EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
        } 

    }
}
