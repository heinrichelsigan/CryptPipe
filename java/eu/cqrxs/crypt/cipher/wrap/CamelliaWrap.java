package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.CamelliaWrapEngine;
import org.bouncycastle.crypto.engines.CryptoProWrapEngine;

/**
 * CryptoWrap uses {@link CamelliaWrapEngine}
 */
public class CamelliaWrap {

    /**
     * wraps unwrapped data to wrapped
     * @param parameters {@link CipherParameters}
     * @param unwrapped {@link byte[]}
     * @return {@link byte[]} wrapped data
     */
    public static byte[] wrap(CipherParameters parameters, byte[] unwrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 8);

        int restlen =  (8 - (unwrapped.length % 8));
        int fullLen = unwrapped.length + restlen;
        byte[] fullBytes = new byte[fullLen];
        fullBytes = (restlen > 0) ? CryptHelper.fillWithZeros(unwrapped, fullLen) : unwrapped;

        CamelliaWrapEngine wrapEngine = new CamelliaWrapEngine();
        wrapEngine.init(true, paramS.cipherParameters);

        byte[] wrapped = wrapEngine.wrap(fullBytes, 0, fullBytes.length);
        return wrapped;
    }

    /**
     * unwraps wrapped data to unwrapped
     * @param parameters {@link CipherParameters}
     * @param wrapped {@link byte[]}
     * @return {@link byte[]} unwrapped data
     */
    public static byte[] unwrap(CipherParameters parameters, byte[] wrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 8);

        CamelliaWrapEngine wrapEngine = new CamelliaWrapEngine();
        wrapEngine.init(false, paramS.keyParameter);

        byte[] unwrapped = new byte[0];

        try {
            unwrapped = wrapEngine.unwrap(wrapped, 0, wrapped.length);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        byte[] unwrappedTrimmedNulls = EnDeCodeHelper.getBytesTrimNulls(unwrapped);
        return unwrappedTrimmedNulls;
    }

}

