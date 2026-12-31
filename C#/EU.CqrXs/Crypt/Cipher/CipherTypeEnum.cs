using EU.CqrXs.Util;
using System.ComponentModel;

namespace EU.CqrXs.Crypt.Cipher
{

    /// <summary>
    /// CipherTypeEmum represents the different symmetric cipher types
    /// BlockCipher algorithms <see cref="Org.BouncyCastle.Crypto.IBlockCipher"/>
    /// StreamCipher algorithms <see cref="Org.BouncyCastle.Crypto.IStreamCipher" />
    /// AeadCipher algorithms <see cref="Org.BouncyCastle.Crypto.Modes.IAeadCipher" />
    /// WrapCipher algorithms <see cref="Org.BouncyCastle.Crypto.IWrapper" />
    /// OtherCipher non bouncy castle cipher algorithms
    /// </summary>
    [Serializable]
    [DefaultValue("BlockCipher")]
    public enum CipherTypeEnum : byte
    {
        None = 0x0,
        BlockCipher =  0x1,
        StreamCipher = 0x2, 
        AeadCipher =   0x4,
        WrapCipher =   0x8
        // , OtherCipher = 0x10
    }

    /// <summary>
    /// Extensions methods for <see cref="CipherTypeEnum"/>
    /// </summary>
    public static class CipherTypeEnumExtensions
    {

        /// <summary>
        /// GetCipherTypesByMask
        /// </summary>
        /// <param name="bMask">byte mask</param>
        /// <returns><see cref="T:CipherTypeEnum[]"/></returns>
        public static CipherTypeEnum[] GetCipherTypesByMask(byte bMask)
        {
            byte b = (bMask == (byte)0x0) ? (byte)0x1 : (byte)(bMask % 16);
            HashSet<CipherTypeEnum> hset = new HashSet<CipherTypeEnum>();
            if (b % 2 == 1) hset.Add(CipherTypeEnum.BlockCipher);
            if (b % 4 >= 2) hset.Add(CipherTypeEnum.StreamCipher);
            if (b % 8 >= 4) hset.Add(CipherTypeEnum.AeadCipher);
            if (b     >= 8) hset.Add(CipherTypeEnum.WrapCipher);

            return hset.ToArray<CipherTypeEnum>();
        }
        
        /// <summary>
        /// GetCiphers get all ciphers for an <see cref="T:CipherType[]">array of CipherType</see>
        /// </summary>
        /// <param name="cipherTypes"><see cref="T:CipherType[]">CipherTypes</see></param>
        /// <returns><see cref="T:CipherEnum[]">array of CipherEnum</see></returns>
        public static CipherEnum[] GetCiphers(CipherTypeEnum[] cipherTypes)
        {
            HashSet<CipherEnum> cipherHash = new HashSet<CipherEnum>();
            foreach (string encName in Enum.GetNames(typeof(CipherEnum)))
            {
                CipherEnum cipher = (CipherEnum)Enum.Parse(typeof(CipherEnum), encName);
                foreach (CipherTypeEnum cipherType in cipherTypes)
                {
                    if (cipherType == CipherTypeEnum.BlockCipher && cipher.IsSymmBlockCipher())
                        cipherHash.Add(cipher);
                    else if (cipherType == CipherTypeEnum.StreamCipher && cipher.IsStreamCipher())
                        cipherHash.Add(cipher);
                    else if (cipherType == CipherTypeEnum.AeadCipher && cipher.IsAeadCipher())
                        cipherHash.Add(cipher);
                    else if (cipherType == CipherTypeEnum.WrapCipher && cipher.IsWrapCipher())
                        cipherHash.Add(cipher);
                }
            }

            return cipherHash.ToArray<CipherEnum>();
        }

        /// <summary>
        /// GetCipherDictByMask
        /// </summary>
        /// <param name="bMask">byte mask</param>
        /// <returns><see cref="T:Dictionary{byte, CipherEnum}" /></returns>
        public static Dictionary<byte, CipherEnum> GetCipherDictByMask(byte bMask)
        {
            Dictionary<byte, CipherEnum> cipherDict = new Dictionary<byte, CipherEnum>();
            CipherEnum[] ciphers = GetCiphers(GetCipherTypesByMask(bMask));
            int i = 0;
            foreach (CipherEnum cipher in ciphers)
            {
                cipherDict.Add((byte)i++, cipher);
            }

            return cipherDict;
        }

    }

}

