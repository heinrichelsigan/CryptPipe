package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.util.Constants;
import eu.cqrxs.util.DbgWriter;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.AESEngine;
// import org.bouncycastle.crypto.engines.AsconEngine;
import org.bouncycastle.crypto.engines.AsconAEAD128;
import org.bouncycastle.crypto.engines.AsconEngine;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

import javax.crypto.Cipher;

/**
 * AeadCipher represents {@link AsconAEAD128} {@link ChaCha20Poly1305}
 * {@link CCMBlockCipher} {@link GCMBlockCipher}
 */
public class AeadCipher implements AEADCipher {

    private AEADCipher aeadCiph;
    private BlockCipher blockCiph;
    private AEADParameters aeadParams;
    private KeyParameter keyParameter;
    private boolean encryption = true;
    private int result;
    public byte[] nonce;
    public byte[] associatedText;

    public int getMacSize() {
        if (aeadCiph != null) {
            if (aeadCiph instanceof AsconAEAD128 || aeadCiph instanceof AsconEngine)
                return (8 * 16); // (8 * 20);
            if ((blockCiph != null) && (aeadCiph instanceof CCMBlockCipher || aeadCiph instanceof GCMBlockCipher))
                return blockCiph.getBlockSize() * 8;
            if (aeadCiph instanceof ChaCha20Poly1305)
                return 128;
        }

        return 256;
    }

    public int getIvSize() {
        if (aeadCiph != null)  {
            if (aeadCiph instanceof ChaCha20Poly1305 ||
                    aeadCiph instanceof  CCMBlockCipher ||
                    aeadCiph instanceof GCMBlockCipher)
                return 12;
            if (aeadCiph instanceof AsconAEAD128 || aeadCiph instanceof AsconEngine)
                return 16;
        }
        return 16;

    }


    //region IAeadCipher interface

    /**
     * Return the name of the algorithm.
     *
     * @return the algorithm name.
     */
    public String getAlgorithmName() {
        return aeadCiph.getAlgorithmName();
    }


    /**
     * initialise the underlying cipher. Parameter can either be an AEADParameters or a ParametersWithIV object.
     *
     * @param forEncryption true if we are setting up for encryption, false otherwise.
     * @param cipherParameters the necessary parameters for the underlying cipher to be initialised.
     * @exception IllegalArgumentException if the params argument is inappropriate.
     */
    public void init(boolean forEncryption, CipherParameters cipherParameters)
            throws IllegalArgumentException {

        encryption = forEncryption;
        setAllParams(cipherParameters);
        aeadCiph.init(forEncryption, aeadParams);
    }

    /**
     * Add a single byte to the associated data check.
     * <br>If the implementation supports it, this will be an online operation and will not retain the associated data.
     *
     * @param in the byte to be processed.
     */
    public void processAADByte(byte in) {
        aeadCiph.processAADByte(in);
    }

    /**
     * Add a sequence of bytes to the associated data check.
     * <br>If the implementation supports it, this will be an online operation and will not retain the associated data.
     *
     * @param in the input byte array.
     * @param inOff the offset into the in array where the data to be processed starts.
     * @param len the number of bytes to be processed.
     */
    public void processAADBytes(byte[] in, int inOff, int len) {
        aeadCiph.processAADBytes(in, inOff, len);
    }

    /**
     * encrypt/decrypt a single byte.
     *
     * @param in the byte to be processed.
     * @param out the output buffer the processed byte goes into.
     * @param outOff the offset into the output byte array the processed data starts at.
     * @return the number of bytes written to out.
     * @exception DataLengthException if the output buffer is too small.
     */
    public int processByte(byte in, byte[] out, int outOff) {
        return aeadCiph.processByte(in, out, outOff);
    }


    /**
     * process a block of bytes from in putting the result into out.
     *
     * @param in the input byte array.
     * @param inOff the offset into the in array where the data to be processed starts.
     * @param len the number of bytes to be processed.
     * @param out the output buffer the processed bytes go into.
     * @param outOff the offset into the output byte array the processed data starts at.
     * @return the number of bytes written to out.
     * @exception DataLengthException if the output buffer is too small.
     */
    public int processBytes(byte[] in, int inOff, int len, byte[] out, int outOff) {
        return aeadCiph.processBytes(in, inOff, len, out, outOff);
    }


    /**
     * Finish the operation either appending or verifying the MAC at the end of the data.
     *
     * @param out space for any resulting output data.
     * @param outOff offset into out to start copying the data at.
     * @return number of bytes written into out.
     * @throws IllegalStateException if the cipher is in an inappropriate state.
     * @throws org.bouncycastle.crypto.InvalidCipherTextException if the MAC fails to match.
     */
    public int doFinal(byte[] out, int outOff) {
        int finalResult = -1;
        try {
            finalResult = aeadCiph.doFinal(out, outOff);
        } catch (InvalidCipherTextException e) {
            DbgWriter.msgInfoEx("Exception in doFinal AeadCipher " + aeadCiph.getAlgorithmName() + " ", e, false);
        }
        return finalResult;
    }


    /**
     * Return the value of the MAC associated with the last stream processed.
     *
     * @return MAC for plaintext data.
     */
    public byte[] getMac() {
        return aeadCiph.getMac();
    }

