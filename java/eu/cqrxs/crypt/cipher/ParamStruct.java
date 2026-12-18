/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher;

import eu.cqrxs.crypt.cipher.CipherEnum;
import eu.cqrxs.crypt.cipher.CipherMode2;
import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.ParamStruct;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

import java.nio.charset.StandardCharsets;


/**
 * ParamStruct
 */
@SuppressWarnings("deprecation")
public class ParamStruct {

    public byte[] keyBytes = new byte[32];
    public byte[] ivBytes = new byte[32];
    public KeyParameter keyParameter;
    public ParametersWithIV keyIvParameter;
    public CipherParameters cipherParameters;


    /**
     * CryptParams(CipherEnum cparameter less default constructor
     */
    public ParamStruct() {
        keyBytes = new byte[0];
        ivBytes = new byte[0];
        keyParameter = null;
        keyIvParameter = null;
        cipherParameters = null;
    }

    public ParamStruct(byte[] keyed)  {

        super();
        keyBytes = keyed;
        keyParameter = new KeyParameter(keyBytes);
        cipherParameters = keyParameter;
    }

    public ParamStruct(byte[] keyed, byte[] hashed)  {

        super();
        keyBytes = keyed;
        ivBytes = hashed;
        keyParameter = new KeyParameter(keyBytes);
        cipherParameters = keyParameter;
        if (ivBytes != null && ivBytes.length > 0)
        {
            keyIvParameter = new ParametersWithIV(keyParameter, ivBytes);
            cipherParameters = keyIvParameter;
        }

    }


    public ParamStruct(byte[] keyed, int keyLen, byte[] hashed, int ivLen) {

        super();
        keyBytes = keyed;
        if (keyLen > 0 && keyLen < keyBytes.length)
            keyBytes = CryptHelper.stretchCutToLength(keyed, keyLen);
        ivBytes = hashed;
        if (ivLen > 0 && ivLen < ivBytes.length)
            ivBytes = CryptHelper.stretchCutToLength(hashed, ivLen);

        keyParameter = new KeyParameter(keyBytes);
        cipherParameters = keyParameter;
        if (ivBytes != null && ivBytes.length > 0)
        {
            keyIvParameter = new ParametersWithIV(keyParameter, ivBytes);
            cipherParameters = keyIvParameter;
        }

    }




}
