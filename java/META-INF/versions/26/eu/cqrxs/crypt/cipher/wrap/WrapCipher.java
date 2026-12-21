package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.ParamStruct;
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

	protected ParamStruct paramS;

	protected boolean forWrap = true, initialised = false;

	protected Wrapper wrapEngine;

	protected CipherEnum wrapCipherEnum;

	protected int blockSize = 8;

	public String getAlgorithmName() {
		if (wrapEngine == null) 
			return "(engine not initialized!";
		
		return wrapEngine.getAlgorithmName();		
	}

	/**
	 * ctor
	 *
	 * @param cipher
	 * @param parameters
	 * @param forWrapping
	 */
	public WrapCipher(CipherEnum cipher, CipherParameters parameters, boolean forWrapping)  {
		wrapCipherEnum = cipher;
		setParamStructWrapEngine(cipher, parameters, forWrapping);
	}


	/**
	 *
	 * @param cipher
	 * @param parameters
	 * @param forWrapping
	 */
	protected void setParamStructWrapEngine(CipherEnum cipher, CipherParameters parameters, boolean forWrapping) {

		wrapCipherEnum = cipher;
		ParamStruct paramSt = CryptHelper.getKeyIvParams(parameters);
		paramS = paramSt;
		blockSize = 8;

		if (cipher == CipherEnum.AesWrapPad) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 4);
			wrapEngine = new AESWrapPadEngine();
		} else if (cipher == CipherEnum.AriaWrapPad) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 4);
			wrapEngine = new ARIAWrapPadEngine();
		} else if (cipher == CipherEnum.CamelliaWrap) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new CamelliaWrapEngine();
		} else if (cipher == CipherEnum.Des3Wrap) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new DESedeWrapEngine();
		} else if (cipher == CipherEnum.DstuWrap) {
			blockSize = 128;
			paramS = CryptHelper.getKeyIvParams(parameters, 32, 16);
			wrapEngine = new DSTU7624WrapEngine(blockSize);
		} else if (cipher == CipherEnum.RC2Wrap) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new RC2WrapEngine();
		} else if (cipher == CipherEnum.Rfc3211Wrap) {
			BlockCipher blockCipher = new AESEngine();
			wrapEngine = new RFC3211WrapEngine(blockCipher);
		} else if (cipher == CipherEnum.Rfc3394Wrap) {
			BlockCipher blockCipher = new SkipjackEngine();
			wrapEngine = new RFC3394WrapEngine(blockCipher);
		} else if (cipher == CipherEnum.Rfc5649Wrap) {
			BlockCipher blockCipher = new AESEngine();
			wrapEngine = new RFC5649WrapEngine(blockCipher);
		} else if (cipher == CipherEnum.SeedWrap) {
			paramS = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new SEEDWrapEngine();
		}


		if (wrapEngine == null) {
			String cipherDesc = (wrapCipherEnum == null) ? "(null)" : wrapCipherEnum.toString();
			Exception rte = new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
			DbgWriter.msgInfoEx("Wrap unknown or null cipher " + wrapCipherEnum,  rte, false);
			throw new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
		}

		paramS = paramSt;

		if (cipher == CipherEnum.DstuWrap || (!forWrapping && cipher == CipherEnum.Des3Wrap))
			wrapEngine.init(forWrapping, paramSt.keyParameter);
		else
			wrapEngine.init(forWrapping, paramSt.cipherParameters);

	}


	public void init(boolean forWrapping, CipherParameters parameters) {
		forWrap = forWrapping;
		ParamStruct paramSt = CryptHelper.getKeyIvParams(parameters);
		paramS = paramSt;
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


    /**
     * encrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public byte[] encrypt(CipherEnum cipher, CipherParameters parameters, byte[] plainData)
		throws RuntimeException {

		if (wrapEngine == null || !initialised)
			setParamStructWrapEngine(cipher, parameters, true);

		return encrypt(plainData);
	}

	/**
	 * encrypt bytes with initializied engine
	 * @param plainData
	 * @return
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
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public byte[] decrypt(CipherEnum cipher, CipherParameters parameters, byte[] cipherData) {

		if (wrapEngine == null || !initialised)
			setParamStructWrapEngine(cipher, parameters, false);
		return decrypt(cipherData);
	}


	/**
	 * decrypt bytes with initializied engine
	 * @param cipherData
	 * @return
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
			String infoMsg = "WrapCipher Decrypt / Unwrap for " + wrapCipherEnum + " throwed Exception: " + exWrap.getClass();
			DbgWriter.msgInfoEx( infoMsg, exWrap, false);
			try {
				unwrapped = wrapEngine.unwrap(wrappedData, 0, fullLen);
			} catch (Exception eUnWrap2) {
				DbgWriter.msgInfoEx("WrapCipher Decrypt / Unwrap failed on cipher " + wrapCipherEnum, eUnWrap2, false);
				Exception runtimex = new RuntimeException("WrapCipher Decrypt / Unwrap failed twice on wrap cipher: " + wrapCipherEnum, eUnWrap2);
				DbgWriter.msgInfoEx("WrapCipher Decrypt / Unwrap failed twice on wrap cipher: " + wrapCipherEnum, runtimex, false);
				throw new RuntimeException("WrapCipher Decrypt / Unwrap failed 2x on wrap cipher: " + wrapCipherEnum, eUnWrap2);
			}
		}

		return EnDeCodeHelper.getBytesTrimNulls(unwrapped);
	}
	
}
