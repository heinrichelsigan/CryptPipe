/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher;

import eu.cqrxs.util.Constants;
import eu.cqrxs.util.StringComparer;

import java.util.*;


/**
 * CipherEnum represents the enumerator for all cipher algorithms
 * implements Serializable
 */
public enum CipherTypeEnum {
    None(0x0),
    BlockCipher(0x1),
    StreamCipher(0x2),
    AeadCipher(0x4),
    WrapCipher(0x8)
    ;

    /**
     * NOTE: Enum constructor must have private or package scope. You can not use the public access modifier.
     */
    CipherTypeEnum(int value) {
        this.value = value;
    }

    private final int value;

    /**
     * getValue
     * @return (@link int) value
     */
    public int getValue() {
        return value;
    }

    /**
     * getByteValue
     * @return value casted as {@link byte}
     */
    public byte getByteValue() {
        return ((byte) value);
    }

    /**
     * getCiphers
     * @param cipherTypes {@link CipherTypeEnum[]}
     * @return {@link CipherEnum[]}
     */
    public static CipherEnum[] getCiphers(CipherTypeEnum[] cipherTypes){

        List<CipherEnum> cipherList = new ArrayList<CipherEnum>();
        for (CipherEnum cipher :  CipherEnum.values()) {
            for (CipherTypeEnum cType : cipherTypes) {
                if (cType == CipherTypeEnum.BlockCipher && CryptHelper.isSymmBlockCipher(cipher))
                    cipherList.add(cipher);
                else if (cType == CipherTypeEnum.StreamCipher && CryptHelper.isStreamCipher(cipher))
                    cipherList.add(cipher);
                else if (cType == CipherTypeEnum.AeadCipher && CryptHelper.isAeadCipher(cipher))
                    cipherList.add(cipher);
                else if (cType == CipherTypeEnum.WrapCipher && CryptHelper.isWrapCipher(cipher))
                    cipherList.add(cipher);
            }
        }

        int cnt = cipherList.size();
        return cipherList.toArray(new CipherEnum[cnt]);
    }


    /**
     * getCipherTypes
     * @param b byteMask
     * @return {@link  CipherTypeEnum[]}
     */
    public static CipherTypeEnum[] getCipherTypes(byte b) {

        List<CipherTypeEnum> cipherTypeList = new ArrayList<CipherTypeEnum>();
        b %= 16;
        if (b % 2 == 1)  cipherTypeList.add(CipherTypeEnum.BlockCipher);
        if (b % 4 >= 2)  cipherTypeList.add(CipherTypeEnum.StreamCipher);
        if (b % 8 >= 4)  cipherTypeList.add(CipherTypeEnum.AeadCipher);
        if (b     >= 8)  cipherTypeList.add(CipherTypeEnum.WrapCipher);

        int cnt = cipherTypeList.size();
        return cipherTypeList.toArray(new CipherTypeEnum[cnt]);
    }


    /**
     * getCipherEnums
     * @return Set{CipherEnum}
     */
    public static Set<CipherTypeEnum> getCipherEnums() {
        Set<CipherTypeEnum> allElementsInCipherEnum = EnumSet.allOf(CipherTypeEnum.class);
        // allElementsInCipherEnum.stream().sorted().collect(Collectors.toList());
        return allElementsInCipherEnum;
    }


    /**
     * getName
     * @return name of enum
     */
    public String getName() {
        int xvalue = this.getValue();
        CipherTypeEnum cipher = getCipherEnum(xvalue);
        return cipher.toString();
    }


    /**
     * getNames
     * @return all CipherEnum names
     */
    public static String[] getNames() {
        int cnt = 0;
        List<String> cnames = new ArrayList<String>();
        for (CipherTypeEnum cipherEnum : CipherTypeEnum.values()) {
            cnames.add(cipherEnum.getName());
            cnt++;
        }
        StringComparer comparer = new StringComparer();
        Collections.sort(cnames, comparer);

        return cnames.toArray(new String[cnt]);
    }

    /**
     * getEnum
     * @param cipherTypeName {@link String} of cipher type
     * @return {@link CipherTypeEnum}
     */
    public static CipherTypeEnum getEnum(String cipherTypeName) {
        for (CipherTypeEnum cipherTypeEnum : CipherTypeEnum.values()) {
            if (cipherTypeEnum.getName() == cipherTypeName)
                return cipherTypeEnum;
        }
        return CipherTypeEnum.BlockCipher;
    }

    /**
     * getCipherEnum
     * @param cvalue byte value
     * @return the enum {@link CipherTypeEnum}
     */
    public static CipherTypeEnum getCipherEnum(int cvalue) {
        for (CipherTypeEnum cipherTypeEnum : CipherTypeEnum.values()) {
            if (cipherTypeEnum.getByteValue() == cvalue)
                return cipherTypeEnum;
        }
        return CipherTypeEnum.BlockCipher;
    }



}

