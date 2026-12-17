# 8-staged symmetric crypt cipher pipeline 

An eight staged symmetric cipher crypto pipeline to improve advanced encryption standard based on meta DES, 3DES with P-Box S-Box.

The following image shows you an example of a symmetric cipher **8 staged symmetric cipher encryption pipe** and the corresponding **_inverse_ decryption pipe**.

<img src="https://raw.githubusercontent.com/heinrichelsigan/CryptPipe/refs/heads/main/docu/Crypt_Cipher_Pipeline.png" />

## Full documentation [docu/README.md](https://github.com/heinrichelsigan/CryptPipe/blob/main/docu/README.md)

### Online [latex created PDF help](https://github.com/heinrichelsigan/CryptPipe/blob/main/docu/CryptPipe_or_making_symmetric_BlockCipher_meta_permutating_again.pdf)


### Cloned from https://github.com/heinrichelsigan/PermAgainCrypt



## New approach

Avoid dirty merging of Key and KeyHash, as we did in the past,
go to cipher algorithm in Bouncy Castle with key => key, hash => hash.
Allow empty hashes.

Try to ensure compatibility with pure C libtom (linux, windows):
[libtom.net](https://www.libtom.net/), git [libtom/libtomcrypt](https://github.com/libtom/libtomcrypt) 

Before entering the encryption pipe, the file can be zipped to avoid huge amount of symmetric cipher blocks 
and after exiting the encryption pipe the file can be ascii encoded with base64 mime, uuencode, xxencode or hex16, because symmetric chiphered binary files might lose their block padding.

Implementation is based on my blog article: [Making symmetric cipher encryption meta permutating again](https://area23-at.blogspot.com/2024/04/making-symetric-chiffer-encryption.html),
including the follwing symmetric cipher algorithms:
- [Aes](https://en.wikipedia.org/wiki/Advanced_Encryption_Standard), AesLight, AesNet, [Rijndael](https://en.wikipedia.org/wiki/Advanced_Encryption_Standard)
- [Bruce Schneier's](https://www.schneier.com/) BlowFish, 2-Fish, 3-Fish, 3-Fish-256	
- [Camellia](https://en.wikipedia.org/wiki/Camellia_(cipher)), CamelliaLight
- [Cast5](https://en.wikipedia.org/wiki/CAST-128), Cast6
- [National security agency's](https://nsa.gov) Des, 3-Des, Triple-Des.Net,  [SkipJack](https://en.wikipedia.org/wiki/Skipjack_(cipher))
- [Dstu7624](https://en.wikipedia.org/wiki/Kupyna)
- [Gost28147](https://en.wikipedia.org/wiki/GOST_(block_cipher)), [Idea](https://en.wikipedia.org/wiki/International_Data_Encryption_Algorithm), [Noekeon](https://en.wikipedia.org/wiki/NOEKEON)
- [RC2](https://de.wikipedia.org/wiki/RC2_(Blockchiffre)), [RC5](https://en.wikipedia.org/wiki/RC5)32, RC564, [RC6](https://en.wikipedia.org/wiki/RC6)
- [Seed](https://en.wikipedia.org/wiki/SEED), [SM4](https://en.wikipedia.org/wiki/SM4_(cipher))
- [Serpent](https://en.wikipedia.org/wiki/Serpent_(cipher)), Tnepres
- [Tea](https://de.wikipedia.org/wiki/Tiny_Encryption_Algorithm), [XTea](https://en.wikipedia.org/wiki/XTEA)
- StreamCiphers like [ChaCha20](https://en.wikipedia.org/wiki/Salsa20#ChaCha_variant), [Isaac](https://rosettacode.org/wiki/The_ISAAC_cipher), [RC4](https://en.wikipedia.org/wiki/RC4), [Salsa2ß](https://en.wikipedia.org/wiki/Salsa2), [Vmpc](https://en.wikipedia.org/wiki/Variably_Modified_Permutation_Composition#External_links), ...
- [AeadCiphers](https://en.wikipedia.org/wiki/Authenticated_encryption) experimental like ChaCha20PolyCipher, CcmBlockCipher, GcmBlockCipher, ...
- [Wrap Ciphers](https://cryptologie.net/posts/key-wrapping-and-nonce-misuse-resistance/) like [Rfc3394Wrap](https://github.com/heinrichelsigan/CryptPipe/blob/main/C%23/EU.CqrXs/Crypt/Cipher/Wrap/Rfc3394Wrap.cs) with any SymmetricCipher e.g. SkipJack, Aes also AesWrapPad, Des3Wrap, SeedWrap 
- and my own simplest below average symmetric block cipher alogrithms: ZenMatrix, ZenMatrix2	

<img width="640" height="373" alt="2026-06-12_SymmCipherPipe" src="https://github.com/user-attachments/assets/282ca585-efa1-48da-801f-7db1995b9dc4" />

## C# solution and all projects ported to .NetCore 10
You need since 2025-11-15 Visual Studio 2026 and C# .NetCore 10.0 to compile C# csproj.

## Download

### new releases
https://github.com/heinrichelsigan/CryptPipe/releases

### [cqrxs.eu/download](https://cqrxs.eu/download/)
- Rendundant website is [io.cqrxs.eu/download](https://io.cqrxs.eu/download/)

## WebForm online test:
- [area23.at/net/Crypt/CoolCrypt.aspx](https://area23.at/net/Crypt/CoolCrypt.aspx)
- [cqrxs.eu/net/Crypt/CoolCrypt.aspx](https://cqrxs.eu/net/Crypt/CoolCrypt.aspx)

## Videos
- walk through: https://youtu.be/GX9q1sRx3nE
- https://youtu.be/5J3R1gg-jjA
- https://youtu.be/xpnnrxc2znA
- https://youtu.be/tY2DPsZjbVQ

## Credits
- Great Thanks to [the Legion of the Bouncy Castle](https://www.bouncycastle.org/), git [bcgit](https://github.com/bcgit)
- [libtom.net](https://www.libtom.net/), git [libtom/libtomcrypt](https://github.com/libtom/libtomcrypt) 
- [cryptopp.com](https://cryptopp.com/), git [weidai11/cryptopp](https://github.com/libtom/libtomcrypt) 

## WinFormCore:
<img width="760" alt="image" src="https://raw.githubusercontent.com/heinrichelsigan/PermAgainCrypt/refs/heads/main/docu/PermAgainCrypt_WinForm.gif" />

## Console Application

Console application let you execute cipherpipe as standard console programm. 
options can be set by argument parameters.

```
U:\source\PermAgainCrypt\Deploy\console\x86>EU.CqrXs.Console.exe
Usage:	EU.CqrXs.Console.exe
    -i  | --inFile= | --inText={string|EnviromentVariable} | --inStd    
    -k  | --key=passKey encrypt    
    -H  | --Hash={Blake2xs|BCrypt|CShake|Dstu7564|Hex|MD5|Oct|RipeMD256|SCrypt|Sha256|Sha512|Whirlpool|...}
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
    -e  | --encode={raw|hex16|base16|hex32|base32|hex64|base64|uu|xx|ascii85}
        |   default: base64
    -M  | --mode={CBC|CFB|ECB} 
        |   default: ECB
    -D  | --Decrypt [ = Inverse_Pipe_Direction ]  
    -S  | --secureCipher (uses SecureCipherPipe with always GZip, Base64 and different hashes in every pipe stage)
    -o  | --outFile= | --outText=EnviromentVariable | --outStd            
    -V  | --verbose 
    -?  | --gethelp


Examples: 

    EU.CqrXs.Console.exe -i=.\README.MD -e=base16 -o=.\README_MD.base16
    EU.CqrXs.Console.exe -D  -i=.\README_MD.base16 -e=base16 -o=.\READ_MD.txt

    EU.CqrXs.Console.exe -i=.\README.MD -k=Hallo -z=gzip  -C=BlowFish,Fish2,Fish3 -e=base64 -o=.\README.MD.gz.BfF.base64
    EU.CqrXs.Console.exe -D -i=.\README.MD.gz.BfF.base64 -e=base64 -C=BlowFish,Fish2,Fish3 -p=Hallo -z=gzip -o=.\READ_GUNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -z=bz -k=heinrichelsigan.area23.at -H=Whirlpool -e=hex32 -o=.\README.MD.Whirlpool.bz.Hex32
    EU.CqrXs.Console.exe -D -i=.\README.MD.Whirlpool.bz.Hex32 -e=hex32 -k=heinrichelsigan.area23.at -H=Whirlpool -z=bz -o=.\READ_BUNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -z=zip -k=io.cqrxs.eu -C=Aes,Blowfish,Des3,Fish2,Fish3,Seed,Serpent,SM4 -H=SCrypt -e=uu -o=.\README.MD.SCrypt.zip.uu
    EU.CqrXs.Console.exe -D -i=.\README.MD.SCrypt.zip.uu -e=uu -k=io.cqrxs.eu -C=Aes,Blowfish,Des3,Fish2,Fish3,Seed,Serpent,SM4 -H=SCrypt -z=zip -o=.\READ_UNZIP.txt

    EU.CqrXs.Console.exe -i=.\README.MD -S -k=io.cqrxs.eu  -o=.\README.MD.BCrypt.gz.base64
    EU.CqrXs.Console.exe -D -i=.\README.MD.BCrypt.gz.base64 -S -k=io.cqrxs.eu  -o=.\README_SECURE.txt

```

## Spooler Application

*EU.CqrXs.Spooler* is an application to encrypt all plain files in a **In** directory 
or to decrypt all encrypted spooled files in an **Encrypt** directory.

```
EU.CqrXs.Spooler.exe
Usage:	 EU.CqrXs.Spooler 
    /// -i | --InDir={path to incoming dir} 
    /// -o | --OutDir={path to outcoming dir}
    /// -k | --Key=secretKey
    /// -D | --Decrypt 
    /// -M | --mode={CBC|CFB|ECB} default: CFB
    /// -S | --secure
    /// -V | --verbose      // verbose output
    /// -? | --help

Examples:
    ./EU.CqrXs.Spooler -V -M=CFB -k=bar@ba.area23.at -i=./In/ -o=./Encrypt/
    ./EU.CqrXs.Spooler -V -D -M=CFB -k=bar@ba.area23.at -i=./Encrypt/ -o=./Out/

    ./EU.CqrXs.Spooler -V -S -k=jo@io.cqrxs.eu -i=./In/ -o=./Encrypt/
    ./EU.CqrXs.Spooler -V -D -S -k=jo@io.cqrxs.eu -i=./Encrypt/ -o=./Out/
```

# [Java](https://github.com/heinrichelsigan/PermAgainCrypt/tree/main/java)

<img width="800" alt="2026-01-25_javax_swing_JFrame_java" src="https://raw.githubusercontent.com/heinrichelsigan/PermAgainCrypt/refs/heads/main/docu/2026-01-25_javax_swing_JFrame_java.png" />

## Java C# compare encoding / decoding

- BZip2, GZip, Zip, ZenMatrix has **now** *been already* ported by me to java.
- RC564, ZenMatrix2, ZenMatrix3 aren't well implemented by me in java.
- Ascon256 and Xoodyak have currently every replaced by *Oct* and *TupleHash*

<img width="1024" alt="2026-01-27_Screenshot_Java_CSharp" src="https://github.com/user-attachments/assets/411827b4-cb98-48c2-ade1-4692c3fb858f" />

![Peek_2026_01_28_0340](https://github.com/user-attachments/assets/28231520-d5e9-4eac-8673-f41c227d4870)


# [Android](https://github.com/heinrichelsigan/PermAgainCrypt/tree/main/android)

## [YouTube Video of apk](https://youtube.com/shorts/Rbm7J4jz9OI) 

<img width="360" height="800" alt="Android .apk App" src="https://github.com/heinrichelsigan/CryptPipe/blob/main/docu/2025-11-20_android.png?raw=true" />

