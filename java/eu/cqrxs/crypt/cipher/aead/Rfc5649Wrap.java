package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.ParamStruct;
import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.RFC3394WrapEngine;
import org.bouncycastle.crypto.engines.RFC5649WrapEngine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 * Rfc5649Wrap
 */
public class Rfc5649Wrap {

    /**
     * wrapRfc5649
     * @param parameters {@link CipherParameters}
     * @param unwrappedData [@link byte[]}
     * @return {@link byte[}] wrapped data
     */
    public static byte[] wrapRfc5649(CipherParameters parameters, byte[] unwrappedData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 4);

        int restLen = (8 - (unwrappedData.length % 8));
        if (restLen > 0)
        {
            byte[] restBytes = new byte[restLen];
            unwrappedData = CryptHelper.tarBytes(unwrappedData, CryptHelper.fillWithZeros(restBytes, restLen));
        }

        BlockCipher symmetricBlockCipher = new AESEngine();
        RFC5649WrapEngine wrapEngine = new RFC5649WrapEngine(symmetricBlockCipher);
        wrapEngine.init(true, paramS.cipherParameters);

        return wrapEngine.wrap(unwrappedData, 0, unwrappedData.length);
    }

    /**
     * unwrapRfc5649
     * @param parameters {@link CipherParameters}
     * @param wrappedData {@link byte[}]
     * @return {@link byte[}] unwrapped data
     */
    public static byte[] unwrapRfc5649(CipherParameters parameters, byte[] wrappedData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters, 0, 4);

        BlockCipher symmetricBlockCipher = new AESEngine();
        RFC5649WrapEngine wrapEngine = new RFC5649WrapEngine(symmetricBlockCipher);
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

