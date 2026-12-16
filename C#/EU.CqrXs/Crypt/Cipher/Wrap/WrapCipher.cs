using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Util;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Engines;

namespace EU.CqrXs.Crypt.Cipher.Wrap
{
    /// <summary>
    /// Wrap Cipher reroutes static en- / decrypt
    /// </summary>
    public class WrapCipher : IWrapper
    {

        internal ParamStruct paramS;

        protected bool forWrap = true;

        internal IWrapper wrapEngine;

        internal CipherEnum wrapCipherEnum;


        public string AlgorithmName => wrapEngine.AlgorithmName;

        public void Init(bool forWrapping, ICipherParameters parameters)
        {
            forWrap = forWrapping;
            ParamStruct paramSt = CryptHelper.GetKeyIvParams(parameters);
            paramS = paramSt;
        }

        /// <summary>
        /// Wraps plainData to wrapped data
        /// </summary>
        /// <param name="cipher"><see cref="CipherEnum" /></param>
        /// <param name="parameters"><see cref="ICipherParameters" /></param>
        /// <param name="plainData">plain bytes data</param>
        /// <returns>wrapped data</returns>
        /// <exception cref="Exception"></exception>
        public byte[] Encrypt(CipherEnum cipher, ICipherParameters parameters, byte[] plainData)
        {
            wrapCipherEnum = cipher;            
            ParamStruct paramSt = CryptHelper.GetKeyIvParams(parameters);
            paramS = paramSt;
            int restlen = (8 - (plainData.Length % 8));
            int fullLen = (restlen < 8) ? (plainData.Length + restlen) : plainData.Length;
            if (fullLen > plainData.Length)
            {
                plainData = plainData.FillWithZeros(fullLen);
            }

            switch (cipher)
            {
                case CipherEnum.AesWrapPad:
                    wrapEngine = new AesWrapPadEngine(); break;
                case CipherEnum.AriaWrapPad:
                    wrapEngine = new AriaWrapPadEngine(); break;
                case CipherEnum.CamelliaWrap:
                    wrapEngine = new CamelliaWrapEngine(); break;
                case CipherEnum.Des3Wrap:
                    wrapEngine = new DesEdeWrapEngine(); break;
                case CipherEnum.DstuWrap:
                    wrapEngine = new Dstu7624WrapEngine(256); break;
                case CipherEnum.RC2Wrap:
                    wrapEngine = new RC2WrapEngine(); break;
                case CipherEnum.Rfc3394Wrap:
                    IBlockCipher skipJackCipher = new SkipjackEngine();
                    wrapEngine = new Rfc3394WrapEngine(skipJackCipher);
                    break;
                case CipherEnum.Rfc3211Wrap:
                    IBlockCipher twoFishCipher = new TwofishEngine();
                    wrapEngine = new Rfc3211WrapEngine(twoFishCipher);
                    break;
                case CipherEnum.Rfc5649Wrap:
                    IBlockCipher aesBlockCipher = new AesEngine();
                    wrapEngine = new Rfc5649WrapEngine(aesBlockCipher);
                    break;
                case CipherEnum.SeedWrap:
                    wrapEngine = new SeedWrapEngine(); break;
                default:
                    throw new System.Exception("Unsupported wrap cipher");
            }

            wrapEngine.Init(true, paramSt.CipherParameters);
            byte[] wrapped = wrapEngine.Wrap(plainData, 0, fullLen);

            return wrapped;

        }

        /// <summary>
        /// Unwraps wrapped data to plain data
        /// </summary>
        /// <param name="cipher"></param>
        /// <param name="parameters"></param>
        /// <param name="wrappedData"></param>
        /// <returns></returns>
        /// <exception cref="Exception"></exception>
        public byte[] Decrypt(CipherEnum cipher, ICipherParameters parameters, byte[] wrappedData)
        {
            wrapCipherEnum = cipher;
            ParamStruct paramSt = CryptHelper.GetKeyIvParams(parameters);
            paramS = paramSt;
            switch (cipher)
            {
                case CipherEnum.AesWrapPad:
                    wrapEngine = new AesWrapPadEngine(); break;
                case CipherEnum.AriaWrapPad:
                    wrapEngine = new AriaWrapPadEngine(); break;
                case CipherEnum.CamelliaWrap:
                    wrapEngine = new CamelliaWrapEngine(); break;
                case CipherEnum.Des3Wrap:
                    wrapEngine = new DesEdeWrapEngine(); break;
                case CipherEnum.DstuWrap:
                    wrapEngine = new Dstu7624WrapEngine(256); break;
                case CipherEnum.RC2Wrap:
                    wrapEngine = new RC2WrapEngine(); break;
                case CipherEnum.Rfc3394Wrap:
                    IBlockCipher skipJackCipher = new SkipjackEngine();
                    wrapEngine = new Rfc3394WrapEngine(skipJackCipher);
                    break;
                case CipherEnum.Rfc3211Wrap:
                    IBlockCipher twoFishCipher = new TwofishEngine();
                    wrapEngine = new Rfc3211WrapEngine(twoFishCipher);
                    break;
                case CipherEnum.Rfc5649Wrap:
                    IBlockCipher aesBlockCipher = new AesEngine();
                    wrapEngine = new Rfc5649WrapEngine(aesBlockCipher);
                    break;
                case CipherEnum.SeedWrap:
                    wrapEngine = new SeedWrapEngine(); break;
                default:
                    throw new System.Exception("Unsupported wrap cipher");
            }

            wrapEngine.Init(false, paramSt.CipherParameters);
            byte[] unwraooed = wrapEngine.Unwrap(wrappedData, 0, wrappedData.Length);

            return EnDeCodeHelper.GetBytesTrimNulls(unwraooed);
        }



        public byte[] Wrap(byte[] input, int inOff, int length)
        {
            if (forWrap)
            {
                return wrapEngine.Wrap(input, inOff, length);
            }
            else
            {
                return wrapEngine.Unwrap(input, inOff, length);
            }
        }

        public byte[] Unwrap(byte[] input, int inOff, int length)
        {
            if (!forWrap)
            {
                return wrapEngine.Unwrap(input, inOff, length);
            }
            else
            {
                return wrapEngine.Wrap(input, inOff, length);
            }
        }


    }
}
