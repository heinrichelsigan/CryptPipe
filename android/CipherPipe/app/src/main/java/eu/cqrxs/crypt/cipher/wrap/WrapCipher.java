package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.crypt.cipher.wrap.WrapCipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.Wrapper;

/**
 * WrapCipher is responsible for en-/de-code conccerning all wrap chipher algorithms 
 */
public class WrapCipher implements Wrapper {

	protected boolean forWrap = true, initialised = false;

	protected Wrapper wrapEngine;

	protected CipherParameters cipherParams;

	protected WrapCipherEnum wrapCipher;
	protected CipherEnum ciph;

	protected int blockSize = 8;

	//region Wrapper interface
	public String getAlgorithmName() {
		if (wrapEngine == null) 
			return "(engine not initialized!";
		
		return wrapEngine.getAlgorithmName();		
	}

	public void init(boolean forWrapping, CipherParameters parameters) {
		forWrap = forWrapping;
		wrapEngine.init(forWrapping, parameters);
		initialised = true;
	}

	public byte[] wrap(byte[] input, int inOff, int length) {
		byte[] unwrapped = new byte[0];
		try {
			unwrapped = (forWrap) ? wrapEngine.wrap(input, inOff, length)
					: wrapEngine.unwrap(input, inOff, length);
		} catch (Exception invalidCipherEx) {
			DbgWriter.msgInfoEx("wrap failed: ", invalidCipherEx, false);
			throw new RuntimeException(invalidCipherEx);
		}
		return unwrapped;
	}

	public byte[] unwrap(byte[] input, int inOff, int length) {
		byte[]  wrapped = new byte[0];
		try {
			wrapped = (!forWrap) ? wrapEngine.unwrap(input, inOff, length)
					: wrapEngine.wrap(input, inOff, length);
		} catch (Exception invalidCipherEx) {
			DbgWriter.msgInfoEx("unwrap failed: ", invalidCipherEx, false);
			throw new RuntimeException(invalidCipherEx);
		}

		return wrapped;
	}
	//endregion Wrapper interface

	/**
	 * ctor
	 * @param cryptParams
	 * @param forWrapping
	 */
	public WrapCipher(CryptParams cryptParams, boolean forWrapping)  {
		wrapCipher = cryptParams.wrapCipher;
		ciph = cryptParams.cipher;
		setEngineParamsForWrapping(cryptParams, forWrapping);
	}


	/**
	 * setEngineParamsForWrapping sets wrap engine and key iv parameters
	 * @param cryptParams {@link CryptParams}
	 * @param forWrapping {@link boolean}
	 */
	protected void setEngineParamsForWrapping(CryptParams cryptParams, boolean forWrapping) {


        wrapCipher = cryptParams.wrapCipher;
        ciph = cryptParams.cipher;
        blockSize = 8;

        if (wrapCipher == WrapCipherEnum.AriaWrapPad ||
                ciph == CipherEnum.AriaWrapPad) {

            cipherParams = cryptParams.setKeyIvLen(16, 4, false);
            wrapEngine = new ARIAWrapPadEngine();

        } else if (wrapCipher == WrapCipherEnum.CamelliaWrap ||
                ciph == CipherEnum.CamelliaWrap) {

            cipherParams =  cryptParams.setKeyIvLen(16, 8, false);
            wrapEngine = new CamelliaWrapEngine();

        } else if (wrapCipher == WrapCipherEnum.Des3Wrap ||
                ciph == CipherEnum.Des3Wrap) {

            cipherParams = cryptParams.setSizeKeyIvLen(128, 16, 8, !forWrapping);
            wrapEngine = new DESedeWrapEngine();

        } else if (wrapCipher == WrapCipherEnum.DstuWrap ||
                ciph == CipherEnum.DstuWrap)  {

            blockSize = 128;
            cipherParams =  cryptParams.setSizeKeyIvLen(128, 32, 16, true);
            wrapEngine = new DSTU7624WrapEngine(blockSize);

        } else if (wrapCipher == WrapCipherEnum.RC2Wrap ||
                ciph == CipherEnum.RC2Wrap)  {

            cipherParams = cryptParams.setSizeKeyIvLen(128, 16, 8, !forWrapping);
            wrapEngine = new RC2WrapEngine();

        } else if (wrapCipher == WrapCipherEnum.Rfc3211Wrap ||
                ciph == CipherEnum.Rfc3211Wrap)  {

            cipherParams =  cryptParams.setSizeKeyIvLen(128, 32, 16, false);
            BlockCipher blockCipher = new AESEngine();
            wrapEngine = new RFC3211WrapEngine(blockCipher);

        } else if (wrapCipher == WrapCipherEnum.Rfc3394Wrap ||
                ciph == CipherEnum.Rfc3394Wrap)  {

            cipherParams = cryptParams.setKeyIvLen(16, 8, false);
            BlockCipher blockCipher = new SkipjackEngine();
            wrapEngine = new RFC3394WrapEngine(blockCipher);

        } else if (wrapCipher == WrapCipherEnum.Rfc5649Wrap ||
                ciph == CipherEnum.Rfc5649Wrap) {

            cipherParams = cryptParams.setKeyIvLen(16, 4, false);
            BlockCipher blockCipher = new AESEngine();
            wrapEngine = new RFC5649WrapEngine(blockCipher);

        } else if (wrapCipher == WrapCipherEnum.SeedWrap ||
                ciph == CipherEnum.SeedWrap) {

            cipherParams =  cryptParams.setKeyIvLen(16, 8, false);
            wrapEngine = new SEEDWrapEngine();

        } else if (wrapCipher == WrapCipherEnum.AesWrapPad ||
                ciph == CipherEnum.AesWrapPad) {

            cipherParams =  cryptParams.setSizeKeyIvLen(128, 16, 4, false);
            wrapEngine = new AESWrapPadEngine();
        }

        if (wrapEngine == null) {
            String cipherDesc = (wrapCipher == null) ? "(null)" : wrapCipher.toString();
            IllegalArgumentException argEx = new IllegalArgumentException("cryptParams.cipher");
            DbgWriter.msgInfoEx("Wrap unknown or null cipher " + wrapCipher,  argEx, false);
            throw argEx;
            // new IllegalArgumentException("cryptParams.cipher");
        }

        blockSize = cryptParams.size;
        
		init(forWrapping, cipherParams);

	}