    /**
     * return the size of the output buffer required for a processBytes
     * an input of len bytes.
     * <p>
     * The returned size may be dependent on the initialisation of this cipher
     * and may not be accurate once subsequent input data is processed - this method
     * should be invoked immediately prior to input data being processed.
     * </p>
     *
     * @param len the length of the input.
     * @return the space required to accommodate a call to processBytes
     * with len bytes of input.
     */
    public int getUpdateOutputSize(int len) {
        return aeadCiph.getUpdateOutputSize(len);
    }

    /**
     * return the size of the output buffer required for a processBytes plus a
     * doFinal with an input of len bytes.
     * <p>
     * The returned size may be dependent on the initialisation of this cipher
     * and may not be accurate once subsequent input data is processed - this method
     * should be invoked immediately prior to a call to final processing of input data
     * and a call to {@link #doFinal(byte[], int)}.
     * </p>
     * @param len the length of the input.
     * @return the space required to accommodate a call to processBytes and doFinal
     * with len bytes of input.
     */
    public int getOutputSize(int len) {
        return aeadCiph.getOutputSize(len);
    }

    /**
     * Reset the cipher. After resetting the cipher is in the same state
     * as it was after the last init (if there was one).
     */
    public void reset() {
        aeadCiph.reset();
    }

    //endregion IAeadCipher interface


    /**
     * Standard ctor with one argument needed for proper initialization to set {@link AeadCipher}
     * @param cparams {@link CryptParams}
     */
    public AeadCipher(CryptParams cparams) {

        CipherParameters ciphParams = cparams.setCipherParameters(true);

        if (cparams.aeadCipher == AeadCipherEnum.AesGcm ||
                cparams.cipher == CipherEnum.AesGcm)  {

            ciphParams = cparams.setKeyIvLen(32, 16, true);
            blockCiph = new AESEngine();
            aeadCiph = new GCMBlockCipher(blockCiph);
        }
        else if (cparams.aeadCipher == AeadCipherEnum.Ascon ||
                     cparams.cipher == CipherEnum.Ascon)  {

            ciphParams = cparams.setKeyIvLen(16, 16, true);
            aeadCiph = new AsconEngine(AsconEngine.AsconParameters.ascon128a);
        }
        else if (cparams.aeadCipher == AeadCipherEnum.AsconAead128 ||
                     cparams.cipher == CipherEnum.AsconAead128)  {

            ciphParams = cparams.setKeyIvLen(16, 16, true);
            aeadCiph = new AsconAEAD128();
        }
        else if (cparams.aeadCipher == AeadCipherEnum.ChachaPoly ||
                  cparams.cipher == CipherEnum.ChachaPoly) {

             ciphParams = cparams.setKeyIvLen(32, 32, true);
             aeadCiph = new ChaCha20Poly1305();
        }
        else if (cparams.aeadCipher == AeadCipherEnum.AesCcm ||
                     cparams.cipher == CipherEnum.AesCcm) {

             ciphParams = cparams.setKeyIvLen(32, 16, true);
             blockCiph = new AESEngine();
             aeadCiph = new CCMBlockCipher(blockCiph);
        } else {
            IllegalArgumentException argEx = new IllegalArgumentException("cparams.cipher");
            DbgWriter.msgInfoEx("CipherEnum " + cparams.aeadCipher + "isn't an AEAD Cipher", argEx, false);
            throw argEx;
        }

        keyParameter = (KeyParameter) ciphParams;
        setAllParams(ciphParams);
    }

    /**
     * ctor that automatically initializes Cipher Engine for encryption / dectyption with params
     * @param cryptParameters {@link CryptParams}
     * @param forEncryption {@link boolean} true for encryption, false for decryption, default to true
     */
    public AeadCipher(CryptParams cryptParameters, boolean forEncryption)  {
        this(cryptParameters);
        init(forEncryption, cryptParameters.cipherParameters);
    }

    public void setAllParams(CipherParameters cipherParameters) {
        associatedText = Constants.GCM_MAC_BYTES;
        nonce = new byte[getIvSize()];
        System.arraycopy(Constants.CCM_MAC_BYTES, 0, nonce, 0, getIvSize());
        keyParameter = new KeyParameter(((KeyParameter) cipherParameters).getKey());
        aeadParams = new AEADParameters(keyParameter, getMacSize(), nonce, associatedText);
    }


    /**
     * Encrypt encrypts a byte[]
     * @param plainData {@link byte[]}
     * @return {@link byte[]} encrypted cipher data
     */
    public byte[] encrypt(byte[] plainData) {
        int outputSize = aeadCiph.getOutputSize(plainData.length);
        byte[] cipherData = new byte[outputSize];
        result = aeadCiph.processBytes(plainData, 0, plainData.length, cipherData, 0);
        try {
            aeadCiph.doFinal(cipherData, result);
        } catch (Exception finalEx) {
            DbgWriter.msgInfoEx("Exception in encrypt AeadCipher " + aeadCiph.getAlgorithmName() + " on doFinal(...)", finalEx, false);
        }
        return cipherData;
    }

    /**
     * decrypts encryted cipher data
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return {@link byte[]} deccrypted data
     */
    public  byte[] decrypt(byte[] cipherData)  {
        int outputSize = aeadCiph.getOutputSize(cipherData.length);
        byte[] plainData = new byte[outputSize];
        int result = aeadCiph.processBytes(cipherData, 0, cipherData.length, plainData, 0);
        try {
            aeadCiph.doFinal(plainData, result);
        } catch (Exception finalEx) {
            DbgWriter.msgInfoEx("Exception in decrypt AeadCipher " + aeadCiph.getAlgorithmName() + " on doFinal(...)", finalEx, false);
        }
        return plainData;
    }


}
