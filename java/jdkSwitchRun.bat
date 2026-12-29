@echo off

:initial
if "%1"=="coretto" goto coretto
if "%1"=="Coretto" goto coretto
if "%1"=="amazon" goto coretto
if "%1"=="Amazon" goto coretto
if "%1"=="MicrosoftJDK" goto msjdk
if "%1"=="MICROSOFTJDK" goto msjdk
if "%1"=="microsoftjdk" goto msjdk
if "%1"=="Microsoft" goto msjdk
if "%1"=="microsoft" goto msjdk
if "%1"=="MSJDK" goto msjdk
if "%1"=="semeru" goto semeru
if "%1"=="Semeru" goto semeru
if "%1"=="SEMERU" goto semeru
if "%1"=="ibm" goto semeru
if "%1"=="IBM" goto semeru
if "%1"=="jetbrains" goto jetbrains
if "%1"=="JetBrains" goto jetbrains
if "%1"=="JETBRAINS" goto jetbrains
if "%1"=="jbr" goto jetbrains
if "%1"=="JBR" goto jetbrains
if "%1"=="yourjdk" goto yourjdk
if "%1"=="YourJdk" goto yourjdk
if "%1"=="YOURJDK" goto yourjdk
if "%1"=="openjdk" goto openjdk
if "%1"=="OpenJDK" goto openjdk
if "%1"=="OPENJDK" goto openjdk
if "%1"=="del" goto del
if "%1"=="DEL" goto del
if "%1"=="delete" goto del
if "%1"=="Delete" goto del
if "%1"=="sdelete" goto :del
^if "%1"=="SDelete" goto :del
goto yourjdk

:coretto
echo "Amazon Coretto JDK added to Path and CLASSPATH"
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

:yourjdk
echo "YOURJDK %YOURJDK% is set"
if "%CLASSPATH%" == "" goto openjdk
echo "ClassPath: %CLASSPATH%"
goto bouncycastle

:openjdk
echo "Orcacle OpenJDK added to Path and CLASSPATH"
set Path=%Path%;%USERPROFILE%\.jdks\openjdk-26\bin
set CLASSPATH=%CLASSPATH%;%USERPROFILE%\.jdks\openjdk-26\lib
goto bouncycastle

:del
echo "cleaning classes from last build in eu/cqrxs/* by exec: del /s /f /q *.class"
del /s /f /q *.class
goto ende

:bouncycastle
echo Setting bouncy-castle jar and MYCLASSPATH
set EXTJAR=bcprov-jdk18on-1.87.jar;bcpkix-jdk18on-1.87.jar;commons-compress-1.28.0.jar;commons-io-2.22.0.jar;junit-4.13.2.jar
set MYCLASSPATH=%CLASSPATH%;.\;.\%EXTJAR%;.\eu\cqrxs\;.\eu\cqrxs\gui\;.\eu\cqrxs\net\;eu\cqrxs\net\addr\;.\eu\cqrxs\util\;.\eu\cqrxs\crypt\;.\eu\cqrxs\crypt\encoding\;.\eu\cqrxs\crypt\cipher\;.\eu\cqrxs\crypt\cipher\aead\;.\eu\cqrxs\crypt\cipher\block\;.\eu\cqrxs\crypt\cipher\asymmetric\;.\eu\cqrxs\crypt\cipher\wrap\;.\eu\cqrxs\crypt\hash\;	

echo "compiling CqrXs.Eu.* now with javac"

echo "javac.exe -classpath %MYCLASSPATH% -Xlint:deprecation eu\cqrxs\util\CException.java eu\cqrxs\util\NotImplementedError.java eu\cqrxs\util\Constants.java eu\cqrxs\util\DbgWriter.java eu\cqrxs\util\CFormatException.java eu\cqrxs\util\CStreamExhausted.java eu\cqrxs\util\StringComparer.java eu\cqrxs\util\Fortune.java eu\cqrxs\util\ContextLazy.java eu\cqrxs\gui\ImageHelper.java "
javac.exe -classpath %MYCLASSPATH% -Xlint:deprecation eu\cqrxs\util\CException.java eu\cqrxs\util\NotImplementedError.java eu\cqrxs\util\Constants.java eu\cqrxs\util\DbgWriter.java eu\cqrxs\util\CFormatException.java eu\cqrxs\util\CStreamExhausted.java eu\cqrxs\util\StringComparer.java eu\cqrxs\util\Fortune.java eu\cqrxs\util\ContextLazy.java eu\cqrxs\gui\ImageHelper.java 


