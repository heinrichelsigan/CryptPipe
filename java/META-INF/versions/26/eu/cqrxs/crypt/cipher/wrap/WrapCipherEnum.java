/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.crypt.cipher.wrap;

import eu.cqrxs.util.Constants;
import eu.cqrxs.util.StringComparer;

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
 * WrapCipherEnum represents the enumerator for all aead cipher algorithms
 */
public enum WrapCipherEnum  {
   	
	// WrapCipher
    AesWrapPad (0x60),
    Des3Wrap (0x61),
    SeedWrap (0x62),
    Rfc3394Wrap (0x63),	
    CamelliaWrap (0x64),
    AriaWrapPad (0x65),
    DstuWrap (0x66),
    RC2Wrap (0x67),
	Rfc3211Wrap (0x68),
	Rfc5649Wrap (0x69),
    ;

    /**
     * NOTE: Enum constructor must have private or package scope. You can not use the public access modifier.
     */
    WrapCipherEnum(int value) {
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
        WrapCipherEnum cipher = getCipherEnum(xvalue);
        switch (cipher) {
                        
            case AesWrapPad:    return 'p';
            case Des3Wrap:      return 'w';
            case SeedWrap:      return 'W';
            case Rfc3394Wrap:   return 'u';
            case CamelliaWrap:  return 'K';
            case AriaWrapPad:   return 'k';
            case DstuWrap:      return 'O';
            case RC2Wrap:       return 'o';

			case Rfc3211Wrap: 	return 'x';
			case Rfc5649Wrap: 	return 'X';
                        
          
            default:
                break;            // AesWrapPad
        }
        return 'p';    // AesWrapPad
    }

    /**
     * fromString
     * @param algo cipher algorithm
     * @return {@link WrapCipherEnum}
     */
    public static WrapCipherEnum fromString(String algo) {
        String alg = (algo != null && algo.length() > 0) ? algo : "AesWrapPad";
        WrapCipherEnum cEnum = WrapCipherEnum.AesWrapPad;
        try {
            cEnum = WrapCipherEnum.valueOf(WrapCipherEnum.class, alg);
        } catch (Exception exEnum) {
            cEnum = WrapCipherEnum.AesWrapPad;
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
     * @return Set{WrapCipherEnum}
     */
    public static Set<WrapCipherEnum> getCipherEnums() {
        Set<WrapCipherEnum> allElementsInCipherEnum = EnumSet.allOf(WrapCipherEnum.class);
        // allElementsInCipherEnum.stream().sorted().collect(Collectors.toList());
        return allElementsInCipherEnum;
    }


    /**
     * getName
     * @return name of enum
     */
    public String getName() {
        int xvalue = this.getValue();
        WrapCipherEnum cipher = getCipherEnum(xvalue);
        return cipher.toString();
    }


    /**
     * getNames
     * @return all WrapCipherEnum names
     */
    public static String[] getNames() {
        int cnt = 0;
        List<String> cnames = new ArrayList<String>();
        for (WrapCipherEnum cipherEnum : WrapCipherEnum.values()) {
            cnames.add(cipherEnum.getName());
            cnt++;
        }
        StringComparer comparer = new StringComparer();
        Collections.sort(cnames, comparer);

        return cnames.toArray(new String[cnt]);
    }

    /***
     * getByteCipherDict()
     * @return a HashMap Map<byte,WrapCipherEnum>
     */
    public static HashMap<Byte, WrapCipherEnum> getByteCipherDict() {

        HashMap<Byte, WrapCipherEnum> map = new HashMap<Byte, WrapCipherEnum>();
        for (WrapCipherEnum cipherEnum : WrapCipherEnum.values()) {
			Byte b = Byte.valueOf(((byte) (cipherEnum.getByteValue()% 10)));
            map.put(b, cipherEnum);
        }
        return map;
    }


    /***
     * parsePipeText parses a ;, concatenated string into it's parts and converts
     * substrings to WrapCipherEnum
     * @param pipeText concatenated pipe text
     * @return an arreay of WrapCipherEnum
     */
    public static WrapCipherEnum[] parsePipeText(String pipeText) {
        WrapCipherEnum cipher = WrapCipherEnum.AesWrapPad;
        List<WrapCipherEnum> cipherList = new ArrayList<WrapCipherEnum>();
        pipeText = (pipeText == null) ? "" : pipeText;

        int pipeCnt = 0;
        String[] algos = pipeText.split(Constants.COOL_CRYPT_SPLIT);
        for (String algo : algos) {
            cipher = WrapCipherEnum.fromString(algo);
            cipherList.add(cipher);
            if ((++pipeCnt) >= 8)
                break;
        }

        WrapCipherEnum[] cipherEnums = new WrapCipherEnum[cipherList.size()];
        for (int ci = 0; ci < cipherList.size(); ci++) {
            cipherEnums[ci] = cipherList.get(ci);
        }
        return cipherEnums;
    }

    /**
     * getEnum
     * @param ch column character
     * @return the enum {@link WrapCipherEnum}
     */
    public static WrapCipherEnum getEnum(char ch) {
        for (WrapCipherEnum cipherEnum : WrapCipherEnum.values()) {
            if (cipherEnum.getChar() == ch)
                return cipherEnum;
        }
        return WrapCipherEnum.AesWrapPad;
    }

    /**
     * getEnum
     * @param ciphername {@link String} of cipher enum
     * @return {@link WrapCipherEnum}
     */
    public static WrapCipherEnum getEnum(String ciphername) {
        for (WrapCipherEnum cipherEnum : WrapCipherEnum.values()) {
            if (cipherEnum.getName() == ciphername)
                return cipherEnum;
        }
        return WrapCipherEnum.AesWrapPad;
    }

    /**
     * getCipherEnum
     * @param cvalue byte value
     * @return the enum {@link WrapCipherEnum}
     */
    public static WrapCipherEnum getCipherEnum(int cvalue) {
        for (WrapCipherEnum cipherEnum : WrapCipherEnum.values()) {
            if (cipherEnum.getByteValue() == cvalue)
                return cipherEnum;
        }
        return WrapCipherEnum.AesWrapPad;
    }



}

