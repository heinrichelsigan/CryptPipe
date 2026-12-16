package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.Wrapper;

/**
 * WrapCipher is responsible for en-/de-code conccerning all wrap chipher algorithms 
 */
public class WrapCipher implements org.bouncycastle.crypto.Wrapper {

	protected ParamStruct paramS;

	protected boolean forWrap = true;

	protected org.bouncycastle.crypto.Wrapper wrapEngine;

	protected CipherEnum wrapCipherEnum;

	public String getAlgorithmName() {
		if (wrapEngine == null) 
			return "(engine not initialized!";
		
		return wrapEngine.getAlgorithmName();		
	}

	public void init(boolean forWrapping, CipherParameters parameters) {
		forWrap = forWrapping;
		ParamStruct paramSt = CryptHelper.getKeyIvParams(parameters);
		paramS = paramSt;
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

		wrapCipherEnum = cipher;
		ParamStruct paramSt = CryptHelper.getKeyIvParams(parameters);
		paramS = paramSt;
		
		int restlen =  (8 - (plainData.length % 8));
        int fullLen = plainData.length + restlen;
        byte[] unwrapped = new byte[fullLen];
        unwrapped = (restlen > 0) ? CryptHelper.fillWithZeros(plainData, fullLen) : plainData;

        if (cipher == CipherEnum.AesWrapPad)
            wrapEngine = new AESWrapPadEngine();
        if (cipher == CipherEnum.AriaWrapPad)
            wrapEngine = new ARIAWrapPadEngine();
        if (cipher == CipherEnum.CamelliaWrap)
             wrapEngine = new CamelliaWrapEngine();
        if (cipher == CipherEnum.Des3Wrap)
             wrapEngine = new DESedeWrapEngine();
        if (cipher == CipherEnum.DstuWrap)
             wrapEngine = new DSTU7624WrapEngine(16);
        if (cipher == CipherEnum.RC2Wrap)
            wrapEngine = new RC2WrapEngine();
        if (cipher == CipherEnum.Rfc3394Wrap) {
            BlockCipher blockCipher = new SkipjackEngine();
			wrapEngine = new RFC3394WrapEngine(blockCipher);
		}
        if (cipher == CipherEnum.SeedWrap)
            wrapEngine = new SEEDWrapEngine();

        if (wrapEngine == null) {
			String cipherDesc = (cipher == null) ? "(null)" : cipher.toString();
			Exception rte = new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
			DbgWriter.msgInfoEx("Wrap unknown or null cipher " + cipher,  rte, false);
			throw new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
		}
		
		wrapEngine.init(true, paramS.cipherParameters);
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

		wrapCipherEnum = cipher;
		ParamStruct paramSt = CryptHelper.getKeyIvParams(parameters);
		paramS = paramSt;
		
		int restlen =  (8 - (cipherData.length % 8));
        int fullLen = cipherData.length + restlen;
        byte[] wrapped = new byte[fullLen];
        wrapped = (restlen > 0) ? CryptHelper.fillWithZeros(cipherData, fullLen) : cipherData;

        if (cipher == CipherEnum.AesWrapPad)
            wrapEngine = new AESWrapPadEngine();
        if (cipher == CipherEnum.AriaWrapPad)
            wrapEngine = new ARIAWrapPadEngine();
        if (cipher == CipherEnum.CamelliaWrap)
             wrapEngine = new CamelliaWrapEngine();
        if (cipher == CipherEnum.Des3Wrap)
             wrapEngine = new DESedeWrapEngine();
        if (cipher == CipherEnum.DstuWrap)
             wrapEngine = new DSTU7624WrapEngine(16);
        if (cipher == CipherEnum.RC2Wrap)
            wrapEngine = new RC2WrapEngine();
        if (cipher == CipherEnum.Rfc3394Wrap) {
            BlockCipher blockCipher = new SkipjackEngine();
			wrapEngine = new RFC3394WrapEngine(blockCipher);
		}
        if (cipher == CipherEnum.SeedWrap)
            wrapEngine = new SEEDWrapEngine();

	   if (wrapEngine == null) {
			String cipherDesc = (cipher == null) ? "(null)" : cipher.toString();
			Exception rte = new RuntimeException("Unsupported unwrap cipher: " + cipherDesc);
			DbgWriter.msgInfoEx("Wrap unknown or null during unwarpping cipher " + cipher,  rte, false);
			throw new RuntimeException("Unsupported unwrap cipher: " + cipherDesc);
		}
		
		wrapEngine.init(false, paramS.cipherParameters);
		
		byte[] unwrapped = new byte[0];

        try {
            unwrapped = wrapEngine.unwrap(wrapped, 0, fullLen);
        } catch (Exception eUnWrap) {
			DbgWriter.msgInfoEx("Unwrap failed on cipher " + cipher, eUnWrap, false);
			
            throw new RuntimeException(eUnWrap);
        }

        // TODO: TrimNulls
        return EnDeCodeHelper.getBytesTrimNulls(unwrapped);

    }
	
	
	
}
