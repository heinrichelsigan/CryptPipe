/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 1.0.1
 * @since            API 27 Oreo 8.1
 *
 *
 * Coded 2021-2026 by
 * <a href="mailto:he@area23.at">Heinrich.Elsigan</a><a href="https://area23.at">area23.at</a>
 */

package eu.cqrxs.crypt.cipher.block;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.block.BlockCipherBC;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import eu.cqrxs.util.CException;
import eu.cqrxs.util.DbgWriter;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.modes.GOFBBlockCipher;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.crypto.modes.CTSBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.paddings.ZeroBytePadding;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.RC5Parameters;

/**
 * BlockCipherBC generic crypt wrapper class
 * great thanks to the legion of bouncycastle.com
 */
public class BlockCipherBC implements BlockCipher {

    private boolean initialised = false, encryption;
    private byte[] key, iv;
    public int size, keyLen, ivLen;

    public BlockCipher cryptoBlockCipher;;
    public CipherParameters cipherParameters;
    public BlockCipherPadding cryptoBlockCipherPadding;
    protected BufferedBlockCipher bufBChipher;
	protected PaddedBufferedBlockCipher padBufBlockChiph;

    public CipherMode2 cmode2;

    //region BlockCipher Interface

    /**
     * Return the name of the algorithm the cipher implements.
     *
     * @return the name of the algorithm the cipher implements.
     */
    public String getAlgorithmName() {
        return cryptoBlockCipher.getAlgorithmName();
    }

