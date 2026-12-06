using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    
    /// <summary>
    /// CryptoWrap uses <see cref="Org.BouncyCastle.Crypto.Engines.RC2WrapEngine" />
    /// </summary>
    public class RC2Wrap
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

            // int restLen = (8 - (unwrapped.Length % 8));
            // if (restLen > 0) {
            //     byte[] restBytes = new byte[restLen];
            //     unwrapped = unwrapped.TarBytes(restBytes.FillWithZeros(restLen));
            // }
            
            RC2WrapEngine wrapEngine = new RC2WrapEngine();
            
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
            
            RC2WrapEngine wrapEngine = new RC2WrapEngine();
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            return wrapped;
            // byte[] unwrappedTrimmedNulls = EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
            // return unwrappedTrimmedNulls;
        }

    }
}