echo "javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation  eu\cqrxs\crypt\encoding\CharacterDecoder.java eu\cqrxs\crypt\encoding\CharacterEncoder.java  eu\cqrxs\crypt\encoding\UUDecoder.java  eu\cqrxs\crypt\encoding\UUEncoder.java eu\cqrxs\crypt\encoding\EnDeCodeHelper.java  eu\cqrxs\crypt\encoding\EncodeEnum.java eu\cqrxs\crypt\encoding\IEncodable.java  eu\cqrxs\crypt\encoding\Base16Coder.java  eu\cqrxs\crypt\encoding\Hex16Coder.java eu\cqrxs\crypt\encoding\Hex32Coder.java  eu\cqrxs\crypt\encoding\Hex64Coder.java eu\cqrxs\crypt\encoding\Base64Coder.java  eu\cqrxs\crypt\encoding\UuCoder.java eu\cqrxs\crypt\encoding\XxEncoder.java eu\cqrxs\crypt\encoding\Ascii85Coder.java  " 
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation  eu\cqrxs\crypt\encoding\CharacterDecoder.java eu\cqrxs\crypt\encoding\CharacterEncoder.java eu\cqrxs\crypt\encoding\UUDecoder.java eu\cqrxs\crypt\encoding\UUEncoder.java eu\cqrxs\crypt\encoding\EnDeCodeHelper.java eu\cqrxs\crypt\encoding\EncodeEnum.java eu\cqrxs\crypt\encoding\IEncodable.java  eu\cqrxs\crypt\encoding\Base16Coder.java  eu\cqrxs\crypt\encoding\Hex16Coder.java  eu\cqrxs\crypt\encoding\Hex32Coder.java  eu\cqrxs\crypt\encoding\Hex64Coder.java eu\cqrxs\crypt\encoding\Base64Coder.java  eu\cqrxs\crypt\encoding\UuCoder.java eu\cqrxs\crypt\encoding\XxEncoder.java eu\cqrxs\crypt\encoding\UUEncoder.java eu\cqrxs\crypt\encoding\Ascii85Coder.java
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation  eu\cqrxs\crypt\encoding\CharacterDecoder.java eu\cqrxs\crypt\encoding\CharacterEncoder.java eu\cqrxs\crypt\encoding\UUDecoder.java eu\cqrxs\crypt\encoding\UUEncoder.java eu\cqrxs\crypt\encoding\EnDeCodeHelper.java eu\cqrxs\crypt\encoding\EncodeEnum.java eu\cqrxs\crypt\encoding\IEncodable.java  eu\cqrxs\crypt\encoding\Base16Coder.java  eu\cqrxs\crypt\encoding\Hex16Coder.java  eu\cqrxs\crypt\encoding\Hex32Coder.java  eu\cqrxs\crypt\encoding\Hex64Coder.java eu\cqrxs\crypt\encoding\Base64Coder.java  eu\cqrxs\crypt\encoding\UuCoder.java eu\cqrxs\crypt\encoding\XxEncoder.java eu\cqrxs\crypt\encoding\UUEncoder.java eu\cqrxs\crypt\encoding\Ascii85Coder.java

echo "javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\cipher\CipherMode2.java eu\cqrxs\crypt\cipher\CipherEnum.java eu\cqrxs\crypt\cipher\CryptHelper.java"
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\cipher\CipherMode2.java eu\cqrxs\crypt\cipher\CipherEnum.java eu\cqrxs\crypt\cipher\CryptHelper.java

echo "javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation  eu\cqrxs\crypt\cipher\CryptParams.java  eu\cqrxs\crypt\cipher\CipherPipe.java eu\cqrxs\crypt\cipher\SecureCipherPipe.java "
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\cipher\CryptParams.java  eu\cqrxs\crypt\cipher\CipherPipe.java eu\cqrxs\crypt\cipher\SecureCipherPipe.java

echo "javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation  eu\cqrxs\crypt\cipher\block\*.java  eu\cqrxs\crypt\cipher\aead\*.java eu\cqrxs\crypt\cipher\stream\StreamCipherBC.java eu\cqrxs\crypt\cipher\wrap\WrapCipher.java " 
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\cipher\block\*.java  eu\cqrxs\crypt\cipher\aead\*.java eu\cqrxs\crypt\cipher\wrap\WrapCipher.java  eu\cqrxs\crypt\cipher\stream\StreamCipherBC.java

echo "javac.exe  -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\hash\OpenBSDCrypt.java eu\cqrxs\crypt\hash\BCrypt.java eu\cqrxs\crypt\hash\SCrypt.java eu\cqrxs\crypt\hash\MD5.java eu\cqrxs\crypt\hash\Sha256.java  eu\cqrxs\crypt\hash\Sha512.java eu\cqrxs\crypt\hash\KeyHash.java"
javac.exe  -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\crypt\hash\OpenBSDCrypt.java eu\cqrxs\crypt\hash\BCrypt.java eu\cqrxs\crypt\hash\SCrypt.java  eu\cqrxs\crypt\hash\MD5.java eu\cqrxs\crypt\hash\Sha256.java eu\cqrxs\crypt\hash\Sha512.java eu\cqrxs\crypt\hash\KeyHash.java 


echo "javac.exe -classpath %MYCLASSPATH% -Xlint:deprecation eu\cqrxs\zip\GZ.java  eu\cqrxs\zip\ZipType.java"
javac.exe -classpath %MYCLASSPATH% -Xlint:deprecation eu\cqrxs\zip\GZ.java  eu\cqrxs\zip\BZ2.java eu\cqrxs\zip\WZ.java eu\cqrxs\zip\ZipType.java

echo "javac -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu/cqrxs/util/Fortune.java eu/cqrxs/gui/DropPanel.java eu/cqrxs/gui/CqrJDialog.java eu/cqrxs/gui/CqrJdFrame.java eu/cqrxs/gui/CqrJFrameSimple.java "
javac -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu/cqrxs/util/Fortune.java eu/cqrxs/gui/DropPanel.java eu/cqrxs/gui/CqrJDialog.java eu/cqrxs/gui/CqrJdFrame.java eu/cqrxs/gui/CqrJFrameSimple.java

echo "javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\console\OptEnum.java eu\cqrxs\console\CryptConsole.java "
javac.exe -classpath %MYCLASSPATH% -Xlint:unchecked -Xlint:deprecation eu\cqrxs\console\OptEnum.java eu\cqrxs\console\CryptConsole.java 

echo "build finished"

echo "Making jar file CryptPipe.jar"
jar --create --file CryptPipe.jar --main-class eu.cqrxs.gui.CqrJdFrame --manifest=META-INF\MANIFEST.MF  @classes_win.list

echo "starting jar package CryptPipe.jar"
echo "java.exe -jar CryptPipe.jar"
java.exe -jar CryptPipe.jar

:ende

pause