    /**
     * Initialise the cipher.
     *
     * @param forEncryption if true the cipher is initialised for
     *  encryption, if false for decryption.
     * @param params the key and other data required by the cipher.
     * @exception IllegalArgumentException if the params argument is
     * inappropriate.
     */
    public void init(boolean forEncryption, CipherParameters parameters) {

        if (!(parameters instanceof KeyParameter) && !(parameters instanceof ParametersWithIV) &&
                !(parameters instanceof RC5Parameters))
            throw new IllegalArgumentException("only KeyParameter or ParametersWithIV expected.");

        if (parameters instanceof KeyParameter) {
            key = ((KeyParameter)parameters).getKey();
        }

        if (parameters instanceof RC5Parameters) {
            key = ((RC5Parameters)parameters).getKey();
        }

        if (parameters instanceof ParametersWithIV) {

            CipherParameters ivParams = ((ParametersWithIV)parameters).getParameters();
            if (ivParams instanceof KeyParameter)
                key = ((KeyParameter)ivParams).getKey();
            if (parameters instanceof RC5Parameters) {
                key = ((RC5Parameters)parameters).getKey();
            }
            iv = ((ParametersWithIV)parameters).getIV();
        }

        key = (key == null || key.length == 0) ? new byte[0] : key;
        iv = (iv == null || iv.length == 0) ? new byte[0] : iv;
        if (key.length == 0 && iv.length == 0)
            throw new IllegalArgumentException(
                    "KeyParameter and/or ParametersWithIV contain a null or empty key or iv.");

        cipherParameters = parameters;
        encryption = forEncryption;

        /*
        CipherParameters keyParam = (cryptoBlockCipher.getAlgorithmName() == "RC564" ||
                cryptoBlockCipher.getAlgorithmName() == "RC5-64") ?
                new org.bouncycastle.crypto.params.RC5Parameters(key, 2) :
                new org.bouncycastle.crypto.params.KeyParameter(key);

        CipherParameters keyParamIV = new org.bouncycastle.crypto.params.ParametersWithIV(keyParam, iv);


        cipherParameters = keyParamIV;

         */

        KeyParameter ciphKeyParams =  new KeyParameter(key);
        try  {
            cryptoBlockCipher.init(forEncryption, cipherParameters);
        }
        catch (Exception exInit) {
            DbgWriter.msgInfoEx("BlockCiphherBC CryptoBlockCipher " + cryptoBlockCipher.getAlgorithmName() + ":"  +
                            "Exceptíon on cipherMode.Init with IV, trying without IV", exInit, false);
            if (cipherParameters instanceof KeyParameter)
                ciphKeyParams = ((KeyParameter)cipherParameters);
            if (cipherParameters instanceof ParametersWithIV)
                ciphKeyParams = ((KeyParameter) ((ParametersWithIV) cipherParameters).getParameters());
            try {
                if (ciphKeyParams != null)
                    cryptoBlockCipher.init(forEncryption, ((KeyParameter)ciphKeyParams));
            }
            catch (Exception exInit2) {
                DbgWriter.msgInfoEx("BlockCipherBC CryptoBlockCipher " + cryptoBlockCipher.getAlgorithmName() + ": Exceptíon on " +
                        "cipherMode.Init with keyOnly, without IV failed!", exInit2, false);
            }
        }
		
		if (CryptHelper.isNullByteArray(iv)) {
			cmode2 = CipherMode2.ECB; 
		}
        padBufBlockChiph = new PaddedBufferedBlockCipher(cryptoBlockCipher, cryptoBlockCipherPadding);
		// Set PaddedBufferedBlockCipher by CipherMode
        padBufBlockChiph = BlockCipherBC.switchPadBufCiphByCipherMode2(
                padBufBlockChiph,
                cryptoBlockCipher,
                cryptoBlockCipherPadding,
                cmode2,
                size);

        bufBChipher = (BufferedBlockCipher) BlockCipherBC.switchPadBufCiphByCipherMode2(
                padBufBlockChiph,
                cryptoBlockCipher,
                cryptoBlockCipherPadding,
                cmode2,
                size);


        // cipherMode init with initialization vector only when Mode isn't ECB and Algo is IV init capable
        CipherParameters kCiphParams = cipherParameters;
        if (cmode2 == CipherMode2.ECB || !canAlgoKeyIV(cryptoBlockCipher)) {
             if (cipherParameters instanceof KeyParameter)
                 kCiphParams = ((KeyParameter) cipherParameters);
             if (cipherParameters instanceof ParametersWithIV)
                 kCiphParams = ((KeyParameter) ((ParametersWithIV) cipherParameters).getParameters());
        }

        try {
            padBufBlockChiph.init(forEncryption, cipherParameters);
        }
        catch (Exception exInit) {
            DbgWriter.msgInfoEx("CryptBounceCastle " + padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                            "Exceptíon on cipherMode.Init with IV, trying without IV", exInit, false);
            if (cipherParameters instanceof KeyParameter)
                kCiphParams = ((KeyParameter)cipherParameters);
            if (cipherParameters instanceof ParametersWithIV)
                kCiphParams = ((KeyParameter) ((ParametersWithIV) cipherParameters).getParameters());
            try {
                padBufBlockChiph.init(forEncryption, kCiphParams);
            }
            catch (Exception exInit2) {
                DbgWriter.msgInfoEx("BlockCipherBC " +
                    padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                    " Exceptíon on cipherMode.Init with IV, trying without IV", 
					exInit2, false);
                bufBChipher.init(forEncryption, kCiphParams);
                // throw new RuntimeException("§xception in BlockCipherBC init", exInit2);
            }
        }

        initialised = true;
    }

    /**
     * Return the block size for this cipher (in bytes).
     *
     * @return the block size for this cipher in bytes.
     */
    public int getBlockSize() {
        return cryptoBlockCipher.getBlockSize();
    }

    /**
     * Process one block of input from the array in and write it to
     * the out array.
     *
     * @param input the array containing the input data.
     * @param inOff offset into the in array the data starts at.
     * @param output the array the output data will be copied into.
     * @param outOff the offset into the out array the output will start at.
     * @exception DataLengthException if there isn't enough data in input , or
     * space in out.
     * @exception IllegalStateException if the cipher isn't initialised.
     * @return the number of bytes processed and produced.
     */
    public int processBlock(byte[] input, int inOff, byte[] output, int outOff)  {
        int len = input.length + (size - (input.length % size));
        output = new byte[len];
        return cryptoBlockCipher.processBlock(input, inOff, output, outOff);
    }

    /**
     * Reset the cipher. After resetting the cipher is in the same state
     * as it was after the last init (if there was one).
     */
    public void reset() {
        cryptoBlockCipher.reset();
    }

    //endregion IBlockCipher Interface

    /**
     * parameterless default constructor
     */
    public BlockCipherBC()  {
        cryptoBlockCipher = null;
        cipherParameters = null;
        bufBChipher = null;
        cryptoBlockCipherPadding = new ZeroBytePadding();
    }

