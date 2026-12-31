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
        protected bool forWrap = true, initialised = false;
        internal CipherEnum wrapCipher;
        internal IWrapper wrapEngine;
        internal ICipherParameters cipherParameters;
        int blockSize = 8;

        #region  IWrapper interface
        
        /// <summary>The name of the algorithm this cipher implements.</summary>
        public string AlgorithmName => wrapEngine.AlgorithmName;

        /// <summary>
        /// Init initalizes <see cref="IWrapper" /> with <see cref="ICipherParameters" /> 
        /// </summary>
        /// <param name="forWrapping"> true if we are setting up for wrapping, false for unwrapping.</param>
        /// <param name="parameters"><see cref="ICipherParameters">the necessary parameters for the cipher</see> to be initialised.</param>
        public void Init(bool forWrapping, ICipherParameters parameters)
        {
            forWrap = forWrapping;
            wrapEngine.Init(forWrap, parameters);
            initialised = true;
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

        #endregion  IWrapper interface
        
        /// <summary>
        /// WrapCipher constructor
        /// </summary>
        /// <param name="cryptParams"><see cref="CryptParams" /></param>
        /// <param name="forWrapping"><see cref="T:bool"/>
        ///             true for wrapping, false for unwrapping
        /// </param>
        public WrapCipher(CryptParams cryptParams, bool forWrapping)
        {
            wrapCipher = cryptParams.Cipher;
            InitEngineForWrapping(cryptParams, forWrapping);
        }


        /// <summary>
        /// InitEngineForWrapping sets wrap engine and key iv parameters
        /// </summary>
        /// <param name="cparams"><see cref="CryptParams" /></param>
        /// <param name="forWrapping"></param>
        /// <exception cref="ArgumentException"></exception>
        public void InitEngineForWrapping(CryptParams cparams, bool forWrapping)
        {            
            blockSize = 8;
            cparams.Size = 8;
            wrapCipher = cparams.Cipher;
            forWrap = forWrapping;            

            switch (cparams.Cipher)
            {
                case CipherEnum.AesWrapPad:
                    cipherParameters = cparams.SetBlockSizeKeyIvLen(128, 16, 4, false);
                    wrapEngine = new AesWrapPadEngine(); 
                    break;
                case CipherEnum.AriaWrapPad:
                    cipherParameters = cparams.SetKeyIvLen(16, 4, false);
                    wrapEngine = new AriaWrapPadEngine(); 
                    break;
                case CipherEnum.CamelliaWrap:
                    cipherParameters = cparams.SetKeyIvLen(16, 8, false);                  
                    wrapEngine = new CamelliaWrapEngine(); 
                    break;
                case CipherEnum.Des3Wrap:
                    cipherParameters = cparams.SetBlockSizeKeyIvLen(128, 16, 8, !forWrapping);
                    wrapEngine = new DesEdeWrapEngine(); 
                    break;
                case CipherEnum.DstuWrap:
                    cipherParameters = cparams.SetBlockSizeKeyIvLen(128, 32, 16, true);
                    blockSize = cparams.Size;
                    wrapEngine = new Dstu7624WrapEngine(blockSize);
                    break;
                case CipherEnum.RC2Wrap:
                    cipherParameters = cparams.SetBlockSizeKeyIvLen(128, 16, 8, !forWrapping);;
                    wrapEngine = new RC2WrapEngine();  
                    break;
                case CipherEnum.Rfc3394Wrap:
                    cipherParameters = cparams.SetKeyIvLen(10, 8, false);
                    IBlockCipher skipJackCipher = new SkipjackEngine();
                    wrapEngine = new Rfc3394WrapEngine(skipJackCipher);
                    break;
                case CipherEnum.Rfc3211Wrap:
                    cipherParameters = cparams.SetBlockSizeKeyIvLen(128, 32, 16, false);
                    IBlockCipher twoFishCipher = new TwofishEngine();
                    wrapEngine = new Rfc3211WrapEngine(twoFishCipher);
                    break;
                case CipherEnum.Rfc5649Wrap:
                    cipherParameters = cparams.SetKeyIvLen(16, 4, false);
                    IBlockCipher aesBlockCipher = new AesEngine();
                    wrapEngine = new Rfc5649WrapEngine(aesBlockCipher);
                    break;
                case CipherEnum.SeedWrap:
                    cipherParameters = cparams.SetKeyIvLen(16, 8, false);
                    wrapEngine = new SeedWrapEngine();
                    break;
                default:
                    ArgumentException argEx =
                        new ArgumentException($"Unsupported wrap cipher {wrapCipher}", "cparams");
                    Area23Log.LogOriginMsgEx("WrapCipher",$"Unsupported wrap cipher {wrapCipher}", argEx);
                    throw argEx;
                    break;
            }
           
            blockSize = cparams.Size;
            Init(forWrapping, cipherParameters);        
        }


        /// <summary>
        /// Wraps plainData to wrapped data
        /// </summary>
        /// <param name="cryptParams"><see cref="CryptParams" /></param>
        /// <param name="plainData">plain bytes data</param>
        /// <returns>wrapped data</returns>
        /// <exception cref="Exception"></exception>
        public byte[] Encrypt(CryptParams cryptParams, byte[] plainData)
        {
            if (wrapEngine == null || !initialised)
                InitEngineForWrapping(cryptParams, true);
            return Encrypt(plainData);
        }

        /// <summary>
        /// Unwraps wrapped data to plain data
        /// </summary>
        /// <param name="cryptParams"><see cref="CryptParams" /></param>
        /// <param name="cipherData"></param>
        /// <returns>unwrapped data</returns>
        /// <exception cref="Exception"></exception>
        public byte[] Decrypt(CryptParams cryptParams, byte[] cipherData)
        {
            if (wrapEngine == null || !initialised)
                InitEngineForWrapping(cryptParams, false);
            return Decrypt(cipherData);
        }


        /// <summary>
        /// Wraps plainData to wrapped data with initialized engine
        /// </summary>
        /// <param name="plainData">plain bytes data</param>
        /// <returns>wrapped data</returns>
        /// <exception cref="Exception"></exception>
        public byte[] Encrypt(byte[] plainData)
        {
            if (wrapEngine == null || !initialised)
                throw new CException("WrapCipher.Encrypt: wrapEngine not initialized");

            int restlen = (blockSize - (plainData.Length % blockSize));
            int fullLen = (restlen < blockSize) ? (plainData.Length + restlen) : plainData.Length;
            byte[] unwrapped = new byte[fullLen];
            if (fullLen > plainData.Length)
            {
                unwrapped = plainData.FillWithZeros(fullLen);
            }

            byte[] wrapped = wrapEngine.Wrap(unwrapped, 0, fullLen);

            return wrapped;
        }


        /// <summary>
        /// Unwraps wrapped data to plain data with initialized engine
        /// </summary>
        /// <param name="cipherData">wrapped data</param>
        /// <returns>Unwrapped wrapped data as plain data</returns>
        /// <exception cref="CException"></exception>
        public byte[] Decrypt(byte[] cipherData)
        {
            if (wrapEngine == null || !initialised)
                throw new CException("WrapCipher.Decrypt: wrapEngine not initialized");

            int restlen = (blockSize - (cipherData.Length % blockSize));
            int fullLen = (restlen < blockSize) ? (cipherData.Length + restlen) : cipherData.Length;
            byte[] wrappedData = new byte[fullLen];
            if (fullLen > cipherData.Length)
            {
                wrappedData = cipherData.StretchCutToLength(fullLen);
            }

            byte[] unwrapped = new byte[cipherData.Length];
            try
            {
                unwrapped = wrapEngine.Unwrap(cipherData, 0, cipherData.Length);
            }
            catch (Exception exWrap)
            {
                unwrapped = new byte[fullLen];
                Area23Log.LogOriginMsgEx("WrapCipher", $"{exWrap.GetType()} in Decryot / (Unwrap:", exWrap, 2);
                unwrapped = wrapEngine.Unwrap(wrappedData, 0, cipherData.Length);
            }

            return EnDeCodeHelper.GetBytesTrimNulls(unwrapped);
        }
        
    }

}
