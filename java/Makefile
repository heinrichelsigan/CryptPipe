#
# Makefile for cqrxs java
# JAVA FLAGS for java runtime
JAVAFLAGS=--enable-native-access=ALL-UNNAMED
# JAVACFLAGS flags for javac compiler
JAVACFLAGS=-Xlint:unchecked -Xlint:deprecation

# EXTJAR="bcpkix-jdk18on-1.86.jar:bcprov-jdk18on-1.86.jar"
EXTJAR="bcpkix-jdk18on-1.87.jar:bcprov-jdk18on-1.87.jar:commons-io-2.22.0.jar:commons-compress-1.28.0.jar:junit-4.13.2.jar"

# MYCLASSPATH local java classpath
MYCLASSPATH="./:./$(EXTJAR):./eu/cqrxs/:./eu/cqrxs/net/:./eu/cqrxs/util/:./eu/cqrxs/zip/:./eu/cqrxs/crypt/:./eu/cqrxs/crypt/encoding/:./eu/cqrxs/crypt/cipher/:./eu/cqrxs/crypt/cipher/block/:./eu/cqrxs/crypt/cipher/asymmetric/:./eu/cqrxs/crypt/cipher/aead/:./eu/cqrxs/crypt/cipher/wrap/:./eu/cqrxs/crypt/hash/:./eu/cqrxs/console/:./eu/cqrxs/gui/:."

default: all

all: cqrxs jar

cqrxs:
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/util/CException.java eu/cqrxs/util/NotImplementedError.java eu/cqrxs/util/Constants.java eu/cqrxs/util/Fortune.java eu/cqrxs/util/DbgWriter.java eu/cqrxs/gui/ImageHelper.java eu/cqrxs/util/StringComparer.java eu\cqrxs\util\CFormatException.java eu\cqrxs\util\CStreamExhausted.java 
	
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/encoding/uu/CEFormatException.java eu/cqrxs/crypt/encoding/uu/CEStreamExhausted.java eu/cqrxs/crypt/encoding/uu/CharacterDecoder.java eu/cqrxs/crypt/encoding/uu/CharacterEncoder.java  eu/cqrxs/crypt/encoding/uu/UUDecoder.java  eu/cqrxs/crypt/encoding/uu/UUEncoder.java eu/cqrxs/crypt/encoding/EnDeCodeHelper.java eu/cqrxs/crypt/encoding/EncodeEnum.java eu/cqrxs/crypt/encoding/IEncodable.java  eu/cqrxs/crypt/encoding/Base16Coder.java eu/cqrxs/crypt/encoding/Hex16Coder.java eu/cqrxs/crypt/encoding/Hex32Coder.java eu/cqrxs/crypt/encoding/Base64Coder.java eu/cqrxs/crypt/encoding/Hex64Coder.java  eu/cqrxs/crypt/encoding/UuCoder.java eu/cqrxs/crypt/encoding/XxEncoder.java eu/cqrxs/crypt/encoding/Ascii85Coder.java
	
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/CipherEnum.java eu/cqrxs/crypt/cipher/CipherPipe.java eu/cqrxs/crypt/cipher/SecureCipherPipe.java eu/cqrxs/crypt/cipher/CryptHelper.java eu/cqrxs/crypt/cipher/CryptParams.java 
	
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/block/CryptBounceCastle.java eu/cqrxs/crypt/cipher/block/BlockCipherBC.java eu/cqrxs/crypt/cipher/block/ZenMatrix.java  eu/cqrxs/crypt/cipher/block/ZenMatrix2.java  eu/cqrxs/crypt/cipher/block/ZenMatrix3.java  
	# javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/asymmetric/RsaCipher.java 
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/stream/StreamCipherBC.java 
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/aead/*.java
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/cipher/wrap/WrapCipher.java 
	

	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/crypt/hash/KeyHash.java eu/cqrxs/crypt/hash/OpenBSDCrypt.java eu/cqrxs/crypt/hash/BCrypt.java eu/cqrxs/crypt/hash/SCrypt.java  eu/cqrxs/crypt/hash/MD5.java eu/cqrxs/crypt/hash/Sha256.java eu/cqrxs/crypt/hash/Sha512.java 
	
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/zip/GZ.java eu/cqrxs/zip/BZ2.java eu/cqrxs/zip/WZ.java eu/cqrxs/zip/ZipType.java eu/cqrxs/util/Fortune.java

	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/gui/DropPanel.java eu/cqrxs/gui/CqrJDialog.java eu/cqrxs/gui/CqrJdFrame.java eu/cqrxs/gui/CqrJFrameSimple.java
	
	javac -classpath $(MYCLASSPATH) $(JAVACFLAGS) eu/cqrxs/console/OptEnum.java eu/cqrxs/console/CryptConsole.java 
	
	echo "build finished"

launch: cqrxs 
	echo "launching eu/cqrxs/gui/CqrJdFrame.java"
	sleep 1
	java $(JAVAFLAGS) -cp $(MYCLASSPATH) eu/cqrxs/gui/CqrJdFrame.java

console: cqrxs
	echo "run eu/cqrxs/console/ConsoleApp"
	sleep 1
	java $(JAVAFLAGS) -cp $(MYCLASSPATH) eu/cqrxs/console/CryptConsole.java 

debug: cqrxs
	echo "launching eu/cqrxs/gui/CqrJdFrame.java --debug"
	sleep 1
	java $(JAVAFLAGS) -cp $(MYCLASSPATH) eu/cqrxs/gui/CqrJdFrame.java --debug

verbose: cqrxs
	echo "launching eu/cqrxs/gui/CqrJdFrame.java --verbose"
	sleep 1
	java $(JAVAFLAGS) -cp $(MYCLASSPATH) eu/cqrxs/gui/CqrJdFrame.java --verbose


jar: cqrxs 
	echo "building eu.cqrxs.jar " 
	jar --create --file CryptPipe.jar --main-class eu.cqrxs.gui.CqrJdFrame --manifest=META-INF/MANIFEST.MF @classes.list

# clean clean CryptPipe classes
clean: 
	echo "cleaning CryptPipe.jar eu.cqrxs.jar and classes from last build in eu/cqrxs/ "
	rm -rf eu/*.class
	rm -rf CryptPipe.jar eu.cqrxs.jar