    public BlockCipherBC(CryptParams cparams) {

        int ssize = cparams.size;
        switch (cparams.cipher) {
            case CipherEnum.Aes:
                ssize = 256;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 32, true);
				cryptoBlockCipher = new AESEngine();
			break;
            // case CipherEnum.JAes:
            //     cryptoBlockCipher = new JAes(size);
            //     size = 128;
            //     break;
            case CipherEnum.AesLight:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 32, true);
                cryptoBlockCipher = new AESLightEngine();
                break;
            case CipherEnum.Aria:
                cipherParameters = cparams.setSizeKeyIvLen(256, 32, 32, true);
                cryptoBlockCipher = new ARIAEngine();
                break;
            case CipherEnum.BlowFish:
                ssize = 64;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 8, 8, false);
                cryptoBlockCipher = new BlowfishEngine();
                break;
            case CipherEnum.Fish2:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new TwofishEngine();
                break;
            case CipherEnum.Fish3:
                ssize = 512;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 64, 32, false);
                cryptoBlockCipher = new ThreefishEngine(ssize);
                break;
            case CipherEnum.Camellia:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new CamelliaEngine();
                break;
            case CipherEnum.CamelliaLight:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new CamelliaLightEngine();
                break;
            case CipherEnum.Cast5:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new CAST5Engine();
                break;
            case CipherEnum.Cast6:
				ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 32, true);
                cryptoBlockCipher = new CAST6Engine();
                break;
            case CipherEnum.Des:
                ssize = 64;
                cryptoBlockCipher = new DESEngine();
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 8, 8, true);
                break;
            case CipherEnum.Des3:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 8, false);
                cryptoBlockCipher = new DESedeEngine();
                break;
            case CipherEnum.Dstu7624:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, false);
                cryptoBlockCipher = new DSTU7624Engine(ssize);
                break;
            case CipherEnum.Gost28147:
                ssize = 256;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 16, true);
                cryptoBlockCipher = new GOST28147Engine();
                break;
            case CipherEnum.Idea:
                cipherParameters = cparams.setCipherParameters(true);
                cryptoBlockCipher = new IDEAEngine();
                break;
            case CipherEnum.Noekeon:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, false);
                cryptoBlockCipher = new NoekeonEngine();
                break;
            case CipherEnum.RC2:
				ssize = 256;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 32, true);
                cryptoBlockCipher = new RC2Engine();
                break;
            case CipherEnum.RC532:
                cipherParameters = cparams.setCipherParameters(true);
                cryptoBlockCipher = new RC532Engine();
                break;
            case CipherEnum.RC564:
                ssize = 64;
                // cipherParameters = cparams.setSizeKeyIvLen(64, 32, 32, true);
                cipherParameters =  cparams.setCipherParameters(true);
                byte[] keyd = ((KeyParameter)cipherParameters).getKey();
                RC5Parameters rcParams = new org.bouncycastle.crypto.params.RC5Parameters(keyd, 2);
                cipherParameters = rcParams;
                cryptoBlockCipher = new RC564Engine();
                break;
            case CipherEnum.RC6:
                // size = 128;
                cipherParameters = cparams.setCipherParameters(true);
                cryptoBlockCipher = new RC6Engine();
                break;
            case CipherEnum.Rijndael:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new RijndaelEngine();
                break;
            case CipherEnum.Seed:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new SEEDEngine();
                break;
            case CipherEnum.Serpent:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, false);
                cryptoBlockCipher = new SerpentEngine();
                break;
            case CipherEnum.SM4:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, false);
                cryptoBlockCipher = new SM4Engine();
                break;
            case CipherEnum.SkipJack:
                ssize = 256;
                cipherParameters = cparams.setMinMaxLen(ssize, 10, -1, -1, -1);
                // cipherParameters = cparams.setCipherParameters(true);
                cryptoBlockCipher = new SkipjackEngine();
                break;
            case CipherEnum.Tea:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new TEAEngine();
                break;
            case CipherEnum.Tnepres:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 32, 32, false);
                cryptoBlockCipher = new TnepresEngine();
                break;
            case CipherEnum.XTea:
                ssize = 128;
                cipherParameters = cparams.setSizeKeyIvLen(ssize, 16, 16, true);
                cryptoBlockCipher = new XTEAEngine();
                break;
            // case CipherEnum.ZenMatrix:
            //     cipherParameters = cparams.setSizeKeyIvLen(16, 16, 16, false);
            //     // TODO: port it to java
            //     cryptoBlockCipher = new ZenMatrix(size);
            //     break;
            default:
                cipherParameters = cparams.setCipherParameters(true);
                cryptoBlockCipher = new AESEngine();
                break;
        }
        if (cparams.cipher == CipherEnum.Fish3)
            size = ssize;
        else
            size = Math.min(ssize, cryptoBlockCipher.getBlockSize());
    }

    /**
     * Generic BlockCipherBC constructor
     * @param cparams parameters to crypt
     * @param init init first time with a new key
     */
    public BlockCipherBC(CryptParams cparams, boolean init)  {

        this(cparams);

        if (cryptoBlockCipher.getAlgorithmName() == "RC564" || cryptoBlockCipher.getAlgorithmName() == "RC5-64")
            cryptoBlockCipher = new RC564Engine();
        cryptoBlockCipherPadding = new ZeroBytePadding();
        cmode2 = cparams.cmode2;

        init(init, cipherParameters);
    }


    /**
     * canAlgoKeyIV
     * @param blockCipher {@link BlockCipher}
     * @return true, if algo handles initialization with key and initialization vector
     */
    protected boolean canAlgoKeyIV(BlockCipher blockCipher) {
        if (blockCipher == null)
            blockCipher = cryptoBlockCipher;
        String algoName = blockCipher.getAlgorithmName().toUpperCase();
        if (algoName.startsWith("AES") || algoName.startsWith("RIJNDAEL"))
            return false;
        if (algoName.startsWith("ARIA") || algoName.startsWith("ASCON"))
            return false;
        if (algoName.startsWith("CAST") || algoName.startsWith("GOST"))
            return false;
        if (algoName.startsWith("RC") || algoName.startsWith("IDEA"))
            return false;
        if (algoName.startsWith("SKIPJACK") || algoName == "DESEDE")
            return false;
        if (algoName.startsWith("TEA") || algoName.startsWith("XTEA"))
            return false;
        return true;
    }
	
	
	
	/**
     * switchPadBufCiphByCipherMode2
     * @param padBufChiph {@link PaddedBufferedBlockCipher} initial
	 * @param blockCiph {@link BlockCipher} initial
	 * @param blockPad {@link BlockCipherPadding} padding of BlockCipher
	 * @param cMode2 {@link CipherMode2}
	 * @param bsize block size 
     * @return PaddedBufferedBlockCipher modified {@link PaddedBufferedBlockCipher}
     */
    public static PaddedBufferedBlockCipher switchPadBufCiphByCipherMode2(
                    PaddedBufferedBlockCipher padBufChiph,
					BlockCipher blockCiph,
					BlockCipherPadding blockPad,
					CipherMode2 cMode2,
					int bsize) {
				
		padBufChiph = new PaddedBufferedBlockCipher(blockCiph, blockPad);				
        if (cMode2 == CipherMode2.CBC) {
			
			CBCBlockCipher cbcCiph = new CBCBlockCipher(blockCiph);
            padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) cbcCiph, blockPad);
		}
        else if (cMode2 == CipherMode2.CFB) {
			CFBBlockCipher cfbCiph = new CFBBlockCipher(blockCiph, bsize);
            padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) cfbCiph, blockPad);
		}
		else if (cMode2 == CipherMode2.CCM) {
		     CCMBlockCipher ccmCiph = new CCMBlockCipher(blockCiph);
		     padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) ccmCiph, blockPad);
		}
        else if (cMode2 == CipherMode2.CTS) {
            CTSBlockCipher ctsCiph = new CTSBlockCipher(blockCiph);
            padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) ctsCiph, blockPad);
        }
        else if (cMode2 == CipherMode2.EAX) {
            EAXBlockCipher eaxCiph = new EAXBlockCipher(blockCiph);
            padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) eaxCiph, blockPad);
        }
        else if (cMode2 == CipherMode2.GOFB) {
            GOFBBlockCipher gOfbCiph = new GOFBBlockCipher(blockCiph);
            padBufChiph = new PaddedBufferedBlockCipher((BlockCipher) gOfbCiph, blockPad);
        }
		else if (cMode2 == CipherMode2.ECB) {
            padBufChiph = new PaddedBufferedBlockCipher(blockCiph, blockPad);
		}
        
        return padBufChiph;
    }

	
    /**
     * Generic CryptBounceCastle encrypt member function
     * @param plainData plain data byte[] array
     * @return encrypted byte[] array
     */
    public byte[] encrypt(byte[] plainData) throws InvalidCipherTextException {
        plainData = cryptoBlockCipher.getAlgorithmName() == "RC564" ||
                cryptoBlockCipher.getAlgorithmName() == "RC5-64" ?
                EnDeCodeHelper.getBytesFromBytes(plainData, 6, true) : plainData;

        int result = 0;


        int outputSize = padBufBlockChiph.getOutputSize(plainData.length);
        DbgWriter.msg(String.format("%-16s %d => %d", "EnCrypt", plainData.length, outputSize), false);
        byte[] cipherData = new byte[outputSize];
        try {
            result = padBufBlockChiph.processBytes(plainData, 0, plainData.length, cipherData, 0);
            padBufBlockChiph.doFinal(cipherData, result);
        } catch (Exception exEncrypt) {
            DbgWriter.msgInfoEx("BlockCipherBC " +
                    padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                    ": Exceptíon on encrypt", exEncrypt, false);
            try {
                cipherData = new byte[outputSize];
                result = padBufBlockChiph.processBytes(plainData, 0, plainData.length, cipherData, 0);
            } catch (Exception exEncrypt2) {
                DbgWriter.msgInfoEx("BlockCipherBC" +
                        padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                        ": Exceptíon on 2x decrypting", exEncrypt2, false);
                throw new CException("Excpetion in BlockCipherBC Decrypt", exEncrypt2);
            }
        }

        return cipherData;
    }


    /**
     * Generic decrypt member function
     * @param cipherData encrypted byte[] arrey
     * @return decrypted plain byte[] data
     */
    public byte[] decrypt(byte[] cipherData, boolean isSecurePipe) {

        int outputSize = padBufBlockChiph.getOutputSize(cipherData.length);
        int finalSize = outputSize;
        byte[] plainData = new byte[outputSize];
        int result = 0, endelta = 0;
        try {
            result = padBufBlockChiph.processBytes(cipherData, 0, cipherData.length, plainData, 0);
            endelta = padBufBlockChiph.doFinal(plainData, result);
            finalSize = result + endelta;
        }
        catch (Exception exDecrypt) {
            DbgWriter.msgInfoEx("BlockCipherBC " +
                    padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                    ": Exceptíon on decrypting final block", exDecrypt, false);
            try {
                plainData = new byte[outputSize];
                result = padBufBlockChiph.processBytes(cipherData, 0, cipherData.length, plainData, 0);
                endelta = 0;
            } catch (Exception exDecrypt2) {
                DbgWriter.msgInfoEx("BlockCipherBC" +
                        padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                        ": Exceptíon on 2x decrypting final block", exDecrypt2, false);
                throw new CException(padBufBlockChiph.getUnderlyingCipher().getAlgorithmName() +
                        ": Exceptíon on 2x decrypting final block", exDecrypt2);
            }
            // plainData = new byte[outputSize];
            // result = padBufBlockChiph.processBytes(plainData, 0, cipherData.length, cipherData, 0);
        }
        finalSize = result + endelta;
        DbgWriter.msg(String.format("%-15s %d => %d", "DeCrypt", cipherData.length, finalSize), false);

        if (cryptoBlockCipher.getAlgorithmName() == "RC564" ||
                cryptoBlockCipher.getAlgorithmName() == "RC5-64")
            return EnDeCodeHelper.getBytesTrimNulls(plainData);
        if (isSecurePipe)
            return CryptHelper.stretchCutToLength(plainData, finalSize + 1);

        return CryptHelper.stretchCutToLength(plainData, finalSize);

        // return plainData;
    }

}
