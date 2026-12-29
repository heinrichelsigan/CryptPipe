using EU.CqrXs.Util;
using System.Reflection;

namespace EU.CqrXs.Test
{
    /// <summary>
    /// TestEuCqrXsFramework tests basic framework extensions methods and other basic functionality of the framework.
    /// </summary>
    [TestClass]
    public sealed class TestEuCqrXsFramework
    {
        internal static TestStruct testStruct;

        static TestEuCqrXsFramework()
        {
            testStruct = new TestStruct();
        }

        internal struct TestStruct
        {
            public string Name;
            public int Age;
            public bool IsActive;
            public DateTime CreatedAt;
            public Guid Uid;

            public TestStruct()
            {
                Name = "John Doe";
                Age = (20 + (new Random()).Next(42));
                IsActive = true;
                CreatedAt = DateTime.Now;
                Uid = Guid.NewGuid();
            }
        }


        [TestMethod]
        public void TestExtensions()
        {
            string className = "TestEuCqrXsFramework";
            string methodBase = "TestExtensions";
            try
            {
                className = MethodBase.GetCurrentMethod().DeclaringType.Name;
                methodBase = MethodBase.GetCurrentMethod().Name;
            }
            catch
            {
                className = this.GetType().BaseType.Name;
                methodBase = "TestExtensions";
            }
            Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{className}.{methodBase}() \t[started]");


            string testClassName = "EU.Cqrxs.Util.Extensions";
            string testMethod = "FillWithZeros(this byte[] bytes, int length)";

            byte[] testBytes = new byte[] { 0x1, 0x7, 0xf, 0x39, 0x79, 0xfe, 0xfc, 0xf8, 0xf0 };
            byte[] resultBytes = testBytes.FillWithZeros(16);

            if (resultBytes.Length > 12 && resultBytes[13] == (byte)0x0 && resultBytes[1] == (byte)0x7)
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[failed]");
                Assert.Fail();
            }


            //                       0     1     2     3     4     5     6     7     8     9     10    11    12    13    14    15
            testBytes = new byte[] { 0x01, 0x07, 0x0f, 0x19, 0x39, 0x79, 0x80, 0xa0, 0xc0, 0xe0, 0xe8, 0xf0, 0xf8, 0xfa, 0xfc, 0xfe };
            testMethod = "StretchCutToLength(this byte[] bytes, int length)";
            resultBytes = testBytes.StretchCutToLength(24);
            if (resultBytes.Length >= 23 && resultBytes[23] == (byte)0x0 &&
                resultBytes[1] == (byte)0x7 && resultBytes[13] == (byte)0xfa)
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[failed]");
                Assert.Fail();
            }


            testMethod = "StretchCutToLength(this byte[] bytes, int length)";
            resultBytes = new byte[] { (byte)0x00, (byte)0x01, (byte)0x02, (byte)0x03, (byte)0x04, (byte)0x05, (byte)0x06, (byte)0x07,
                            (byte)0x08, (byte)0x09, (byte)0x0a, (byte)0x0b, (byte)0x0c, (byte)0x0d, (byte)0x0e, (byte)0x0f };
            testBytes = new byte[] { (byte)0x10, (byte)0x11, (byte)0x12, (byte)0x13, (byte)0x14, (byte)0x15, (byte)0x16, (byte)0x17 };
            byte[] tarBytes = resultBytes.TarBytes(testBytes);

            if (tarBytes.Length >= 23 && tarBytes[23] == (byte)0x17 &&
                tarBytes[1] == (byte)0x01 && tarBytes[13] == (byte)0x0d)
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[failed]");
                Assert.Fail();
            }


            testClassName = "EU.CqrXs.Util.Utils";
            testMethod = "SerializeToJsonl<T>(T t)";
            string serializedResult = EU.CqrXs.Util.Utils.SerializeToJsonl<TestStruct>(testStruct);
            if (!string.IsNullOrWhiteSpace(serializedResult) && serializedResult.Contains(testStruct.Name) &&
                serializedResult.Contains(testStruct.Age.ToString()) && serializedResult.Contains(testStruct.Uid.ToString()))
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[failed]\n\t{serializedResult}");
                Assert.Fail();
            }

            testMethod = "DeserializeFromJson<T>(string s)";
            TestStruct? ts  = EU.CqrXs.Util.Utils.DeserializeFromJson<TestStruct>(serializedResult);
            if (ts.HasValue && ts?.Age == testStruct.Age && ts?.Uid == testStruct.Uid)
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClassName}.{testMethod} \t[failed]\n\t{serializedResult}");
                Assert.Fail();
            }

            Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{className}.{methodBase}() \t[finished]");
            return;
        }


        [TestMethod]
        public void TestUtils()
        {
            string className = "TestEuCqrXsFramework";
            string methodBase = "TestUtils";
            try
            {
                className = MethodBase.GetCurrentMethod().DeclaringType.Name;
                methodBase = MethodBase.GetCurrentMethod().Name;
            }
            catch
            {
                className = this.GetType().BaseType.Name;
                methodBase = "TestUtils";
            }
            Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{className}.{methodBase}() \t[started]");

            string testClass = "EU.Cqrxs.Util.RegistryAccessor";
            string testMember = "GetEmailFromRegistry()";

            string Email = RegistryAccessor.GetEmailFromRegistry();


            if (!string.IsNullOrWhiteSpace(Email) && Email.Contains("@"))
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClass}.{testMember} \t[passed]");
            }
            else
            {
                Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{testClass}.{testMember} \t[failed]\n\t{Email}");
                Assert.Fail();
            }

            Console.WriteLine($"{DateTime.Now.Area23DateTimeWithSeconds()} \t{className}.{methodBase}() \t[finished]");
            return;
        }

        
    }
}
