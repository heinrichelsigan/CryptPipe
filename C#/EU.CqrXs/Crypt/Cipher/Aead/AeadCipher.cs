using EU.CqrXs.Util;
using Org.BouncyCastle.Cms;
using Org.BouncyCastle.Crypto;
using Org.BouncyCastle.Crypto.Modes;
using Org.BouncyCastle.Crypto.Parameters;
using System.Net.Http.Headers;
using System.Security.Cryptography;
using System.Text;
using Org.BouncyCastle.Crypto.Engines;
using ChaCha20Poly1305 = Org.BouncyCastle.Crypto.Modes.ChaCha20Poly1305;
using System.Diagnostics;

namespace EU.CqrXs.Crypt.Cipher.Aead
{

    /// <summary>
    /// Aead generic cipher that reroutes static encrypt / decrypt
    /// </summary>
    public class AeadCipher : IAeadCipher {
        
        internal readonly IAeadCipher aeadCipher;
        private readonly IBlockCipher blockCipher;
        internal AeadParameters aeadParams;
        private KeyParameter keyParameter;
        internal bool encryption = true; 
        private int result;
        
        /// <summary>MacSize for Mac</summary>
        public int MacSize
        {
            get
            {
                if (aeadCipher != null)
                {
                    if (aeadCipher is AsconAead128 || aeadCipher is AsconEngine)
                        return (8 * 16); // (8 * 20); 
                    if ((blockCipher != null) && (aeadCipher is CcmBlockCipher || aeadCipher is GcmBlockCipher))
                        return blockCipher.GetBlockSize() * 8;
                    if (aeadCipher is ChaCha20Poly1305)
                        return 128;
                }

                return 256;
            }
        }
        
        /// <summary>IvSize for length of initialization vector</summary>
        public int IvSize
        {
            get
            {
                if (aeadCipher != null)
                {
                    if (aeadCipher is ChaCha20Poly1305 || aeadCipher is CcmBlockCipher || aeadCipher is GcmBlockCipher)
                        return 12;
                    if (aeadCipher is AsconAead128 || aeadCipher is AsconEngine)
                        return 16;
                }
                return 16;
            }
        }
        public byte[] Nonce { get; private set; }
        public byte[] Associated { get; internal set; }
        
        
        #region IAeadCipher interface
        
        /// <summary>The name of the algorithm this cipher implements.</summary>
        public string AlgorithmName => aeadCipher.AlgorithmName;
        
        /// <summary>
        /// Init initalizes <see cref="AeadCipher" /> with <see cref="ICipherParameters" /> 
        /// </summary>
        /// <param name="forEncryption"> true if we are setting up for encryption, false otherwise.</param>
        /// <param name="parameters"><see cref="ICipherParameters">the necessary parameters for the underlying cipher</see> to be initialised.</param>
        public void Init(bool forEncryption, ICipherParameters parameters)
        {
            encryption = forEncryption;
            aeadParams = InitAeadParameters(parameters);
            aeadCipher.Init(forEncryption, aeadParams);
        }

        /// <summary>
        /// Add a single byte to the associated data check.
        /// If the implementation supports it, this will be an online operation and will not retain the associated data.
        /// </summary>
        /// <param name="input">the byte to be processed.</param>
        public void ProcessAadByte(byte input) => aeadCipher.ProcessAadByte(input);

        /// <summary>
        /// Add a sequence of bytes to the associated data check.
        /// If the implementation supports it, this will be an online operation and will not retain the associated 
        /// </summary>
        /// <param name="inBytes">the input byte array.</param>
        /// <param name="inOff">the offset into the in array where the data to be processed starts.</param>
        /// <param name="len">the number of bytes to be processed.</param>
        public void ProcessAadBytes(byte[] inBytes, int inOff, int len) =>
            aeadCipher.ProcessAadBytes(inBytes, inOff, len);

        /// <summary>Add a span of bytes to the associated data check.</summary>
        /// <remarks>If the implementation supports it, this will be an online operation and will not retain the associated data.</remarks>
        /// <param name="input">the span containing the data.</param>
        public void ProcessAadBytes(ReadOnlySpan<byte> input) => aeadCipher.ProcessAadBytes(input);

        /// <summary>Process a single byte of data.</summary>
        /// <param name="input">The byte to be processed.</param>
        /// <param name="outBytes">The output buffer.</param>
        /// <param name="outOff">The offset into the output buffer.</param>
        /// <returns>The number of bytes written to the output buffer.</returns>
        /// <exception cref="DataLengthException">If the output buffer is too small.</exception>
        public int ProcessByte(byte input, byte[] outBytes, int outOff) =>
            aeadCipher.ProcessByte(input, outBytes, outOff);

