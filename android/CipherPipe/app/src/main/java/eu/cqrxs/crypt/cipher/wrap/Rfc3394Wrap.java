package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.AESWrapPadEngine;
import org.bouncycastle.crypto.engines.RFC3394WrapEngine;
import org.bouncycastle.crypto.engines.SkipjackEngine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 * Rfc3394Wrap uses {@link RFC3394WrapEngine}
 */
public class Rfc3394Wrap {


    /**
     * wraps unwrapped data to wrapped
     * @param parameters {@link CipherParameters}
     * @param unwrapped {@link byte[]}
     * @return {@link byte[]} wrapped data
     */
    public static byte[] wrap(CipherParameters parameters, byte[] unwrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        int restLen = (8 - (unwrapped.length % 8));
        if (restLen > 0)
        {
            byte[] restBytes = new byte[restLen];
            unwrapped = CryptHelper.tarBytes(unwrapped, CryptHelper.fillWithZeros(restBytes, restLen));
        }

        BlockCipher symmetricBlockCipher = new SkipjackEngine();
        RFC3394WrapEngine wrapEngine = new RFC3394WrapEngine(symmetricBlockCipher);
        wrapEngine.init(true, paramS.cipherParameters);

        return wrapEngine.wrap(unwrapped, 0, unwrapped.length);
    }

    /**
     * unwraps wrapped data to unwrapped
     * @param parameters {@link CipherParameters}
     * @param wrapped {@link byte[]}
     * @return {@link byte[]} unwrapped data
     */
    public static byte[] unwrap(CipherParameters parameters, byte[] wrapped) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher symmetricBlockCipher = new SkipjackEngine();
        RFC3394WrapEngine wrapEngine = new RFC3394WrapEngine(symmetricBlockCipher);
        wrapEngine.init(false, paramS.cipherParameters);

        byte[] unwrapped = new byte[0];

        try {
            unwrapped = wrapEngine.unwrap(wrapped, 0, wrapped.length);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        // TODO: TrimNulls
        return EnDeCodeHelper.getBytesTrimNulls(unwrapped);
    }

}
