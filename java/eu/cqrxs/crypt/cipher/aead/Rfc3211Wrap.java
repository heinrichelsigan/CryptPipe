package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.crypto.engines.RFC3394WrapEngine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 * Rfc3211Wrap
 */
public class Rfc3211Wrap {


    /**
     * wrapRfc3211
     * @param parameters {@link CipherParameters}
     * @param unwrappedData [@link byte[]}
     * @return {@link byte[}] wrapped data
     */
    public static byte[] wrapRfc3211(CipherParameters parameters, byte[] unwrappedData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        int restLen = (8 - (unwrappedData.length % 8));
        if (restLen > 0)
        {
            byte[] restBytes = new byte[restLen];
            unwrappedData = CryptHelper.tarBytes(unwrappedData, CryptHelper.fillWithZeros(restBytes, restLen));
        }

        BlockCipher symmetricBlockCipher = new AESEngine();
        RFC3211WrapEngine wrapEngine = new RFC3211WrapEngine(symmetricBlockCipher);
        wrapEngine.init(true, paramS.cipherParameters);

        return wrapEngine.wrap(unwrappedData, 0, unwrappedData.length);
    }

    /**
     * unwrapRfc3211
     * @param parameters {@link CipherParameters}
     * @param wrappedData {@link byte[}]
     * @return {@link byte[}] unwrapped data
     */
    public static byte[] unwrapRfc3211(CipherParameters parameters, byte[] wrappedData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        BlockCipher symmetricBlockCipher = new AESEngine();
        RFC3211WrapEngine wrapEngine = new RFC3211WrapEngine(symmetricBlockCipher);
        wrapEngine.init(false, paramS.cipherParameters);

        byte[] plainBytes = new byte[0];

        try {
            plainBytes = wrapEngine.unwrap(wrappedData, 0, wrappedData.length);
        } catch (InvalidCipherTextException e) {
            throw new RuntimeException(e);
        }

        // TODO: TrimNulls
        return EnDeCodeHelper.getBytesTrimNulls(plainBytes);
    }

}

