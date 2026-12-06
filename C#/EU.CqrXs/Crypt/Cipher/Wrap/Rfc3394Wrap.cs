using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
  
    /// <summary>
    /// Rfc3394Wrap uses <see cref="SkipjackEngine" /> inside <see cref="Rfc3394WrapEngine"/>
    /// <see href="https://www.hjp.at/doc/rfc/rfc3394.html"/>
    /// <see href="https://nvlpubs.nist.gov/nistpubs/SpecialPublications/NIST.SP.800-38F.pdf" />
    /// </summary>
    public class Rfc3394Wrap
    {

        /// <summary>
        /// wraps unwrapped data to wrapped
        /// </summary>
        /// <param name="cparams"><see cref="ICipherParameters"/></param>
        /// <param name="unwrp"><see cref="T:byte[]"/> unwrapped</param>
        /// <returns><see cref="T:byte[]"/> wrapped</returns>
        public static byte[] Wrap(ICipherParameters cparams, byte[] unwrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(cparams);
            if ((WrapCipher.RestLen = (8 - (unwrp.Length % 8))) > 0)
            {
                byte[] restBytes = new byte[WrapCipher.RestLen];
                unwrp = unwrp.TarBytes(
                    restBytes.FillWithZeros(WrapCipher.RestLen));
            }
        
            IBlockCipher symmBlckC = new SkipjackEngine();
            Rfc3394WrapEngine wrpEng = new Rfc3394WrapEngine(symmBlckC);
            wrpEng.Init(true, parmS.CipherParameters);
            byte[] wrapped = wrpEng.Wrap(unwrp, 0, unwrp.Length);

            return wrapped;
        }

        /// <summary>
        /// unwraps wrapped data to unwrapped
        /// </summary>
        /// <param name="cparams"><see cref="ICipherParameters"/></param>
        /// <param name="wrp"><see cref="T:byte[]"/> wrapped</param>
        /// <returns><see cref="T:byte[]"/> unwrapped</returns>
        public static byte[] UnWrap(ICipherParameters cparams, byte[] wrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(cparams);
            IBlockCipher symmBlckC = new SkipjackEngine();
            Rfc3394WrapEngine wrpEng = new Rfc3394WrapEngine(symmBlckC);
            wrpEng.Init(false, parmS.CipherParameters);
            byte[] unwrp = wrpEng.Unwrap(wrp, 0, wrp.Length);

            IBlockCipher symmetricBlockCipher = new SkipjackEngine();
            Rfc3394WrapEngine wrapEngine = new Rfc3394WrapEngine(symmetricBlockCipher);
            wrapEngine.Init(false, parmS.CipherParameters);
            byte[] unwrapped = wrapEngine.Unwrap(wrapped, 0, wrapped.Length);

            return EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
        }
    }
}
