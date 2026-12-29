#!/bin/sh

echo "setting JAVACFLAGS bouncy castle jar and MYCLASSPATH"
JAVAFLAGS=--enable-native-access=ALL-UNNAMED
JAVACFLAGS=-Xlint:unchecked -Xlint:deprecation
EXTJAR=bcprov-jdk18on-1.87.jar:bcpkix-jdk18on-1.87.jar:commons-compress-1.28.0.jar:commons-io-2.22.0.jar
# CLASSPATH = %CLASSPATH%;C:/Users/heinrich.elsigan/.jdks/openjdk-25/lib
MYCLASSPATH="$CLASSPATH:./:./$EXTJAR:./eu/cqrxs/:./eu/cqrxs/net/:./eu/cqrxs/util/:./eu/cqrxs/zip/:./eu/cqrxs/crypt/:./eu/cqrxs/crypt/encoding/:./eu/cqrxs/crypt/cipher/:./eu/cqrxs/crypt/cipher/block/:./eu/cqrxs/crypt/cipher/asymmetric/:./eu/cqrxs/crypt/cipher/aead/:./eu/cqrxs/crypt/cipher/wrap/:./eu/cqrxs/crypt/hash/:./eu/cqrxs/console/:./eu/cqrxs/gui/:."

echo "$0: cleaning classes from last build in eu/cqrxs/ eu/cqrxs/cqrframe/ eu/cqrxs/gui/ "
echo -n "$0: rm -f "
for fc in $(find -iname '*.class' -ipath './eu/cqrxs*') ; do
    echo -n "$fc " ;
    rm -f $fc
done

echo "$0: compiling now with javac CqrJd: "
for fj in $(find -iname '*.java' -ipath './eu/cqrxs*') ; do
    echo -n "$fj ";
done

javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/util/CException.java eu/cqrxs/util/NotImplementedError.java eu/cqrxs/util/Constants.java eu/cqrxs/util/Fortune.java eu/cqrxs/util/DbgWriter.java eu/cqrxs/gui/ImageHelper.java eu/cqrxs/util/StringComparer.java  eu/cqrxs/util/CFormatException.java eu/cqrxs/util/CStreamExhausted.java 
	
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/encoding/uu/CEFormatException.java eu/cqrxs/crypt/encoding/uu/CEStreamExhausted.java eu/cqrxs/crypt/encoding/uu/CharacterDecoder.java eu/cqrxs/crypt/encoding/uu/CharacterEncoder.java  eu/cqrxs/crypt/encoding/uu/UUDecoder.java  eu/cqrxs/crypt/encoding/uu/UUEncoder.java eu/cqrxs/crypt/encoding/EnDeCodeHelper.java eu/cqrxs/crypt/encoding/EncodeEnum.java eu/cqrxs/crypt/encoding/IEncodable.java  eu/cqrxs/crypt/encoding/Base16Coder.java eu/cqrxs/crypt/encoding/Hex16Coder.java eu/cqrxs/crypt/encoding/Hex32Coder.java eu/cqrxs/crypt/encoding/Base64Coder.java eu/cqrxs/crypt/encoding/Hex64Coder.java  eu/cqrxs/crypt/encoding/UuCoder.java eu/cqrxs/crypt/encoding/XxEncoder.java eu/cqrxs/crypt/encoding/Ascii85Coder.java
	
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/CipherEnum.java eu/cqrxs/crypt/cipher/CipherPipe.java eu/cqrxs/crypt/cipher/SecureCipherPipe.java eu/cqrxs/crypt/cipher/CryptHelper.java eu/cqrxs/crypt/cipher/CryptParams.java eu/cqrxs/crypt/cipher/block/CryptBounceCastle.java eu/cqrxs/crypt/cipher/block/BlockCipherBC.java eu/cqrxs/crypt/cipher/stream/StreamCipherBC.java eu/cqrxs/crypt/cipher/block/ZenMatrix.java  eu/cqrxs/crypt/cipher/block/ZenMatrix2.java  eu/cqrxs/crypt/cipher/block/ZenMatrix3.java  
	
# javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/asymmetric/RsaCipher.java 
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/aead/*.java
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/wrap/WrapCipher.java 

javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/hash/KeyHash.java eu/cqrxs/crypt/hash/OpenBSDCrypt.java eu/cqrxs/crypt/hash/BCrypt.java eu/cqrxs/crypt/hash/SCrypt.java  eu/cqrxs/crypt/hash/MD5.java eu/cqrxs/crypt/hash/Sha256.java eu/cqrxs/crypt/hash/Sha512.java 
	
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/zip/GZ.java eu/cqrxs/zip/BZ2.java eu/cqrxs/zip/WZ.java eu/cqrxs/zip/ZipType.java eu/cqrxs/util/Fortune.java

javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/gui/DropPanel.java eu/cqrxs/gui/CqrJDialog.java eu/cqrxs/gui/CqrJdFrame.java eu/cqrxs/gui/CqrJFrameSimple.java
	
javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/console/OptEnum.java eu/cqrxs/console/CryptConsole.java 
	
echo "build finished"
sleep 1

echo "building eu.cqrxs.jar " 
jar --create --file CryptPipe.jar --main-class eu.cqrxs.gui.CqrJdFrame --manifest=META-INF/MANIFEST.MF @classes.list
echo "found: `ls -a CryptPipe.jar eu.cqrxs.jar`" 
sleep 1

echo "launching eu/cqrxs/gui/CqrJdFrame.java"
java --enable-native-access=ALL-UNNAMED -cp $MYCLASSPATH eu/cqrxs/gui/CqrJdFrame.java --verbose

