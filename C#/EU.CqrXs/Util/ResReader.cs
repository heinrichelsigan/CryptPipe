using EU.CqrXs.Crypt.EnDeCoding;
using Org.BouncyCastle.Security;
using System.Globalization;
using static Org.BouncyCastle.Asn1.Cmp.Challenge;

namespace EU.CqrXs.Util
{

    /// <summary>
    /// ResReader a simple resource file resx reader
    /// </summary>
    public static class ResReader
    {

        internal static int fortuneByte = 1;
        internal static string[] fortunes;

        static ResReader()
        {
            fortunes = GetFortunes();
        }


        public static object? GetObject(string key, string langCode = "")
        {
            object? retVal = key;
            if (Properties.Resource.ResourceManager != null)
            {
                try
                {
                    retVal = Properties.Resource.ResourceManager.GetObject(key);
                }
                catch (Exception ex)
                {
                    Area23Log.LogOriginEx("ResReader.GetObject", ex, 1);
                    retVal = key;
                }
            }

            return retVal;
        }

        /// <summary>
        /// GetValue gets string resource form language specific resource file 
        /// </summary>
        /// <param name="key">unique key (culture independent) to address resource string</param>
        /// <param name="langCode">two letter long iso language code</param>
        /// <returns>string in local language fetched from resource file</returns>
        public static string GetValue(string key, string langCode = "")
        {
            string? retVal = key;
            if (Properties.Resource.ResourceManager != null)
            {
                try
                {
                    retVal = Properties.Resource.ResourceManager.GetString(key);
                }
                catch (Exception ex)
                {
                    Area23Log.LogOriginMsgEx(typeof(ResReader).Name, $"{ex.GetType()} when reading key {key}", ex);
                    retVal = key;
                }
            }

            return !string.IsNullOrEmpty(retVal) ? retVal : key;
        }


        /// <summary>
        /// GetRes gets string resource form language specific resource file 
        /// </summary>
        /// <param name="key">unique key (culture independent) to address resource string</param>
        /// <param name="ci">CultureInfo for currently used language</param>
        /// <returns>string in local language fetched from resource file</returns>
        public static string GetRes(string key, CultureInfo ci)
        {
            string lang2IsoToLower = ci != null ? ci.TwoLetterISOLanguageName.ToLower() : string.Empty;
            string? retVal = Properties.Resource.ResourceManager?.GetString(key);

            return !string.IsNullOrEmpty(retVal) ? retVal : key.Replace("_", " ");
        }

        /// <summary>
        /// GetStringFormated gets a formated string from language specific resource file
        /// </summary>
        /// <param name="key">unique key (culture independent) to address resource string</param>
        /// <param name="ci">CultureInfo for currently used language</param>
        /// <param name="args">object[] arguments needed for <see cref="string.Format(string, object[])"/></param>
        /// <returns>string in local language fetched from resource file</returns>
        public static string GetStringFormated(string key, CultureInfo ci, params object[] args)
        {
            string lang2IsoToLower = ci != null ? ci.TwoLetterISOLanguageName.ToLower() : string.Empty;
            string retVal = Properties.Resource.ResourceManager.GetString(key);
            string retValLang = retVal;

            if (!string.IsNullOrEmpty(retVal))
            {
                if (args != null && args.Length > 0 &&
                    retValLang.Contains("{") && retValLang.Contains("}") &&
                    (retValLang.Contains("{0}") || retValLang.Contains("{1}") || retValLang.Contains("{2}")))
                {
                    retVal = string.Format(retValLang, args);
                }
                return retVal;
            }

            return key.Replace("_", " ");
        }

        /// <summary>
        /// GetFortunes from ressource file
        /// </summary>
        /// <returns></returns>
        public static string[] GetFortunes()
        {
            string fortunetar = Properties.Resource.fortune_u8;
            fortunes = fortunetar.Split("%", StringSplitOptions.RemoveEmptyEntries);
            return fortunes;
        }


        public static string GetNextFortune()
        {            
            string fortune = "";

            if (fortunes.Length > 0)
            {
                Org.BouncyCastle.Crypto.Prng.VmpcRandomGenerator randVmpc = new Org.BouncyCastle.Crypto.Prng.VmpcRandomGenerator();
                
                byte[] bs = new byte[2];
                bs[0] = Convert.ToByte(DateTime.Now.Millisecond % 0xff);
                bs[1] = Convert.ToByte(DateTime.Now.Second);
                randVmpc.AddSeedMaterial(bs);
                
                SecureRandom sr = new SecureRandom(randVmpc);                
                int rIdx = sr.Next(0, fortunes.Length - 1);

                fortune = fortunes[rIdx];
                
                while (fortuneByte++ > 0x3 && fortune.Length < 256)
                {
                    bs[0] = Convert.ToByte(DateTime.Now.Millisecond % 0xfd);
                    bs[1] = Convert.ToByte(DateTime.Now.Nanosecond % 0xfb); 
                    randVmpc.AddSeedMaterial(bs);

                    sr = new SecureRandom(randVmpc);
                    rIdx = sr.Next(0, fortunes.Length - 1);
                    fortune = fortunes[rIdx];
                }

                if (fortune.Length > 1024)
                    fortuneByte = 0x0;
                
            }

            return fortune;
        }

    }


}
