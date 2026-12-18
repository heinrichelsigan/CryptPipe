using EU.CqrXs.Util;

namespace EU.CqrXs.Crypt.Cipher
{
    
    /// <summary>
    /// Extensions methods for <see cref="CipherEnum"/>
    /// </summary>
    public static class CipherEnumExtensions
    {
        public static readonly string CipherExtensionString = "$02456789AaBbCcDdEefFGgHhIiJjLlMNnPRrSsTtUVvWwXxZ%";

        public static CipherEnum[] GetCipherTypes(bool symmetricOnly = true)
        {
            List<CipherEnum> list = new List<CipherEnum>();
            foreach (string encName in Enum.GetNames(typeof(CipherEnum)))
            {
                CipherEnum cipherAlgo = (CipherEnum)Enum.Parse(typeof(CipherEnum), encName);
                if (symmetricOnly && cipherAlgo != CipherEnum.Rsa)
                    list.Add(cipherAlgo);
            }

            return list.ToArray();
        }

        public static Dictionary<byte, CipherEnum> ByteCipherDict
        {
            get
            {
                Dictionary<byte, CipherEnum> hexCipherDict = new Dictionary<byte, CipherEnum>();
                foreach (CipherEnum cipher in CipherEnumExtensions.GetCipherTypes())
                    hexCipherDict.Add((byte)((int)cipher), cipher);
                return hexCipherDict;
            
            }

        }

        /// <summary>
        /// GetCipherChar extensions method for Enum <see cref="CipherEnum"/>
        /// gets a character for each Cipher Algorithm, that is used here
        /// "$02456789AaBbCcDdEefFGgHhIiJjLlMNnPRrSsTtUVvWwXxXxZz"
        /// </summary>
        /// <param name="cipher">this <see cref="CipherEnum"/> extension</param>
        /// <returns>a <see cref="char"/>, that is a short name for the encryption</returns>
        public static char GetCipherChar(this CipherEnum cipher)
        {
            switch (cipher)
            {
                case CipherEnum.Aes:            return 'A';
                case CipherEnum.AesLight:       return 'L';
                case CipherEnum.Aria:           return 'a';

                case CipherEnum.BlowFish:       return 'b';
                case CipherEnum.Fish2:          return 'f';
                case CipherEnum.Fish3:          return 'F';
                // case CipherEnum.ThreeFish256: return '3';

                case CipherEnum.Camellia:       return 'C';
                case CipherEnum.CamelliaLight:  return 'l';
                case CipherEnum.Cast5:          return 'c';
                case CipherEnum.Cast6:          return '6';

                case CipherEnum.Des:            return '$';
                case CipherEnum.Des3:           return 'D';
                case CipherEnum.Dstu7624:       return 'd';

                case CipherEnum.Gost28147:      return 'g';
                case CipherEnum.Idea:           return 'I';
                case CipherEnum.Noekeon:        return 'N';

                case CipherEnum.RC2:            return '2';
                case CipherEnum.RC532:          return '5';
                case CipherEnum.RC564:          return 'R';
                case CipherEnum.RC6:            return 'r';

                case CipherEnum.Seed:           return 's';
                case CipherEnum.Serpent:        return 'S';
                case CipherEnum.SM4:            return '4';
                case CipherEnum.SkipJack:       return 'J';

                case CipherEnum.Tea:            return 't';
                case CipherEnum.Tnepres:        return 'T';
                case CipherEnum.Rijndael:       return 'j';
                case CipherEnum.XTea:           return 'X';

                case CipherEnum.ZenMatrix:      return 'z';
                
                case CipherEnum.ChaCha:         return '0';                                     
                case CipherEnum.ChaCha7539:     return '7';
                case CipherEnum.Salsa20:        return '8';                  
                case CipherEnum.XChaCha20:      return '9';
                case CipherEnum.XSalsa20:       return 'x';
                case CipherEnum.HC128:          return 'h';    
                case CipherEnum.HC256:          return 'H';    
                case CipherEnum.Isaac:          return 'i';
                case CipherEnum.RC4:            return 'B';
                case CipherEnum.Vmpc:           return 'v';
                case CipherEnum.VmpcKsa3:       return 'V';
                
                case CipherEnum.AesCcm:         return 'M';
                case CipherEnum.AesGcm:         return 'G';
                case CipherEnum.Ascon:          return 'n';
                case CipherEnum.ChachaPoly:     return 'P';
                
                case CipherEnum.AesWrapPad:     return 'p';
                case CipherEnum.Des3Wrap:       return 'w';
                case CipherEnum.SeedWrap:       return 'W';
                case CipherEnum.Rfc3394Wrap:    return 'U';
                
                
                case CipherEnum.ZenMatrix2:     return 'Z';
                case CipherEnum.AesNet:         return 'E';
                case CipherEnum.Des3Net:        return 'e';
                
                case CipherEnum.CamelliaWrap:   return 'K';
                case CipherEnum.AriaWrapPad:    return 'k';
                case CipherEnum.DstuWrap:       return 'O';
                case CipherEnum.RC2Wrap:        return 'o';

                case CipherEnum.Rfc3211Wrap:    return 'x';
                case CipherEnum.Rfc5649Wrap:    return 'X';
                case CipherEnum.AsconAead128:   return 'Y';
                // case CipherEnum.Ff3_1Fpe:    return 'y';


                case CipherEnum.Rsa:            return '%';
                // case CipherEnum.DH: return '-';

                default: break;
            }

            return 'A';
        }

