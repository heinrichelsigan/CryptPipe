package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.ARIAWrapPadEngine;

/**
 * AesWrapPad uses {@link ARIAWrapPadEngine}
 */
public class AriaWrapPad {


    /**
     * wraps unwrapped data to wrapped
     * @param parameters {@link CipherParameters}
     * @param unwrapped {@link byte[]}
     * @return {@link byte[]} wrapped data
     */
    public static byte[] wrap(CipherParameters parameters, byte[] unwrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        ARIAWrapPadEngine wrapEngine = new ARIAWrapPadEngine();
        wrapEngine.init(true, paramS.cipherParameters);

        byte[] wrapped = wrapEngine.wrap(unwrapped, 0, unwrapped.length);
        return wrapped;
    }

    /**
     * unwraps wrapped data to unwrapped
     * @param parameters {@link CipherParameters}
     * @param wrapped {@link byte[]}
     * @return {@link byte[]} unwrapped data
     */
    public static byte[] unwrap(CipherParameters parameters, byte[] wrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        ARIAWrapPadEngine wrapEngine = new ARIAWrapPadEngine();
        wrapEngine.init(false, paramS.cipherParameters);

        byte[] unwrapped = new byte[0];

        try {
            unwrapped = wrapEngine.unwrap(wrapped, 0, wrapped.length);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        // TODO: TrimNulls
        return unwrapped;
    }

}

