/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 1.0.1
 * @since            API 27 Oreo 8.1
 *
 *
 * Coded 2021-2026 by
 * <a href="mailto:he@area23.at">Heinrich.Elsigan</a><a href="https://area23.at">area23.at</a>
 */

package eu.cqrxs.crypt.cipher.stream;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.util.DbgWriter;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.modes.*;

/**
 * StreamCipherBC generic crypt wrapper class
 * great thanks to the legion of bouncycastle.com
 */
public class StreamCipherBC implements StreamCipher {

    private boolean initialized = false, encryption;

    public StreamCipher cryptoStreamCipher;
    public CipherParameters streamCParamS;


    //region StreamCipher interface

    /**
     * Return the name of the algorithm the cipher implements.
     *
     * @return the name of the algorithm the cipher implements.
     */
    public String getAlgorithmName() {
        return cryptoStreamCipher.getAlgorithmName();
    }

    /**
     * Initialize the cipher.
     *
     * @param forEncryption if true the cipher is initialised for
     *  encryption, if false for decryption.
     * @param ciphParams the key and other data required by the cipher.
     * @exception IllegalArgumentException if the params argument is
     * inappropriate.
     */
    public void init(boolean forEncryption, CipherParameters ciphParams) {
        encryption = forEncryption;
        cryptoStreamCipher.init(forEncryption, ciphParams);
        initialized = true;
    }

    /**
     * encrypt/decrypt a single byte returning the result.
     *
     * @param in the byte to be processed.
     * @return the result of processing the input byte.
     */
    public byte returnByte(byte in) {
        return cryptoStreamCipher.returnByte(in);
    }

    /**
     * process a block of bytes from in putting the result into out.
     *
     * @param in the input byte array.
     * @param inOff the offset into the in array where the data to be processed starts.
     * @param len the number of bytes to be processed.
     * @param out the output buffer the processed bytes go into.
     * @param outOff the offset into the output byte array the processed data starts at.
     * @return the number of bytes produced - should always be len.
     * @exception DataLengthException if the output buffer is too small.
     */
    public int processBytes(byte[] in, int inOff, int len, byte[] out, int outOff) {

        out = new byte[in.length];
        int i = inOff,  j = outOff, l= 0;
        for (i = inOff; i < (inOff + len); l++) {
            out[j++] = cryptoStreamCipher.returnByte(in[i++]);
        }

        return  l;
    }

    /**
     * reset the cipher. This leaves it in the same state
     * it was at after the last init (if there was one).
     */
    public void reset() {
        cryptoStreamCipher.reset();
    }

    //endregion StreamCipher interface

    /**
     * parameterless default constructor
     */
    public StreamCipherBC()  {
        cryptoStreamCipher = null;
        streamCParamS = null;
    }

    public StreamCipherBC(CryptParams params) {

        if (params.cipher == CipherEnum.ChaCha) {
            streamCParamS = params.setKeyIvLen(32, 8, false);
            cryptoStreamCipher = new ChaChaEngine();
        } else if (params.cipher == CipherEnum.ChaCha7539) {
            streamCParamS = params.setKeyIvLen(32, 12, false);
            cryptoStreamCipher = new ChaCha7539Engine();
        } else if (params.cipher == CipherEnum.XChaCha20) {
            streamCParamS = params.setKeyIvLen(32, 24, false);
            cryptoStreamCipher = new XChaCha20Engine();
        } else if (params.cipher == CipherEnum.HC128) {
            streamCParamS = params.setKeyIvLen(16, 16, false);
            cryptoStreamCipher = new HC128Engine();
        } else if (params.cipher == CipherEnum.HC256) {
            streamCParamS = params.setKeyIvLen(32, 16, false);
            cryptoStreamCipher = new HC256Engine();
        } else if (params.cipher == CipherEnum.Isaac) {
            streamCParamS = params.setCipherParameters(true);
            cryptoStreamCipher = new ISAACEngine();
        } else if (params.cipher == CipherEnum.RC4) {
            streamCParamS = params.setCipherParameters(true);
            cryptoStreamCipher = new RC4Engine();
        } else if (params.cipher == CipherEnum.Salsa20) {
            streamCParamS = params.setKeyIvLen(32, 8, false);
            cryptoStreamCipher = new Salsa20Engine();
        } else if (params.cipher == CipherEnum.XSalsa20) {
            streamCParamS = params.setKeyIvLen(32, 24, false);
            cryptoStreamCipher = new XSalsa20Engine();
        } else if (params.cipher == CipherEnum.Vmpc) {
            streamCParamS = params.setCipherParameters(false);
            cryptoStreamCipher = new VMPCEngine();
        } else if (params.cipher == CipherEnum.VmpcKsa3) {
            streamCParamS = params.setCipherParameters(false);
            cryptoStreamCipher = new VMPCKSA3Engine();
        }

        if (!CryptHelper.isStreamCipher(params.cipher)) {
            IllegalArgumentException argEx = new IllegalArgumentException("params.cipher");
            DbgWriter.msgInfoEx("CipherEnum " + params.cipher + "isn't an StreamCipher", argEx, false);
            throw argEx;
        }
    }


    /**
     * StreamCipherBC constructor
     * @param cparams parameters to crypt
     * @param init init first time with a new key
     */
    public StreamCipherBC(CryptParams cparams, boolean init)  {
        this(cparams);
        init(init, streamCParamS);
    }


    /**
     * Generic CryptBounceCastle encrypt member function
     * @param plainData plain data byte[] array
     * @return encrypted byte[] array
     */
    public byte[] encrypt(byte[] plainData) {

        byte[] cipherData = new byte[plainData.length];
        for (int j = 0; j < plainData.length; j++)  {
            cipherData[j] = returnByte(plainData[j]);
        }

        return cipherData;
    }

    /**
     * Generic decrypt member function
     * @param cipherData encrypted byte[] arrey
     * @return decrypted plain byte[] data
     */
    public byte[] decrypt(byte[] cipherData) {

        byte[] plainData = new byte[cipherData.length];
        for (int j = 0; j < cipherData.length; j++) {
            plainData[j] = returnByte(cipherData[j]);
        }

        return plainData;
    }

}