        /// <summary>Process a single byte of data using Spans.</summary>
        /// <param name="input">The byte to be processed.</param>
        /// <param name="output">The output span.</param>
        /// <returns>The number of bytes written to the output span.</returns>
        public int ProcessByte(byte input, Span<byte> output) => aeadCipher.ProcessByte(input, output);

        /// <summary>Process a sequence of bytes from the input buffer.</summary>
        /// <param name="inBytes">The input buffer.</param>
        /// <param name="inOff">The offset into the input buffer.</param>
        /// <param name="len">The length of data to process.</param>
        /// <param name="outBytes">The output buffer.</param>
        /// <param name="outOff">The offset into the output buffer.</param>
        /// <returns>The number of bytes written to the output buffer.</returns>
        /// <exception cref="DataLengthException">If the output buffer is too small.</exception>
        public int ProcessBytes(byte[] inBytes, int inOff, int len, byte[] outBytes, int outOff) =>
            aeadCipher.ProcessBytes(inBytes, inOff, len, outBytes, outOff);

        /// <summary>Process a span of bytes from the input.</summary>
        /// <param name="input">The input span.</param>
        /// <param name="output">The output span.</param>
        /// <returns>The number of bytes written to the output span.</returns>
        public int ProcessBytes(ReadOnlySpan<byte> input, Span<byte> output) => aeadCipher.ProcessBytes(input, output);

        /// <summary>Finish the operation, generating or verifying the MAC.</summary>
        /// <param name="outBytes">The output buffer for remaining data and/or MAC.</param>
        /// <param name="outOff">The offset into the output buffer.</param>
        /// <returns>Number of bytes written to the output buffer.</returns>
        /// <exception cref="InvalidOperationException">If the cipher is in an inappropriate state.</exception>
        /// <exception cref="InvalidCipherTextException">If the MAC check fails.</exception>
        public int DoFinal(byte[] outBytes, int outOff) => aeadCipher.DoFinal(outBytes, outOff);

        /// <summary>Finish the operation using Spans, generating or verifying the MAC.</summary>
        /// <param name="output">The output span for remaining data and/or MAC.</param>
        /// <returns>Number of bytes written to the output span.</returns>
        /// <exception cref="InvalidCipherTextException">If the MAC check fails.</exception>
        public int DoFinal(Span<byte> output) => aeadCipher.DoFinal(output);

        /// <summary>Return the Message Authentication Code (MAC) generated or verified by the cipher.</summary>
        /// <returns>A byte array containing the MAC Block.</returns>
        public byte[] GetMac() => aeadCipher.GetMac();

        /// <summary>Return the size of the output buffer required for a ProcessBytes call with <paramref name="len"/> bytes.</summary>
        /// <param name="len">Input length.</param>
        /// <returns>The space required for ProcessBytes with len bytes of input.</returns>
        public int GetUpdateOutputSize(int len) => aeadCipher.GetUpdateOutputSize(len);

        /// <summary>Return the size of the output buffer required for a ProcessBytes plus a DoFinal call with <paramref name="len"/> bytes.</summary>
        /// <param name="len">Input length.</param>
        /// <returns>The space required for ProcessBytes and DoFinal with len bytes of input.</returns>
        public int GetOutputSize(int len) => aeadCipher.GetOutputSize(len);

        /// <summary>
        /// Reset the cipher to the same state as it was after the last init (if there was one).
        /// </summary>
        public void Reset() => aeadCipher.Reset();

        #endregion IAeadCipher interface
        
        #region AeadCipher ctors 
        
        /// <summary>
        /// Obsolete: don't use this parameterless ctor, because it only initializes a totally void entity
        /// </summary>
        [Obsolete("Don't use this parameterless constructor, because it only initializes a totally void entity", false)]
        public AeadCipher()
        {
            blockCipher = null;
            aeadCipher = null;
        }
        
