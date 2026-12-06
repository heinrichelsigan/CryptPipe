using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    
    /// <summary>
    /// AesWrapPad using <see cref="AesWrapPadEngine" />
    /// </summary>
    public class AesWrapPad
    {

        /// <summary>
        /// wrapS unwrapped data to wrapped 
        /// </summary>
        /// <param name="parameters"><see cref="ICipherParameters"/></param>
        /// <param name="unwrapped"><see cref="T:byte[]" /> unwrapped</param>
        /// <returns>wrapped <see cref="T:byte[]" /></returns>
        public static byte[] Wrap(ICipherParameters parameters, byte[] unwrapped)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            
            AesWrapPadEngine wrapEngine = new AesWrapPadEngine();
            wrapEngine.Init(true, parmS.CipherParameters);
            byte[] wrapped =  wrapEngine.Wrap(unwrapped, 0, unwrapped.Length);

            return wrapped;
        }

        /// <summary>
        /// unwraps wrapped data to unwrapped
        /// </summary>
        /// <param name="parameters"><see cref="ICipherParameters"/></param>
        /// <param name="wrapped"><see cref="T:byte[]"/> wrapped data</param>
        /// <returns><see cref="T:byte[]"/> unwrapped data</returns>
        public static byte[] UnWrap(ICipherParameters parameters,  byte[] wrapped)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(parameters);
            
            AesWrapPadEngine wrapEngine = new AesWrapPadEngine();
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            return unwrapped;
        }

    }
}
