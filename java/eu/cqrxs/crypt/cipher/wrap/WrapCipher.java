package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.crypt.cipher.CipherEnum;
import org.bouncycastle.crypto.CipherParameters;


/**
 * re routes encrypt / decrypt to several wrap chipher classes
 */
public class WrapCipher {

    /**
     * encrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param plainData {@link byte[]} data to encrypt
     * @return {@link byte[]} encrypted data
     */
    public static byte[] encrypt(CipherEnum cipher, CipherParameters parameters, byte[] plainData)  {

        if (cipher == CipherEnum.AesWrapPad)
            return AesWrapPad.wrap(parameters, plainData);
        if (cipher == CipherEnum.AriaWrapPad)
            return AriaWrapPad.wrap(parameters, plainData);
        if (cipher == CipherEnum.CamelliaWrap)
            return CamelliaWrap.wrap(parameters, plainData);
        if (cipher == CipherEnum.Des3Wrap)
            return Des3Wrap.wrap(parameters, plainData);
        if (cipher == CipherEnum.DstuWrap)
            return DstuWrap.wrap(parameters, plainData);
        if (cipher == CipherEnum.RC2Wrap)
            return RC2Wrap.wrap(parameters, plainData);
        if (cipher == CipherEnum.Rfc3394Wrap)
            return Rfc3394Wrap.wrap(parameters, plainData);
        if (cipher == CipherEnum.SeedWrap)
            return SeedWrap.wrap(parameters, plainData);

        throw new RuntimeException("Unsupported wrap cipher: " + cipher.toString());
    }


    /**
     * decrypt
     * @param cipher {@link CipherEnum} cipher typüe
     * @param parameters {@link CipherParameters}
     * @param cipherData {@link byte[]} encrypted cipher data
     * @return plain data {@link byte[]} decrypted data
     */
    public static byte[] decrypt(CipherEnum cipher, CipherParameters parameters, byte[] cipherData) {

        if (cipher == CipherEnum.AesWrapPad)
            return AesWrapPad.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.AriaWrapPad)
            return AriaWrapPad.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.CamelliaWrap)
            return CamelliaWrap.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.Des3Wrap)
            return Des3Wrap.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.DstuWrap)
            return DstuWrap.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.RC2Wrap)
            return RC2Wrap.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.Rfc3394Wrap)
            return Rfc3394Wrap.unwrap(parameters, cipherData);
        if (cipher == CipherEnum.SeedWrap)
            return SeedWrap.unwrap(parameters, cipherData);

        throw new RuntimeException("Unsupported wrap cipher: " + cipher.toString());

    }

}
