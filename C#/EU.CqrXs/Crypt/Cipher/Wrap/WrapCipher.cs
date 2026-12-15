using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    /// <summary>
    /// Wrap Cipher reroutes static en- / decrypt
    /// </summary>
    public class WrapCipher
    {
       
        internal static int RestLen { get; set; }
        
        /// <summary>
        /// Wraps plainData to wrapped data
        /// </summary>
        /// <param name="cipher"><see cref="CipherEnum" /></param>
        /// <param name="parameters"><see cref="ICipherParameters" /></param>
        /// <param name="plainData">plain bytes data</param>
        /// <returns>wrapped data</returns>
        /// <exception cref="Exception"></exception>
        public static byte[] Encrypt(CipherEnum cipher, ICipherParameters parameters, byte[] plainData)
        {
            switch (cipher)
            {
                case CipherEnum.AesWrapPad:
                    return AesWrapPad.Wrap(parameters,  plainData);
                case CipherEnum.AriaWrapPad:
                    return AriaWrapPad.Wrap(parameters,  plainData);
                case CipherEnum.CamelliaWrap:
                    return CamelliaWrap.Wrap(parameters,  plainData);
                case CipherEnum.Des3Wrap:
                    return Des3Wrap.Wrap(parameters,  plainData);
                case CipherEnum.DstuWrap:
                    return DstuWrap.Wrap(parameters,  plainData);
                case CipherEnum.RC2Wrap:
                    return RC2Wrap.Wrap(parameters,  plainData);
                case CipherEnum.Rfc3394Wrap:
                    return Rfc3394Wrap.Wrap(parameters, plainData);
                case CipherEnum.SeedWrap:
                    return SeedWrap.Wrap(parameters,  plainData);
                default:
                    throw new System.Exception("Unsupported wrap cipher");
            }
            
        }

        /// <summary>
        /// Unwraps wrapped data to plain data
        /// </summary>
        /// <param name="cipher"></param>
        /// <param name="parameters"></param>
        /// <param name="wrappedData"></param>
        /// <returns></returns>
        /// <exception cref="Exception"></exception>
        public static byte[] Decrypt(CipherEnum cipher, ICipherParameters parameters, byte[] wrappedData)
        {
            switch (cipher)
            {
                case CipherEnum.AesWrapPad:
                    return AesWrapPad.UnWrap(parameters,  wrappedData);
                case CipherEnum.AriaWrapPad:
                    return AriaWrapPad.UnWrap(parameters,  wrappedData);
                case CipherEnum.CamelliaWrap:
                    return CamelliaWrap.UnWrap(parameters,  wrappedData);
                case CipherEnum.Des3Wrap:
                    return Des3Wrap.UnWrap(parameters,  wrappedData);
                case CipherEnum.DstuWrap:
                    return DstuWrap.UnWrap(parameters,  wrappedData);
                case CipherEnum.RC2Wrap:
                    return RC2Wrap.UnWrap(parameters,  wrappedData);
                case CipherEnum.Rfc3394Wrap:
                    return Rfc3394Wrap.UnWrap(parameters,  wrappedData);
                case CipherEnum.SeedWrap:
                    return SeedWrap.UnWrap(parameters,  wrappedData);
                default:
                    throw new System.Exception("Unsupported wrap cipher");
            }
        }

    }
}
