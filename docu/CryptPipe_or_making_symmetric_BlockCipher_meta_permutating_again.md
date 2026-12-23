![Crypt Cipher
Pipeline](./Crypt_Cipher_Pipeline.png){#CryptCipherPipeline width="80%"}

An eight staged symmetric cipher crypto pipeline to improve advanced
encryption standard based on meta DES, 3DES with P-Box S-Box.

# 8-staged crypt cipher pipeline

Before entering the encryption pipe, the file can be zipped to avoid
huge amount of symmetric cipher blocks, a lot of character wise stream
cipher operations, aead- and wrap ciphers and after exiting the
encryption pipe the file can be ascii encoded with base64 mime,
uuencode, xxencode or ascii85, because symmetric chiphered binary files
might lose their block padding.

The implementation is based on my blog article: [Making symmetric cipher
encryption meta permutating
again](https://area23-at.blogspot.com/2024/04/making-symetric-chiffer-encryption.html),
including the following symmetric cipher algorithms:

1.  Symmetric Block Ciphers

    - [Aes](https://en.wikipedia.org/wiki/Advanced_Encryption_Standard),
      AesLight, AesNet,
      [Rijndael](hhttps://en.wikipedia.org/wiki/Advanced_Encryption_Standard)

    - [Bruce Schneier](https://www.schneier.com/)'s BlowFish, 2-Fish,
      3-Fish, 3-Fish-256

    - [Camellia](https://en.wikipedia.org/wiki/Camellia_(cipher)),
      CamelliaLight

    - [Cast5](https://en.wikipedia.org/wiki/CAST-128), Cast6

    - [National security agency](https://nsa.gov/)'s Des, 3-Des,
      Triple-Des.Net,
      [SkipJack](https://en.wikipedia.org/wiki/Skipjack_(cipher))

    - [Dstu7624](https://en.wikipedia.org/wiki/Kupyna)

    - [Gost28147](https://en.wikipedia.org/wiki/GOST_(block_cipher)),
      [Idea](https://en.wikipedia.org/wiki/International_Data_Encryption_Algorithm),
      [Noekeon](https://en.wikipedia.org/wiki/NOEKEON)

    - [RC2](https://de.wikipedia.org/wiki/RC2_(Blockchiffre)),
      [RC5](https://en.wikipedia.org/wiki/RC5)32, RC564,
      [RC6](https://en.wikipedia.org/wiki/RC6)

    - [Seed](https://en.wikipedia.org/wiki/SEED),
      [SM4](https://en.wikipedia.org/wiki/SM4_(cipher))

    - [Serpent](https://en.wikipedia.org/wiki/Serpent_(cipher)), Tnepres

    - [Tea](https://de.wikipedia.org/wiki/Tiny_Encryption_Algorithm),
      [XTea](https://en.wikipedia.org/wiki/XTEA)

    - and my own simplest below average symmetric block cipher
      alogrithms: ZenMatrix, ZenMatrix2

2.  [Stream Ciphers](https://en.wikipedia.org/wiki/Stream_cipher) like

    - ChaCha20, ChaCha7539, XChaCha20

    - [Salsa20](https://en.wikipedia.org/wiki/Salsa20#ChaCha_variant),
      XSalsa20

    - HC128, HC256

    - ISAAC

    - RC4

    - Vmpc, VmpcKsa3

3.  [AEAD
    Ciphers](https://en.wikipedia.org/wiki/Authenticated_encryption)

    - AesCcm

    - [AesGcm](https://en.wikipedia.org/wiki/Galois/Counter_Mode)

    - Ascon,
      [AsconAEAD128](https://ascon.isec.tugraz.at/specification.htm)

    - [ChaCha20-Poly1305](https://en.wikipedia.org/wiki/ChaCha20-Poly1305)

4.  [Wrap
    Ciphers](https://cryptologie.net/posts/key-wrapping-and-nonce-misuse-resistance/)

    - AesWrapPad

    - Des3Wrap

    - [Rfc3394Wrap](https://github.com/heinrichelsigan/CryptPipe/blob/main/C%23/EU.CqrXs/Crypt/Cipher/Wrap/Rfc3394Wrap.cs)
      with SkipJack (you can try every other sym. block cifre)

    - SeedWrap

# Thanks to

Normally, thanks to are always at the end of each paper, but the people
or organizations I benefited from while trying to make AES strong again
are more important than a simple proof of concept showing that it works,
except on my raw experimental test form.

1.  Microsoft C# .Net repositories

    - [dot.net](https://dot.net),
      git:[dotnet](https://github.com/dotnet/)

    - [opensource.microsoft.com](https://opensource.microsoft.com/),
      git:[microsoft](https://github.com/microsoft)

2.  Modern crypto libraries and blogs

    - [Legion of the Bouncy Castle](https://www.bouncycastle.org/),
      git:[bcgit](https://github.com/bcgit)

    - [libtom.net](https://www.libtom.net/),
      git:[libtom/libtomcrypt](https://github.com/libtom/libtomcrypt)

    - [cryptopp.com](https://cryptopp.com/)
      git:[weidai11/cryptopp](https://github.com/weidai11/cryptopp)

    - [Bruce Schneier's blog
      (blowfish,twofish,threefish)](https://schneier.com/)

    - [GNU Nettle](https://git.lysator.liu.se/nettle/nettle)

# Software

Source code of PermAgainCrypt is hosted at Github.
[G](https://github.com/heinrichelsigan/CryptPipe/)ithub releases
contains compiled and linked .exe files for windows, but most users
prefer download from a separate download site <https://cqrxs.eu/>.

## Git: CyptPipe minimalistic repository

<https://github.com/heinrichelsigan/CryptPipe/>

## Download

Go to <https://cqrxs.eu/> and choose latest version.\
\
You can directly go to the download area\
<https://cqrxs.eu/download/> or\
<https://github.com/heinrichelsigan/CryptPipe/releases/>.

# Different Forms

There are currently 3 different Forms to use and test CryptPipe:

1.  **\[*WebForm*\]**

    - [cqrxs.eu/net/Crypt](https://cqrxs.eu/net/Crypt/)

    - [area23.at/net/Crypt](https://area23.at/net/Crypt/)

2.  **\[*WinForm*\]**\
    x86/x64 win \>= v7.0 standonle static linked binary exe\
    [cqrxs.eu/download](https://cqrxs.eu/download/)\
    *Windows version number must be at least 7.0*\
    Vista, XP, Win98, Win95 or Win 3.11 are not anymore supported

3.  **\[*JFrame*\]**\
    java JFrame published as jar for Windows, Linux, Mac\
    `java -jar CryptPipe.jar`

## Documentation for all forms

![[]{#fig:SymmetricCipherWebForm
label="fig:SymmetricCipherWebForm"}Symmetric Cipher
WebForm](./Symmetric_Cipher_WebForm.jpg){#fig:SymmetricCipherWebForm
width="80%"}

1.  *ImageButton* **Key**: When clicking key your entered key will be
    stored temporary in session.

2.  *Textbox* **secret key**: Enter your Email address and secret key.

3.  *Buton* **Clear**: Clear and reset the entire form.

4.  *DropDown* **CipherMode2** with Options *CBC*, *CFB* and full
    deterministic *ECB* (without IV)

5.  *Hyperlink* **Help**: Show this help

6.  *RadioButtonList* **KeyHashes** Choose the hash method to hash your
    secret key.

7.  *ImageButton* **Hash**: Clicking will hash your key and display
    hashed key in textbox.

8.  *TextBox* **Hashtext** (readonly): Displays your hashed key.

9.  *Button* **Set Pipe**: sets symmetric cipher pipe, dependent only on
    your entered key

10. *Button* **Hash Pipe**: sets symmetric cipher pipe, dependent
    primary on calculated hash and secondary on your entered key.

11. *DropDown* **ZipTypes** Choose encryption type (Please only GZip or
    Zip or None)

12. *DropDown* **CipherTypes** Choose a symmetric cipher to add it to
    the symmetric cipher pipe.

13. *ImageButton* **add algo**: Clicking on will add the in c. DropDown
    CipherTypes selected symmetric cipher algorithm to CipherPipe.

14. *TextBox* **CipherPipe** (readonly): Displays the current Cipher
    Pipe algorithms.

15. *ImageButton* **Clear Pipe**: Clicking on will clear only the entire
    Cipher Pipe

16. *DropDown* **EncodingTypes**: Choose the final binary to ascii
    encoder, default is Base64. Beware of using uuencode in Web, because
    \<\> will be interpreted as possible html injection.

17. *Selector* **Choose file** to upload **\[*WebForm*\]**\
    or in case of **\[*WinForm*\]** or **\[*JFrame*\]**\
    *DragNDrop* **Drop file** here via DragNDrop.

18. *Label* **Filename** displays uploaded filename or \"No file
    choosen.\"

19. *Button* **Encrypt file** encrypts a plain file with cipherpipe to
    an encrypted file

20. *Chechbox* **encode file** **\[*WebForm*\] only**\
    if checked, performs bin2ascii encoding at the end stage of
    pipeline, if not checked binary data after last stage of
    cipherpipeline will be written.

21. *Button* **Decrypt file** decrypts an encrypted uploaded file. You
    must care, that the settings match to the file, when it was
    encrypted

22. *TextArea* **Source**: paste or enter Text here.

23. *TextArea* **Destination**: (readonly) After clicking Encrypt or
    Decrypt processed text will appear in the text area.

24. *Button* **Encrypt**: Encrypts text from TextArea Source and
    displays encrypted text in *TextArea* **Destination**.

25. *Button* **Random Text**: Adds a short fortune to *TextArea*
    **Source**.

26. *Button* **Decrypt**: Decrypts text in TextArea Source and display
    decrypted text in TextArea Destination.

### WinForm additional info

- latest [x86 windows
  binary](https://cqrxs.eu/download/PermAgainCrypt_WinForm_NetCore10_x86.7z)
  *zipped*

- latest [x64 windows
  binary](https://cqrxs.eu/download/PermAgainCrypt_WinForm_NetCore10_x64.7z)
  *zipped*

You can also go directly to
[github.com/heinrichelsigan/CryptPipe/releases](https://github.com/heinrichelsigan/CryptPipe/releases)
to download newest Gui Form x86 and x64. ...

![WinForm C#](./2026-04-23_WinForm_CSharp.png){#fig:WinForm_CSharp
width="75%"}

### Java jar is JFrame based

![JFrame java
linux](./2026-12-15_JFrame_java_linux.png){#fig:JFrameJavaLinux
width="60%"}

- [javax.swing.JFrame](https://docs.oracle.com/javase/8/docs/api/javax/swing/JFrame.html)

- [javax/swing/JFrame](https://github.com/openjdk-mirror/jdk7u-jdk/blob/master/src/share/classes/javax/swing/JFrame.java)

## Simple mode - SecureCipherPipe

![Simple
SecureCipherPipe](./Simple_SecureCipherPipe.png){#fig:Simple_SecureCipherPipe
width="1\\linewidth3"}

In the simple mode SecureCipherPipe is used as CipherPipe. Each stage of
the pipe will not be encrypted with the same secure key; furthermore,
each pipe stage will be encrypted with a secure hashed key with a
different hash.\
...

The WebForm for simple mode is\
[area23.at/net/Crypt/AesImprove.aspx](https://area23.at/net/Crypt/AesImprove.aspx)
or\
[cqrxs.eu/net/Crypt/AesImprove.aspx](https://cqrxs.eu/net/Crypt/AesImprove.aspx)

![WebForm AesPipeline
Simple](./2026-04-23_WebForm_AesPipeline_Simple.png){#fig:WebForm_AesPipeline_Simple
width="60%"}

## En-/Decryption between C# Java in Simple mode

We can see, that simple mode is intercompatible between java and C#.
Here you see a text encrypted in simple mode in java and decrypted in
C#.

![En-/Decryption in simple mode between C# and
Java](./2026-01-27_Screenshot_Java_CSharp.png){#fig:Java2Csharp_SimpleMode
width="100%"}

...

# Console and cmd programs

## Windows Console

Download the lastest Windows Console from
[io.cqrxs.eu/download/EU.CqrXs.Console/](https://io.cqrxs.eu/download/EU.CqrXs.Console/)

### Usage: EU.CqrXs.Console.exe

::: small
    Usage:  EU.CqrXs.Console.exe
        -i  | --inFile= | --inText={string|EnviromentVariable} | --inStd
        -k  | --key=passKey encrypt
        -H  | --Hash={Blake2xs|BCrypt|CShake|Dstu7564|Hex|MD5|RipeMD256|SCrypt|Sha256|Sha512|Whirlpool|...}
            |   default: Hex
        -z  | --zip={gzip|bzip2|zip|none}
            |   default: none
        -C  | --CipherAlgost={algo1,algo2,...}
            |   algo:
            |     Aes,AesLight,Rijndael,Des,Des3,Dstu7624,
            |       Aria,Camellia,CamelliaLight,Cast5,Cast6,
            |       BlowFish,Fish2,Fish3,
            |       Gost28147,Idea,Noekeon,
            |       RC2,RC532,RC564,RC6,
            |       Seed,SkipJack,Serpent,SM4,
            |       Tea,Tnepres,XTea,
            |       ZenMatrix,ZenMatrix2
        -e  | --encode={raw|hex16|base16|hex32|base32|hex64|base64|uu|xx}
            |   default: base64
        -D  | --Decrypt [ = Inverse_Pipe_Direction ]
        -o  | --outFile= | --outText=EnviromentVariable | --outStd
        -S  | -simpleMode
        -V  | --verbose
        -?  | --gethelp
:::

![[]{#fig:EU.CqrXs.Console.exe label="fig:EU.CqrXs.Console.exe"}Windows
EU.CqrXs.Console.exe](./20260217_ConsoleText.png){#fig:EU.CqrXs.Console.exe
width="100%"}

### Examples: EU.CqrXs.Console.exe

::: small

    EU.CqrXs.Console.exe -i=.\README.MD -e=base16 -o=.\READMD.base16
    EU.CqrXs.Console.exe -D  -i=.\READMD.base16 -e=base16 -o=.\READ_MD.txt

    EU.CqrXs.Console.exe -i=.\README.MD -k=Hallo -z=gzip 
        -C=Aes,Des3,Fish3  -e=base64 -o=.\README.MD.gz.BfF.base64
    EU.CqrXs.Console.exe -D -i=.\README.MD.gz.BfF.base64 -e=base64 
        -C=Aes,Des3,Fish3 -p=Hallo -z=gzip -o=.\READ_GUNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -z=bz -k=heinrichelsigan.area23.at 
        -H=Whirlpool -e=hex32 -o=.\README.MD.Whirlpool.bz.Hex32
    EU.CqrXs.Console.exe -D -i=.\README.MD.Whirlpool.bz.Hex32 -e=hex32 
        -k=heinrichelsigan.area23.at -H=Whirlpool -z=bz -o=.\READ_BUNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -z=zip -k=io.cqrxs.eu 
        -C=Aes,Blowfish,Des3,Fish2,Fish3,Seed,Serpent,SM4 -H=SCrypt 
        -e=uu -o=.\README.MD.SCrypt.zip.uu
    EU.CqrXs.Console.exe -D -i=.\README.MD.SCrypt.zip.uu -e=uu 
        -k=io.cqrxs.eu -C=Aes,Blowfish,Des3,Fish2,Fish3,Seed,Serpent,SM4 
        -H=SCrypt -z=zip -o=.\READ_UNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -S -z=zip -k=Iuno -H=BCrypt
        -e=xx -o=.\README.MD.BCrypt.zip.xx
    EU.CqrXs.Console.exe -D -i=.\README.MD.BCrypt.zip.xx -S -e=xx -k=Iuno 
        -H=BCrypt -z=zip -o=.\README_SYM_BCRYPT_UNZIP.txt
:::

# Compiling the code

## java

### Java PreRequesites JDK release date \> 2018 installed

1.  openjdk-21 to openjdk-26

2.  Oracle OpenJDK 26

3.  IBM Semeru 26 (AdoptOpenJDK OpenJ9)

4.  Amazon Coretto 26

5.  BellSoft Liberica JDK 26

6.  Eclipse Temurin (AdoptOpenJDK HotSpot)

7.  Alibaba Dragonwell 21.0.10

8.  GraalVM Community Edition 25.0.2

9.  JetBrains Runtime 25.0.2

10. Microsoft OpenJDK 25.0.2

### Java using JAR without recompiling

this probably works easy on almost every system (apple not tested).
Change into java directory of repository and then run in ternminal /
shell:

::: small
    echo "java create jar on windows"
    jar --create --file CryptPipe.jar --main-class eu.cqrxs.gui.CqrJdFrame --manifest=META-INF\MANIFEST.MF  @classes_win.list

    echo "java create jar on linux"
    jar --create --file CryptPipe.jar --main-class eu.cqrxs.gui.CqrJdFrame --manifest=META-INF/MANIFEST.MF @classes.list

    echo "java launch jar"
    java -jar CryptPipe.jar

    echo "java launch jar in full debug output to cpnsole window"
    java -jar CryptPipe.jar --debug
:::

### Java on Windows: Compile, build, launch

Change following lines in winmake.bat depdendent on your JDK
installation and bouncy-castle version:

::: small
    echo Setting Path to javac compiler and java exe
    goto %yourjdk%

    :coretto
    set Path=%Path%;%USERPROFILE%\.jdks\corretto-24.0.2\bin
    set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\corretto-24.0.2\lib
    goto bouncycastle

    :msjdk
    echo "Microsoft JDK added to Path and CLASSPATH"
    set Path=%Path%;%USERPROFILE%\.jdks\ms-25.0.2\bin
    set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\ms-25.0.2\lib
    goto bouncycastle

    :semeru
    echo "IBM Semeru JDK added to Path and CLASSPATH"
    set Path=%Path%;%USERPROFILE%\.jdks\semeru-26\bin
    set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\semeru-26\lib
    goto bouncycastle

    :jetbrains
    echo "JetBrains JBR JDK added to Path and CLASSPATH"
    set Path=%Path%;%USERPROFILE%\.jdks\jbr-25.0.2\bin
    set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\jbr-25.0.2\lib
    goto bouncycastle

    :openjdk
    echo "Orcacle OpenJDK added to Path and CLASSPATH"
    set Path=%Path%;%USERPROFILE%\.jdks\openjdk-26\bin
    set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\openjdk-26\lib

    bouncycastle:
    echo Setting bouncy-castle jar and MYCLASSPATH
    set EXTJAR=bcprov-jdk18on-1.86.jar;bcpkix-jdk18on-1.86.jar;commons-compress-1.28.0.jar;commons-io-2.22.0.jar
    set MYCLASSPATH=%CLASSPATH%;.\;.\%EXTJAR%;.\eu\cqrxs\;.\eu\cqrxs\gui\;.\eu\cqrxs\net\;eu\cqrxs\net\addr\;.\eu\cqrxs\util\;.\eu\cqrxs\crypt\;.\eu\cqrxs\crypt\encoding\;.\eu\cqrxs\crypt\cipher\;.\eu\cqrxs\crypt\cipher\aead\;.\eu\cqrxs\crypt\cipher\symmetric\;.\eu\cqrxs\crypt\cipher\asymmetric\;.\eu\cqrxs\crypt\cipher\wrap\;.\eu\cqrxs\crypt\hash\;  
    SET CLASSPATH=%CLASSPATH%;%MYCLASSPATH%
:::

run: winmake.bat, which calls finally

::: small
    java.exe -classpath %MYCLASSPATH% eu\cqrxs\gui\CqrJdFrame.java
:::

### Java on Linux (similiar on any other Unix or unix based MacOs on Apple)

Change Makefile dependent on your JDK installation and bouncy-castle
version, then run make

::: small
    make clean; make all; make launch
:::

Optional change these lines in jmake.sh depdendent on your JDK
installation and bouncy-castle version: remember: classpath seperator
under unix is : and NOT semicolon ;

::: small
    BCJAR=bcprov-lts8on-2.73.10.jar
    MYCLASSPATH="$CLASSPATH:./:./$BCJAR:./eu/cqrxs/:./eu/cqrxs/gui/:./eu/cqrxs/fw/net/:./eu/cqrxs/fw/util/:./eu/cqrxs/fw/crypt/:./eu/cqrxs/fw/crypt/encoding/:./eu/cqrxs/fw/crypt/cipher/:./eu/cqrxs/fw/crypt/hash/:"
:::

run: sh jmake.sh, which calls finally:

::: small
    JAVAFLAGS=--enable-native-access=ALL-UNNAMED
    java $(JAVAFLAGS) -cp $(MYCLASSPATH) eu/cqrxs/gui/CqrJdFrame.java
:::

### java JetBrains IntelliJ IDEA

Open the InelliJ IDEA file
[java/CryptPipe.iml](https://github.com/heinrichelsigan/CryptPipe/blob/main/java/CryptPipe.iml)
with [JetBrains IntelliJ IDEA](https://www.jetbrains.com/idea/) and
compile the code.

### java android

Open the
[android/CipherPipe](https://github.com/heinrichelsigan/CryptPipe/tree/main/android/CipherPipe)
folder with [Google Android
Studio](https://developer.android.com/studio) and build the
[apk](https://github.com/heinrichelsigan/CryptPipe/blob/main/android/app-debug.apk).

## C#

\
Open Solution file
[EU.CqrXs.sln](https://github.com/heinrichelsigan/CryptPipe/blob/main/C%23/EU.CqrXs.sln)
with [Microsoft Visual
Studio](https://visualstudio.microsoft.com/downloads/) (you can use the
community edition) or [JetBrains
Rider](https://www.jetbrains.com/rider/).

Then compile the code.

# Code Examples

## C# Code Example

::: small
    string s = "This is another text to test CipherPipe en-/decryption.";
    string hash = KeyHash.Hex.Hash(key), key = "myKey", 
            hashIv = KeyHash.Hex.Hash(key);
        
    // 1. C\# constructing a CipherPipe with parameter key and hash
    CipherPipe cPipe = new CipherPipe(key, hash, EncodingType.Base64,
        ZipType.None, KeyHash.Hex, CipherMode2.CFB);
            
    // 2. constructing with an array of ciphers, e.g. BlowFish;TwoFish;ThreeFish
    string algos = "BlowFish;TwoFish;ThreeFish";
    CipherEnum[] pipeAlgos = CipherEnumExtensions.ParsePipeText(algos);
    cPipe = new CipherPipe(pipeAlgos, 8, EncodingType.Base64,
        ZipType.None, KeyHash.Hex, CipherMode2.CFB);    
                    
    // 3. calling CipherPipe encrypt text
    string encryptext = cPipe.EncrpytTextGoRounds(s, key, hashIv, 
        EncodingType.Base64, ZipType.None, KeyHash.Hex, CipherMode2.CFB);
                                
    // 4. calling CipherPipe encrypt bytes
    byte[] cbytes = cPipe.EncryptEncodeBytes(
        System.Text.Encoding.Utf8.GetBytes(s), key, hashIv,
        EncodingType.Base64, ZipType.None, KeyHash.Hex, CipherMode2.CFB); 
                            
    // 5. calling CipherPipe decrypt text
    string dcrypt = cPipe.DecryptTextRoundsGo(encryptext, key, hashIv, 
        EncodingType.Base64, ZipType.None, KeyHash.Hex, CipherMode2.CFB);
                              
    // 6. calling CipherPipe decypt bytes
    byte[] outBytes = cPipe.DecodeDecrpytBytes(cbytes, key, hashIv, 
        EncodingType.Base64, ZipType.None, KeyHash.Hex, CipherMode2.CFB);
                                
:::

## Java Example

::: small
    boolean reverseDirection = false; // vars we need later for cipher pipe
    ZipType zipType = ZipType.None;
    EncodeEnum encodingType = EncodeEnum.None;
    KeyHash keyHash = KeyHash.Hex;
    String inString = "Hallo, byte[] inside String will converted soonly!", 
        outString = "", passKey = "MySecureKey";
    String optCryptAlgos = "Aes,Des,Des3,Blowfish,Fish2,Fish3";
    String[] algos = optCryptAlgos.split(",;:");   
    byte[] outBytes = null, inBytes = inString.getBytes(StandardCharsets.UTF_8);
        
    CipherPipe pipe;  // Create cipher pipe 4 en-/decrypting
    if (passKey == null || passKey.isEmpty() || algos.length > 0) {
        pipe =  new CipherPipe(algos, Constants.MAX_PIPE_LEN,
            encodingType, zipType, keyHash, CipherMode2.CFB); // ECB default 
        verbout("Created pipe without passkey: " + pipe.getPipeString());
    } else {
        pipe = new CipherPipe(passKey, keyHash.hash(passKey),
            encodingType, zipType, keyHash, CipherMode2.CFB); // ECB default
        verbout("Created pipe with passkey=" + passKey + " pipe=" +     
            pipe.getPipeString());
    }
    if (!reverseDirection) { // encrypt
        PrintPipe(pipe, reverseDirection);        
        try { // CipherPipe encrypt encode
            passKey = (passKey.length() == 0) ? " " : passKey;
            outBytes = pipe.encryptEncodeBytes(inBytes, passKey,
                    keyHash.hash(passKey), encodingType, zipType, 
                    keyHash, CipherMode2.CFB);
        } catch (Exception exi) {
            exi.printStackTrace();
        }
        outString = new String(outBytes);
    } else { // decrypt
        String inString = new String(inBytes);
        PrintPipe(pipe, reverseDirection);        
        try { // CipherPipe decode decrypt
            passKey = (passKey == null || passKey.isEmpty()) ? "" : passKey;
            outBytes = pipe.decodeDecrpytBytes(inBytes, passKey,
                (passKey.isEmpty() ? "" : keyHash.hash(passKey)),
                encodingType, zipType, keyHash, CipherMode2.CFB); 
        } catch (Exception exi) {
            exi.printStackTrace();
        }
    }
:::

### C# Code Rfc3394Wrap

::: small
    using EU.CqrXs.Util;
    using Org.BouncyCastle.Crypto;
    using Org.BouncyCastle.Crypto.Engines;

    /// <summary>
    /// Rfc3394Wrap uses <see cref="SkipjackEngine" /> inside <see cref="Rfc3394WrapEngine"/>
    /// <see href="https://www.hjp.at/doc/rfc/rfc3394.html"/>
    /// <see href="https://nvlpubs.nist.gov/nistpubs/SpecialPublications/NIST.SP.800-38F.pdf" />
    /// </summary>
    public class Rfc3394Wrap
    {

        /// <summary>
        /// wraps unwrapped data to wrapped
        /// </summary>
        /// <param name="cparams"><see cref="ICipherParameters"/></param>
        /// <param name="unwrp"><see cref="T:byte[]"/> unwrapped</param>
        /// <returns><see cref="T:byte[]"/> wrapped</returns>
        public static byte[] Wrap(ICipherParameters cparams, byte[] unwrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(cparams);
            if ((WrapCipher.RestLen = (8 - (unwrp.Length % 8))) > 0)
            {
                byte[] restBytes = new byte[WrapCipher.RestLen];
                unwrp = unwrp.TarBytes(
                  restBytes.FillWithZeros(WrapCipher.RestLen));
            }
            
            IBlockCipher symmBlckC = new SkipjackEngine();
            
            Rfc3394WrapEngine wrpEng = new Rfc3394WrapEngine(symmBlckC);
            wrpEng.Init(true, parmS.CipherParameters);
            
            byte[] wrapped = wrpEng.Wrap(unwrp, 0, unwrp.Length);

            return wrapped;
        }

        /// <summary>
        /// unwraps wrapped data to unwrapped
        /// </summary>
        /// <param name="cparams"><see cref="ICipherParameters"/></param>
        /// <param name="wrp"><see cref="T:byte[]"/> wrapped</param>
        /// <returns><see cref="T:byte[]"/> unwrapped</returns>
        public static byte[] UnWrap(ICipherParameters cparams, byte[] wrp)
        {
            ParamStruct parmS = CryptHelper.GetKeyIvParams(cparams);
            
            IBlockCipher symmBlckC = new SkipjackEngine();
            
            Rfc3394WrapEngine wrpEng = new Rfc3394WrapEngine(symmBlckC);
            wrpEng.Init(false, parmS.CipherParameters);        
            byte[] unwrp = wrpEng.Unwrap(wrp, 0, wrp.Length);

            return EU.CqrXs.Crypt.EnDeCoding.
                EnDeCodeHelper.GetBytesTrimNulls(unwrp);
        }
    }
:::

### Java Code Rfc3394Wrap

::: small
    package eu.cqrxs.crypt.cipher.wrap;

    import eu.cqrxs.crypt.cipher.CryptHelper;
    import eu.cqrxs.crypt.cipher.ParamStruct;
    import eu.cqrxs.crypt.encoding.EnDeCodeHelper;
    import org.bouncycastle.crypto.BlockCipher;
    import org.bouncycastle.crypto.CipherParameters;
    import org.bouncycastle.crypto.InvalidCipherTextException;
    import org.bouncycastle.crypto.engines.AESEngine;
    import org.bouncycastle.crypto.engines.AESWrapPadEngine;
    import org.bouncycastle.crypto.engines.RFC3394WrapEngine;
    import org.bouncycastle.crypto.engines.SkipjackEngine;
    import org.bouncycastle.crypto.params.KeyParameter;
    import org.bouncycastle.crypto.params.ParametersWithIV;

    /**
     * Rfc3394Wrap uses {@link RFC3394WrapEngine}
     */
    public class Rfc3394Wrap {
        /**
         * wraps unwrapped data to wrapped
         * @param parameters {@link CipherParameters}
         * @param unwrapped {@link byte[]}
         * @return {@link byte[]} wrapped data
         */
        public static byte[] wrap(CipherParameters parameters, byte[] unwrapped) {
            ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);
            int restLen = (8 - (unwrapped.length % 8));
            if (restLen > 0) {
                byte[] restBytes = new byte[restLen];
                unwrapped = CryptHelper.tarBytes(unwrapped, CryptHelper.fillWithZeros(restBytes, restLen));
            }        
            BlockCipher symmetricBlockCipher = new SkipjackEngine();
            RFC3394WrapEngine wrapEngine = new RFC3394WrapEngine(symmetricBlockCipher);
            wrapEngine.init(true, paramS.cipherParameters);

            return wrapEngine.wrap(unwrapped, 0, unwrapped.length);
        }

        /**
         * unwraps wrapped data to unwrapped
         * @param parameters {@link CipherParameters}
         * @param wrapped {@link byte[]}
         * @return {@link byte[]} unwrapped data
         */
        public static byte[] unwrap(CipherParameters parameters, byte[] wrapped) {
            ParamStruct paramS = CryptHelper.getKeyIvParams(parameters);
            BlockCipher symmetricBlockCipher = new SkipjackEngine();
            RFC3394WrapEngine wrapEngine = new RFC3394WrapEngine(symmetricBlockCipher);
            wrapEngine.init(false, paramS.cipherParameters);
            byte[] unwrapped = new byte[0];
            try {
                unwrapped = wrapEngine.unwrap(wrapped, 0, wrapped.length);
            } catch (InvalidCipherTextException e) {
                throw new RuntimeException(e);
            }
            return EnDeCodeHelper.getBytesTrimNulls(unwrapped);
        }
    }
:::

# Theory

## 8-staged symmetric cipher pipeline

An eight staged symmetric block cipher crypto pipeline to improve
advanced encryption standard based on meta DES, 3DES with P-Box S-Box.

The following image shows you an example of a symmetric cipher 8 staged
encryption pipe and the corresponding decryption inverse pipe.

Before entering the encryption pipe, the file can be zipped to avoid
huge amount of symmetric cipher blocks and after exiting the encryption
pipe the file can be ascii encoded with base64 mime, uuencode, xxencode
or hex16, because symmetric chiphered binary files might lose their
block padding.

Implementation is based on my blog article: [Making symmetric cipher
meta permutating
again](https://area23-at.blogspot.com/2024/04/making-symetric-chiffer-encryption.html)[@c1],
including the follwing kind of cipher algorithms:

1.  Symmetric Block Ciphers

2.  [Stream Ciphers](https://en.wikipedia.org/wiki/Stream_cipher)

3.  [AEAD
    Ciphers](https://en.wikipedia.org/wiki/Authenticated_encryption)

4.  [Wrap
    Ciphers](https://cryptologie.net/posts/key-wrapping-and-nonce-misuse-resistance/)

## Mathematical theory

::: large
Consider that there are full bijective desterministic inversible
functions,\
where the inverse function of $y_x = F(x,...)$ is $x_y = f(y,..)$\
then inverse function\
to $y_x = F( G( H( I( J( K( L( M( N(x, ...)))))))))$\
is $x_y = n( m( l( k( j( i( h( g( f(y,...)))))))))$ .\

You can see a mappings from ascii-8 $\longmapsto$ ascii-8,\
also always as Matrix from R256 $\longmapsto$ R256\
or hexadecimal from Rx100 $\longmapsto$ Rx100.\
you can see mappings from UTF-8 $\longrightarrow$
[UTF-8](https://en.wikipedia.org/wiki/UTF-8#:~:text=UTF%2D8%20is%20a%20character,than%20any%20alternative%20text%20encoding.)\
:::

![[]{#fig:SymmetricBlockCipherStructure
label="fig:SymmetricBlockCipherStructure"}Symmetric BlockCipher
Structure](./SymmetricBlockCipher_Structure0.png){#fig:SymmetricBlockCipherStructure
width="100%"}

## Symmetric block Cipher

- [Aes](https://en.wikipedia.org/wiki/Advanced_Encryption_Standard),
  AesLight, AesNet,
  [Rijndael](hhttps://en.wikipedia.org/wiki/Advanced_Encryption_Standard)

- [Bruce Schneier](https://www.schneier.com/)'s BlowFish, 2-Fish,
  3-Fish, 3-Fish-256

- [Camellia](https://en.wikipedia.org/wiki/Camellia_(cipher)),
  CamelliaLight

- [Cast5](https://en.wikipedia.org/wiki/CAST-128), Cast6

- [National security agency](https://nsa.gov/)'s Des, 3-Des,
  Triple-Des.Net,
  [SkipJack](https://en.wikipedia.org/wiki/Skipjack_(cipher))

- [Dstu7624](https://en.wikipedia.org/wiki/Kupyna)

- [Gost28147](https://en.wikipedia.org/wiki/GOST_(block_cipher)),
  [Idea](https://en.wikipedia.org/wiki/International_Data_Encryption_Algorithm),
  [Noekeon](https://en.wikipedia.org/wiki/NOEKEON)

- [RC2](https://de.wikipedia.org/wiki/RC2_(Blockchiffre)),
  [RC5](https://en.wikipedia.org/wiki/RC5)32, RC564,
  [RC6](https://en.wikipedia.org/wiki/RC6)

- [Seed](https://en.wikipedia.org/wiki/SEED),
  [SM4](https://en.wikipedia.org/wiki/SM4_(cipher))

- [Serpent](https://en.wikipedia.org/wiki/Serpent_(cipher)), Tnepres

- [Tea](https://de.wikipedia.org/wiki/Tiny_Encryption_Algorithm),
  [XTea](https://en.wikipedia.org/wiki/XTEA)

- and my own simplest below average symmetric block cipher alogrithms:
  ZenMatrix, ZenMatrix2

What are advantages and disadvantages of Symmetric Block Cipher?

### Advantages

Since symmetric block cipher ciphers each block in the same encrypting
way parallel processing can be implemented quiet easy with average
performance bust on huge multiprocessor machines.

![[]{#fig:SymmetricBlockCipherParallelism
label="fig:SymmetricBlockCipherParallelism"}Symmetric BlockCipher
Parallelism](./SymmetricBlockCipher_Structure1.png){#fig:SymmetricBlockCipherParallelism
width="100%"}

### Disadvantages

Since we often know concrete structure of a file header, because of more
static tableized structure inside file header and the specific binary
format signature (MIT magic cookie)

REPLAY algorithms could be used by trying encode only the 1st symmetric
cipher block with some heuristic headers and possible keys.

![[]{#fig:SymmetricBlockCipherHeader1stBlock
label="fig:SymmetricBlockCipherHeader1stBlock"}Symmetric BlockCipher
Header 1st
Block](./SymmetricBlockCipher_Header_1st_Block.png){#fig:SymmetricBlockCipherHeader1stBlock
width="100%"}

### ZenMatrix a simplest possible algortihm to basically understand symmetric blockcipher

Starting from a no permutating 1-matrix, where projection is same as
base, ZenMatrix generates a permutating mapping with blocksize 16 a
matrix with only one 1 per row and column (rest is 0) to change position
inside block and value offset.

<https://area23.at/net/Crypt/ZenMatrixVisualize.aspx>\

![[]{#fig:ZenMatrixVisualize label="fig:ZenMatrixVisualize"}ZenMatrix
Visualize](./2026-01-25_ZenMatrixVisualize.png){#fig:ZenMatrixVisualize
width="70%"}

   x    x0   x1   x2   x3   x4   x5   x6   x7   x8   x9   xA   xB   xC   xD   xE   xF  
  ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- --
   x0   1    0    0    0    0    0    0    0    0    0    0    0    0    0    0    0   
   x1   0    1    0    0    0    0    0    0    0    0    0    0    0    0    0    0   
   x2   0    0    1    0    0    0    0    0    0    0    0    0    0    0    0    0   
   x3   0    0    0    1    0    0    0    0    0    0    0    0    0    0    0    0   
   x4   0    0    0    0    1    0    0    0    0    0    0    0    0    0    0    0   
   x5   0    0    0    0    0    1    0    0    0    0    0    0    0    0    0    0   
   x6   0    0    0    0    0    0    1    0    0    0    0    0    0    0    0    0   
   x7   0    0    0    0    0    0    0    1    0    0    0    0    0    0    0    0   
   x8   0    0    0    0    0    0    0    0    1    0    0    0    0    0    0    0   
   x9   0    0    0    0    0    0    0    0    0    1    0    0    0    0    0    0   
   xA   0    0    0    0    0    0    0    0    0    0    1    0    0    0    0    0   
   xB   0    0    0    0    0    0    0    0    0    0    0    1    0    0    0    0   
   xC   0    0    0    0    0    0    0    0    0    0    0    0    1    0    0    0   
   xD   0    0    0    0    0    0    0    0    0    0    0    0    0    1    0    0   
   xE   0    0    0    0    0    0    0    0    0    0    0    0    0    0    1    0   
   xF   0    0    0    0    0    0    0    0    0    0    0    0    0    0    0    1   

When entering he@cqrxs.eu with hash empty and not fully symmetric
checked, the matrix will look like this:\

   x    x0   x1   x2   x3   x4   x5   x6   x7   x8   x9   xA   xB   xC   xD   xE   xF   Mx
  ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ----
   x0   0    0    0    0    0    0    0    0    1    0    0    0    0    0    0    0    8
   x1   0    0    0    0    0    1    0    0    0    0    0    0    0    0    0    0    5
   x2   1    0    0    0    0    0    0    0    0    0    0    0    0    0    0    0    0
   x3   0    0    0    0    0    0    0    0    0    0    1    0    0    0    0    0    b
   x4   0    1    0    0    0    0    0    0    0    0    0    0    0    0    0    0    1
   x5   0    0    1    0    0    0    0    0    0    0    0    0    0    0    0    0    2
   x6   0    0    0    0    0    0    0    0    0    1    0    0    0    0    0    0    9
   x7   0    0    0    1    0    0    0    0    0    0    0    0    0    0    0    0    3
   x8   0    0    0    0    0    0    0    0    0    0    0    0    0    0    1    0    e
   x9   0    0    0    0    0    0    0    0    0    0    0    0    0    1    0    0    d
   xA   0    0    0    0    0    0    1    0    0    0    0    0    0    0    0    0    6
   xB   0    0    0    0    0    0    0    1    0    0    0    0    0    0    0    0    7
   xC   0    0    0    0    1    0    0    0    0    0    0    0    0    0    0    0    4
   xD   0    0    0    0    0    0    0    0    0    0    0    0    0    0    0    1    f
   xE   0    0    0    0    0    0    0    0    0    0    1    0    0    0    0    0    a
   xF   1    0    0    0    0    0    0    0    0    0    0    0    1    0    0    0    c

![[]{#fig:ZenMatrix_WinForm label="fig:ZenMatrix_WinForm"}ZenMatrix
WinForm](./2026-11-01_ZenMatrix.png){#fig:ZenMatrix_WinForm width="80%"}

## StreamCiphers

A stream cipher is a symmetric key cipher where plaintext digits are
combined with a pseudorandom cipher digit stream (keystream). In a
stream cipher, each plaintext digit is encrypted one at a time with the
corresponding digit of the keystream, to give a digit of the ciphertext
stream.

### StreamCiphers provided by CryptPipe

- ChaCha20, ChaCha7539, XChaCha20

- ISAAC

- HC128, HC256

- RC4

- [Salsa20](https://en.wikipedia.org/wiki/Salsa20#ChaCha_variant),
  XSalsa20

- Vmpc, VmpcKsa3

![StreamCipherAbstraction](./StreamCipherx.png){#fig:placeholder
width="60%"}

## AEAD Ciphers

[AEAD Authenticated
encryption](https://en.wikipedia.org/wiki/Authenticated_encryption)

![AEAD Cipher
Variants](./2026-12-12_AEAD_CIpher_Variants.png){#fig:placeholder
width="75%"}

### AEADCiphers provided by CryptPipe

- AesCcm

- [AesGcm](https://en.wikipedia.org/wiki/Galois/Counter_Mode)

- Ascon

- [AsconAEAD128](https://ascon.isec.tugraz.at/specification.htm)

- [ChaCha20-Poly1305](https://en.wikipedia.org/wiki/ChaCha20-Poly1305)

### ChaCha20-Poly1305

ChaCha20-Poly1305 is an [authenticated encryption with associated data
(AEAD)](https://en.wikipedia.org/wiki/Authenticated_encryption)
algorithm, that combines the
[ChaCha20](https://en.wikipedia.org/wiki/Salsa20#ChaCha_variant) stream
cipher with the message authentication code.\[1\] It has fast software
performance, and, without hardware acceleration, is usually faster than
[AES-GCM](https://en.wikipedia.org/wiki/Galois/Counter_Mode).

![Enter Caption](./ChaCha20-Poly1305.png){#fig:placeholder width="60%"}

## Wrap Ciphers

### Wrap Ciphers provided by CryptPipe

- AesWrapPad

- Des3Wrap

- [Rfc3394Wrap](https://github.com/heinrichelsigan/CryptPipe/blob/main/C%23/EU.CqrXs/Crypt/Cipher/Wrap/Rfc3394Wrap.cs)
  with SkipJack (you can try every other sym. block cifre),

- SeedWrap

# About

## Most older implementation of blockcipher algorithms broke on a lot of 0 byte inside

Most older implementation of blockciphe algorithms broke, when you fill
a \> 2x BLOCKSIZE (byte)0 inside a text or some other file. You can
generate such a NULL block with linux dd:

::: small
    sudo nice -n -17 dd if=/dev/zero of=/mnt/h/zeros.txt bs=4k  count=64
:::

That is why we have added a gzip, bzip2, zip before to compress illegal
character blocks inside the file to encrypt.

## Good luck!

We hope you find PermAgainCrypt useful, and good luck. To contact me,
use the contacts at <https://heinrichelsigan.area23.at>.