        /// <summary>
        /// Standard ctor with one argument needed for proper initialization to set <see cref="IAeadCipher"/>
        /// </summary>
        /// <param name="cparams"><see cref="CryptParams" /></param>
        /// <exception cref="ArgumentException">When any other thenn Aead Cipher</exception>
        public AeadCipher(CryptParams cparams)
        { 
            ICipherParameters cipherParameters = cparams.SetCipherParameters(true);
            switch (cparams.Cipher)
            {
                case CipherEnum.AesCcm:
                    cipherParameters = cparams.SetKeyIvLen(32, 16, true);
                    blockCipher = new AesEngine();
                    aeadCipher = new CcmBlockCipher(blockCipher);
                    break;
                case CipherEnum.AesGcm:
                    cipherParameters = cparams.SetKeyIvLen(32, 16, true);
                    blockCipher = new AesEngine();
                    aeadCipher = new GcmBlockCipher(blockCipher);
                    break;
                case CipherEnum.Ascon:
                    cipherParameters = cparams.SetKeyIvLen(16, 16, true);
                    aeadCipher = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
                    break;
                case CipherEnum.AsconAead128:
                    aeadCipher = new AsconAead128();
                    cipherParameters = cparams.SetKeyIvLen(16, 16, true);
                    break;
                case CipherEnum.ChachaPoly:
                    aeadCipher = new ChaCha20Poly1305();
                    cipherParameters = cparams.SetKeyIvLen(32, 32, true);
                    break;
                default:
                   throw new ArgumentException($"CipherEnum {cparams.Cipher} isn't an AEAD Cipher", "cparams.Cipher");
                   break;
            }

            aeadParams = InitAeadParameters(cipherParameters);
        }
        
        /// <summary>
        /// ctor that automatically initializes Cipher Engine for encryption / decryption with params
        /// </summary>
        /// <param name="cryptParameters"><see cref="CryptParams" /> </param>
        /// <param name="forEncryption">true for encryption, false for decryption, default to true</param>
        public AeadCipher(CryptParams cryptParameters, bool forEncryption = true)
            : this(cryptParameters)
        {
            this.Init(forEncryption, cryptParameters.CipherParameters);
        }

        #endregion AeadCipher ctors
        
        /// <summary>
        /// InitAeadParameters sets and gets <see cref="AeadParameters" />
        /// </summary>
        /// <param name="cipherParams"></param>
        /// <returns><see cref="AeadParameters" /></returns>
        public AeadParameters InitAeadParameters(ICipherParameters cipherParams)
            => InitAeadParameters(cipherParams, Constants.CCM_BYTES, Constants.CCM_TEXT);
        
        /// <summary>
        /// InitAeadParameters sets and gets <see cref="AeadParameters" />
        /// </summary>
        /// <param name="cipherParams"><see cref="ICipherParameters" /></param>
        /// <param name="nonce"><see cref="T:byte[]" /></param>
        /// <param name="associatedText"><see cref="T:string" /></param>
        /// <returns><see cref="AeadParameters" /></returns>
        public AeadParameters InitAeadParameters(ICipherParameters cipherParams, byte[] nonce, string associatedText)
        {
            KeyParameter keyParam;
            if (cipherParams is KeyParameter)
                keyParameter = ((KeyParameter)cipherParams);
            if (cipherParams is ParametersWithIV)
                keyParameter = ((KeyParameter)(((ParametersWithIV)cipherParams).Parameters));
          
            // keyParameter = new KeyParameter(keyParam.GetKey());
            Nonce = new byte[IvSize];            
            Array.Copy(nonce, 0, Nonce, 0, IvSize);
            Associated = System.Text.Encoding.UTF8.GetBytes(associatedText);
            aeadParams = new AeadParameters(keyParameter, MacSize, Nonce, Associated);
            
            return aeadParams;
        }
        
        /// <summary>
        /// Encrypt encrypts a byte[]
        /// </summary>
        /// <param name="plainData"><see cref="T:byte[]" /></param>
        /// <returns><see cref="T:byte[]">encrypted cipher data</see></returns>
        public byte[] Encrypt(byte[] plainData)
        {
            byte[] macBytes = aeadCipher.GetMac();

            int outOff = 0, outSize = aeadCipher.GetOutputSize(plainData.Length);
            byte[] cipherData = new byte[outSize];
            result = aeadCipher.ProcessBytes(plainData, 0, plainData.Length, cipherData, 0);
            outOff = aeadCipher.DoFinal(cipherData, result);
            result += outOff;
            
            // TODO: 
            return /* (result < outSize) ? cipherData.StretchCutToLength(result) : */ cipherData;
        }
        
        /// <summary>
        /// Decrypt
        /// </summary>
        /// <param name="cipherData"><see cref="T:byte[]">encrypted cipher data</see></param>
        /// <returns><see cref="T:byte[]">deccrypted data</see></returns>
        /// <exception cref="Exception"></exception>
        public  byte[] Decrypt(byte[] cipherData)
        {
            byte[] macBytes = aeadCipher.GetMac();

            int outOff = 0, outSize = aeadCipher.GetOutputSize(cipherData.Length);
            byte[] plainData = new byte[outSize];
            result = aeadCipher.ProcessBytes(cipherData, 0, cipherData.Length, plainData, 0);
            outOff = aeadCipher.DoFinal(plainData, result);
            result += outOff;
            
            // TODO:
            return /* (result < outSize) ? plainData.StretchCutToLength(result) : */ plainData;
        }
        
    }

}