    /**
     * encrypt
     * @param cparams {@link CryptParams}
	 * @param plainData plain data {@link byte[]}
	 * @return {@link byte[]} encrypted cipher data
     */
    public byte[] encrypt(CryptParams cparams, byte[] plainData)
		throws RuntimeException {

		if (wrapEngine == null || !initialised)
			setEngineParamsForWrapping(cparams, true);

		return encrypt(plainData);
	}

	/**
	 * encrypt bytes with initialited engine
	 * @param plainData plain data {@link byte[]}
	 * @return {@link byte[]} encrypted cipher data
	 */
	public byte[] encrypt(byte[] plainData)  {
		if (wrapEngine == null || !initialised)
			throw new RuntimeException("WrapCipher.Encrypt: wrapEngine not initialized");

		int restlen = (blockSize - (plainData.length % blockSize));
		int fullLen = (restlen < blockSize) ? (plainData.length + restlen) : plainData.length;
		byte[] unwrapped = new byte[fullLen];
		if (fullLen > plainData.length)
		{
			unwrapped = CryptHelper.fillWithZeros(plainData, fullLen);
		}

		byte[] wrapped = wrapEngine.wrap(unwrapped, 0, fullLen);

		return wrapped;
	}



	/**
     * decrypt
     * @param cparams {@link CryptParams}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public byte[] decrypt(CryptParams cparams, byte[] cipherData) {

		if (wrapEngine == null || !initialised)
			setEngineParamsForWrapping(cparams, false);
		return decrypt(cipherData);
	}


	/**
	 * decrypt bytes with initialited engine
	 * @param cipherData {@link byte[]} encrypted cipher data
	 * @return plain data {@link byte[]} decrypted data
	 */
	public byte[] decrypt(byte[] cipherData) {
		if (wrapEngine == null || !initialised)
			throw new RuntimeException("WrapCipher.Decrypt: wrapEngine not initialized");

		int restlen = (blockSize - (cipherData.length % blockSize));
		int fullLen = (restlen < blockSize) ? (cipherData.length + restlen) : cipherData.length;
		byte[] wrappedData = new byte[fullLen];
		if (fullLen > cipherData.length)
		{
			wrappedData = CryptHelper.fillWithZeros(cipherData, fullLen);
		}


		byte[] unwrapped = new byte[fullLen];
		try
		{
			unwrapped = wrapEngine.unwrap(cipherData, 0, cipherData.length);
		}
		catch (Exception exWrap)
		{
			String infoMsg = "WrapCipher Decrypt / Unwrap for " + wrapCipher + " throwed Exception: " + exWrap.getClass();
			DbgWriter.msgInfoEx( infoMsg, exWrap, false);
			try {
				unwrapped = wrapEngine.unwrap(wrappedData, 0, fullLen);
			} catch (Exception eUnWrap2) {
				DbgWriter.msgInfoEx("WrapCipher Decrypt / Unwrap failed on cipher " + wrapCipher, eUnWrap2, false);
				Exception runtimex = new RuntimeException("WrapCipher Decrypt / Unwrap failed twice on wrap cipher: " + wrapCipher, eUnWrap2);
				DbgWriter.msgInfoEx("WrapCipher Decrypt / Unwrap failed twice on wrap cipher: " + wrapCipher, runtimex, false);
				throw new RuntimeException("WrapCipher Decrypt / Unwrap failed 2x on wrap cipher: " + wrapCipher, eUnWrap2);
			}
		}

		return EnDeCodeHelper.getBytesTrimNulls(unwrapped);
	}
	
}