        public static string PrintCipherType(this CipherEnum cipher)
        {
            string s = cipher.ToString("x:2") + " " + cipher.GetCipherChar() + "\t" + cipher.ToString();
            return s;
        }


        public static bool IsSymmBlockCipher(this CipherEnum cipher) => ((int)cipher < 0x1d);

        public static bool IsStreamCipher(this CipherEnum cipher)
        {
            switch (cipher)
            {
                case CipherEnum.ChaCha:
                case CipherEnum.ChaCha7539:
                case CipherEnum.Salsa20:
                case CipherEnum.XChaCha20:
                case CipherEnum.XSalsa20:
                case CipherEnum.HC128:
                case CipherEnum.HC256:
                case CipherEnum.Isaac:
                case CipherEnum.RC4:
                case CipherEnum.Vmpc:
                case CipherEnum.VmpcKsa3:
                    return true;
            }
            return false;
        }


        public static bool IsAeadCipher(this CipherEnum cipher)
        {           
            switch (cipher)
            {
                case CipherEnum.AesCcm:
                case CipherEnum.AesGcm:
                case CipherEnum.Ascon:
                case CipherEnum.AsconAead128:
                case CipherEnum.ChachaPoly:
                // case CipherEnum.Ff3_1Fpe:
                    return true;
            }
            return false;
        }


        public static bool IsWrapCipher(this CipherEnum cipher)
        {
            switch (cipher)
            {
                case CipherEnum.AesWrapPad:
                case CipherEnum.AriaWrapPad:
                case CipherEnum.CamelliaWrap:
                case CipherEnum.Des3Wrap:
                case CipherEnum.DstuWrap:
                case CipherEnum.RC2Wrap:
                case CipherEnum.Rfc3211Wrap:
                case CipherEnum.Rfc3394Wrap:
                case CipherEnum.Rfc5649Wrap:
                case CipherEnum.SeedWrap:
                    return true;
            }

            return false;
        }


        /// <summary>
        /// parses pipe semicolon separated pipe string to CipherList
        /// </summary>
        /// <param name="pipeText">semicolon separated pipe string to CipherList </param>
        /// <returns><see cref="T:CipherEnum[]"/> array of ciphers for the pipe</returns>
        public static CipherEnum[] ParsePipeText(string pipeText)
        {
            CipherEnum cipher = CipherEnum.Aes;
            List<CipherEnum> cipherList = new List<CipherEnum>();
            pipeText = pipeText ?? "";

            int pipeCnt = 0;
            string[] algos = pipeText.Split(Constants.COOL_CRYPT_SPLIT.ToCharArray(), StringSplitOptions.RemoveEmptyEntries);
            foreach (string algo in algos)
            {
                if (Enum.TryParse<CipherEnum>(algo, out cipher))
                {
                    cipherList.Add(cipher);
                    if ((++pipeCnt) >= Constants.PIPE_MAX_LEN)
                        break;
                }

            }

            return cipherList.ToArray();
        }

    

        public static CipherEnum[] FromString(string pipeText)
        {
            CipherPipe cp = new CipherPipe(pipeText);
            return cp.InPipe;
        }
        

    }

}
