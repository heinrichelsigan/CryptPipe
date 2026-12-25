/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher.aead;

import eu.cqrxs.util.Constants;
import eu.cqrxs.util.StringComparer;
import eu.cqrxs.crypt.cipher.*;

import javax.crypto.Cipher;
import java.io.Serializable;
import java.lang.String;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Comparator;
import java.util.Collections;
import java.util.Set;


/**
 * AeadCipherEnum represents the enumerator for all aead cipher algorithms
 */
public enum AeadCipherEnum  {
   
	// AEADCipher
    AesCcm (0x40),
    AesGcm (0x41),
    Ascon (0x42),
	AsconAead128 (0x43),
    ChachaPoly (0x44)
	// Ff3_1Fpe (0x45) 
    ;

    /**
     * NOTE: Enum constructor must have private or package scope. You can not use the public access modifier.
     */
    AeadCipherEnum(int value) {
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
     * getCipherChar gets a character for each Cipher Algorithm, that is used here
     * "$02456789AaBbCcDdEefFGgHhIiJjLlMNnPRrSsTtUVvWwXxZ"
     * "$02456789AaBbCcDdEefFGgHhIiJjKkLlMNnOoPRrSsTtUVvWwXxYyZz"
     * @return upper letter char
     */
    public char getCipherChar() {
        int xvalue = this.getValue();
        AeadCipherEnum cipher = getEnum(xvalue);
        switch (cipher) {
            
            case AesCcm:        return 'M';
            case AesGcm:        return 'G';
            case Ascon:         return 'n';
			case AsconAead128:  return 'Y';
            case ChachaPoly:    return 'P';
			//  case Ff3_1Fpe:      return 'y';
          
            default:
                break;            // AesCcm
        }
        return 'M';    // AesCcm
    }

    /**
     * fromString
     * @param algo cipher algorithm
     * @return {@link AeadCipherEnum}
     */
    public static AeadCipherEnum fromString(String algo) {
        String alg = (algo != null && algo.length() > 0) ? algo : "AesCcm";
        AeadCipherEnum cEnum = AeadCipherEnum.AesCcm;
        try {
            cEnum = AeadCipherEnum.valueOf(AeadCipherEnum.class, alg);
        } catch (Exception exEnum) {
            cEnum = AeadCipherEnum.AesCcm;
        }
        return cEnum;
    }


    /**
     * getChar
     * @return (by default upper case) letter of char
     */
    public char getChar() {
        return getCipherChar();
    }


    /**
     * getCipherEnums
     * @return Set{AeadCipherEnum}
     */
    public static Set<AeadCipherEnum> getCipherEnums() {
        Set<AeadCipherEnum> allElementsInCipherEnum = EnumSet.allOf(AeadCipherEnum.class);
        // allElementsInCipherEnum.stream().sorted().collect(Collectors.toList());
        return allElementsInCipherEnum;
    }


    /**
     * getName
     * @return name of enum
     */
    public String getName() {
        int xvalue = this.getValue();
        AeadCipherEnum cipher = getEnum(xvalue);
        return cipher.toString();
    }


    /**
     * getNames
     * @return all AeadCipherEnum names
     */
    public static String[] getNames() {
        int cnt = 0;
        List<String> cnames = new ArrayList<String>();
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            cnames.add(cipherEnum.getName());
            cnt++;
        }
        StringComparer comparer = new StringComparer();
        Collections.sort(cnames, comparer);

        return cnames.toArray(new String[cnt]);
    }

    /***
     * getByteCipherDict()
     * @return a HashMap Map<byte,CipherEnum>
     */
    public static HashMap<Byte, AeadCipherEnum> getByteCipherDict() {

        HashMap<Byte, AeadCipherEnum> map = new HashMap<Byte, AeadCipherEnum>();
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            Byte b = Byte.valueOf(((byte) (cipherEnum.getByteValue() % getNames().length)));
            map.put(b, cipherEnum);
        }
        return map;
    }


    /***
     * parsePipeText parses a ;, concatenated string into it's parts and converts
     * substrings to AeadCipherEnum
     * @param pipeText concatenated pipe text
     * @return an arreay of AeadCipherEnum
     */
    public static AeadCipherEnum[] parsePipeText(String pipeText) {
        AeadCipherEnum cipher = AeadCipherEnum.AesCcm;
        List<AeadCipherEnum> cipherList = new ArrayList<AeadCipherEnum>();
        pipeText = (pipeText == null) ? "" : pipeText;

        int pipeCnt = 0;
        String[] algos = pipeText.split(Constants.COOL_CRYPT_SPLIT);
        for (String algo : algos) {
            cipher = AeadCipherEnum.fromString(algo);
            cipherList.add(cipher);
            if ((++pipeCnt) >= 8)
                break;
        }

        AeadCipherEnum[] cipherEnums = new AeadCipherEnum[cipherList.size()];
        for (int ci = 0; ci < cipherList.size(); ci++) {
            cipherEnums[ci] = cipherList.get(ci);
        }
        return cipherEnums;
    }

    /**
     * getEnum
     * @param ch column character
     * @return the enum {@link AeadCipherEnum}
     */
    public static AeadCipherEnum getEnum(char ch) {
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            if (cipherEnum.getChar() == ch)
                return cipherEnum;
        }
        return AeadCipherEnum.AesCcm;
    }

    /**
     * getEnum
     * @param ciphername {@link String} of cipher enum
     * @return {@link AeadCipherEnum}
     */
    public static AeadCipherEnum getEnum(String ciphername) {
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            if (cipherEnum.getName() == ciphername)
                return cipherEnum;
        }
        return AeadCipherEnum.AesCcm;
    }


    public static AeadCipherEnum getAeadCipherEnum(String ciphername) {
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            if (cipherEnum.getName() == ciphername)
                return cipherEnum;
        }
        return AeadCipherEnum.AesCcm;
    }

    /**
     * getCipherEnum
     * @param cvalue byte value
     * @return the enum {@link AeadCipherEnum}
     */
    public static AeadCipherEnum getEnum(int cvalue) {
        for (AeadCipherEnum cipherEnum : AeadCipherEnum.values()) {
            if (cipherEnum.getByteValue() == cvalue)
                return cipherEnum;
        }
        return AeadCipherEnum.AesCcm;
    }



}

