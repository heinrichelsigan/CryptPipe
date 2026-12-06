package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.SEEDWrapEngine;

/**
 * SeedWrap uses {@link SEEDWrapEngine}
 */
public class SeedWrap {

    /**
     * wraps unwrapped data to wrapped
     * @param parameters {@link CipherParameters}
     * @param unwrapped {@link byte[]}
     * @return {@link byte[]}wrapped data
     */
    public static byte[] wrap(CipherParameters parameters, byte[] unwrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 8);

        int restLen = (8 - (unwrapped.length % 8));
        if (restLen > 0) {
            byte[] restBytes = new byte[restLen];
            unwrapped = CryptHelper.tarBytes(unwrapped, CryptHelper.fillWithZeros(restBytes, restLen));
        }

        BlockCipher symmetricBlockCipher = new DESedeEngine();
        SEEDWrapEngine wrapEngine = new SEEDWrapEngine();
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

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 8);

        BlockCipher symmetricBlockCipher = new DESedeEngine();
        SEEDWrapEngine wrapEngine = new SEEDWrapEngine();
        wrapEngine.init(false, paramS.cipherParameters);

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

