package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.crypt.cipher.CryptHelper;
import eu.cqrxs.crypt.cipher.CryptParams;
import eu.cqrxs.crypt.cipher.ParamStruct;
import org.bouncycastle.crypto.*;
import org.bouncycastle.cms.*;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.ChaChaEngine;
import org.bouncycastle.crypto.fpe.FPEFF3_1Engine;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.params.FPEParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.util.BasicAlphabetMapper;

import java.nio.charset.StandardCharsets;


/**
 * 	ff3_1FPE Encrypt / Decrypt functions
 */
public class FF3_1_FPE {

    final static String CQR_TWEAK = "cqrxseu";

    //region en-/decrypt

    /**
     * ff3_1FPEEncrypt
     * @param parameters {@link CipherParameters}
     * @param alphabet
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static char[] ff3_1FPEEncrypt(CipherParameters parameters, char[] alphabet, char[] plainData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);
        // Create a mapper from our alphabet to indexs
        AlphabetMapper alphabetMapper = new BasicAlphabetMapper(alphabet);
        // get tweak from IV
        // byte[] tweak = (paramS.ivBytes.length == 0) ? CQR_TWEAK.getBytes(StandardCharsets.UTF_8) : CryptHelper.stretchCutToLength(paramS.ivBytes, 7);
        byte[] tweak = CQR_TWEAK.getBytes(StandardCharsets.UTF_8);

        // Create FpeParameter object
        FPEParameters fpeKeyParam = new FPEParameters(paramS.keyParameter, alphabetMapper.getRadix(), tweak);
        BlockCipher cipher = new AESEngine();
        FPEFF3_1Engine cipherMode = new FPEFF3_1Engine(cipher);
        cipherMode.init(true, fpeKeyParam);

        byte[] cipherTextData = new byte[plainData.length];
        byte[] convertedPlainTextData = alphabetMapper.convertToIndexes(plainData);

        int result = cipherMode.processBlock(convertedPlainTextData, 0,
                convertedPlainTextData.length, cipherTextData, 0);
        char[] convertedCipherTextData = alphabetMapper.convertToChars(cipherTextData);

        return convertedCipherTextData;
    }

    /**
     * ff3_1FPEDecrypt
     * @param parameters {@link CipherParameters}
     * @param alphabet
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static char[] ff3_1FPEDecrypt(CipherParameters parameters, char[] alphabet, char[] cipherData) {

        ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);

        AlphabetMapper alphabetMapper = new BasicAlphabetMapper(alphabet);
        // byte[] tweak = (paramS.ivBytes.length == 0) ? CQR_TWEAK.getBytes(StandardCharsets.UTF_8)  : CryptHelper.stretchCutToLength(paramS.ivBytes, 7);
        byte[] tweak = CQR_TWEAK.getBytes(StandardCharsets.UTF_8);

        FPEParameters fpeKeyParam = new FPEParameters(paramS.keyParameter, alphabetMapper.getRadix(), tweak);
        BlockCipher cipher = new AESEngine();
        FPEFF3_1Engine cipherMode = new FPEFF3_1Engine(cipher);
        cipherMode.init(false, fpeKeyParam);

        byte[] plainTextData = new byte[cipherData.length];
        byte[] convertedCipherTextData = alphabetMapper.convertToIndexes(cipherData);

        int result = cipherMode.processBlock(convertedCipherTextData, 0,
                convertedCipherTextData.length, plainTextData, 0);
        char[] convertedPlainTextData = alphabetMapper.convertToChars(plainTextData);

        return convertedPlainTextData;
    }

    //endregion en-/decrypt

}
