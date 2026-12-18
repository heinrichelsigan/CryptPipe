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
		int blockSize = 8; 
		
        if (cipher == CipherEnum.AesWrapPad) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 4);
            wrapEngine = new AESWrapPadEngine();
		}
		else if (cipher == CipherEnum.AriaWrapPad) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 4);
            wrapEngine = new ARIAWrapPadEngine();
		}
        else if (cipher == CipherEnum.CamelliaWrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new CamelliaWrapEngine();
		}
        else if (cipher == CipherEnum.Des3Wrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new DESedeWrapEngine();
		}
        else if (cipher == CipherEnum.DstuWrap) {
			blockSize = 128;
			paramSt = CryptHelper.getKeyIvParams(parameters, 32, 16);
			wrapEngine = new DSTU7624WrapEngine(blockSize);
		}
        else if (cipher == CipherEnum.RC2Wrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
            wrapEngine = new RC2WrapEngine();
		}
        else if (cipher == CipherEnum.Rfc3394Wrap) {
            BlockCipher blockCipher = new SkipjackEngine();
			wrapEngine = new RFC3394WrapEngine(blockCipher);
		}
        else if (cipher == CipherEnum.SeedWrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
            wrapEngine = new SEEDWrapEngine();
		}

        if (wrapEngine == null) {
			String cipherDesc = (cipher == null) ? "(null)" : cipher.toString();
			Exception rte = new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
			DbgWriter.msgInfoEx("Wrap unknown or null cipher " + cipher,  rte, false);
			throw new RuntimeException("Unsupported wrap cipher: " + cipherDesc);
		}
		
		paramS = paramSt;
		int restlen =  (blockSize - (plainData.length % blockSize));
        int fullLen = plainData.length + restlen;
        byte[] unwrapped = new byte[fullLen];
        unwrapped = (restlen > 0) ? CryptHelper.fillWithZeros(plainData, fullLen) : plainData;
		
		 if (cipher == CipherEnum.DstuWrap) 
			wrapEngine.init(true, paramSt.keyParameter);
		 else 
			wrapEngine.init(true, paramSt.cipherParameters);
		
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
		int blockSize = 8;  		
		
        if (cipher == CipherEnum.AesWrapPad) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 4);
            wrapEngine = new AESWrapPadEngine();
		}
		else if (cipher == CipherEnum.AriaWrapPad) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 4);
            wrapEngine = new ARIAWrapPadEngine();
		}
        else if (cipher == CipherEnum.CamelliaWrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new CamelliaWrapEngine();
		}
        else if (cipher == CipherEnum.Des3Wrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
			wrapEngine = new DESedeWrapEngine();
		}
        else if (cipher == CipherEnum.DstuWrap) {
			blockSize = 128;
			paramSt = CryptHelper.getKeyIvParams(parameters, 32, 16);
			wrapEngine = new DSTU7624WrapEngine(blockSize);
		}
        else if (cipher == CipherEnum.RC2Wrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
            wrapEngine = new RC2WrapEngine();
		}
        else if (cipher == CipherEnum.Rfc3394Wrap) {
            BlockCipher blockCipher = new SkipjackEngine();
			wrapEngine = new RFC3394WrapEngine(blockCipher);
		}
        else if (cipher == CipherEnum.SeedWrap) {
			paramSt = CryptHelper.getKeyIvParams(parameters, 16, 8);
            wrapEngine = new SEEDWrapEngine();
		}
		
		if (wrapEngine == null) {
			String cipherDesc = (cipher == null) ? "(null)" : cipher.toString();
			Exception rte = new RuntimeException("Unsupported unwrap cipher: " + cipherDesc);
			DbgWriter.msgInfoEx("Wrap unknown or null during unwarpping cipher " + cipher,  rte, false);
			throw new RuntimeException("Unsupported unwrap cipher: " + cipherDesc);
		}
				
		paramS = paramSt;
		int restlen =  (blockSize - (cipherData.length % blockSize));
        int fullLen = cipherData.length + restlen;
        byte[] wrapped = new byte[fullLen];
        wrapped = (restlen > 0) ? CryptHelper.fillWithZeros(cipherData, fullLen) : cipherData;
		
		if (cipher == CipherEnum.Des3Wrap || cipher == CipherEnum.DstuWrap) 
			wrapEngine.init(false, paramS.keyParameter);
		else
			wrapEngine.init(false, paramS.cipherParameters);
		
		byte[] unwrapped = new byte[0];

        try {
            unwrapped = wrapEngine.unwrap(cipherData, 0, fullLen);
        } catch (Exception eUnWrap) {
			DbgWriter.msgInfoEx("Unwrap failed on cipher " + cipher, eUnWrap, false);
			try {
				unwrapped = wrapEngine.unwrap(wrapped, 0, fullLen);            
			} catch (Exception eUnWrap2) {
				DbgWriter.msgInfoEx("Unwrap failed on cipher " + cipher, eUnWrap2, false);
				Exception runtimex = new RuntimeException("wrapEngine.unwrap failed twice on wrap cipher: " + cipher, eUnWrap2);
			DbgWriter.msgInfoEx("wrapEngine.unwrap failed twice on wrap cipher: " + cipher,runtimex, false);
			throw new RuntimeException("wrapEngine.unwrap failed 2x on wrap cipher: " + cipher, eUnWrap2);
			}
        }

        // TODO: TrimNulls
        return EnDeCodeHelper.getBytesTrimNulls(unwrapped);

    }
	
	
	
}
