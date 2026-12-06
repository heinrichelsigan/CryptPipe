#!/usr/bin/bash
#
# console EU.CqrXs.Console starting
# 
echo "$0: staring console EU.CqrXs.Console tests"
echo "$0 deleting README_MD.base16 README.MD.gz.BfF.ascii85 README.MD.Whirlpool.bz.Hex32 README.MD.SCrypt.zip.uu README.MD.BCrypt.zip.xx READ_MD.txt READ_GUNZIP.txt READ_UNZIP.txt READ_BUNZIP.txt README_SYM_BCRYPT_UNZIP.txt"
rm -f README_MD.base16 README.MD.gz.BfF.ascii85 README.MD.Whirlpool.bz.Hex32 README.MD.SCrypt.zip.uu README.MD.BCrypt.zip.xx READ_MD.txt READ_GUNZIP.txt READ_UNZIP.txt READ_BUNZIP.txt README_SYM_BCRYPT_UNZIP.txt

./EU.CqrXs.Console -V -i=./README.MD -e=base16 -o=./README_MD.base16
./EU.CqrXs.Console -V -D  -i=./README_MD.base16 -e=base16 -o=./READ_MD.txt 

./EU.CqrXs.Console -V -i=./README.MD -k=heinrich.elsigan@heinrichelsigan.area23.at  -H=Sha256  -z=gzip  -C=BlowFish,Fish2,Fish3 -e=ascii85 -o=./README.MD.gz.BfF.ascii85
./EU.CqrXs.Console -V -D -i=./README.MD.gz.BfF.ascii85 -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Sha256 -e=ascii85 -C=BlowFish,Fish2,Fish3 -z=gzip -o=./READ_GUNZIP.txt 
 
./EU.CqrXs.Console -V -M=CFB -i=./README.MD -A -z=bz -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Whirlpool -e=hex32 -o=./README.MD.Whirlpool.bz.Hex32 
./EU.CqrXs.Console -V -D -M=CFB -i=./README.MD.Whirlpool.bz.Hex32 -A -e=hex32 -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Whirlpool -z=bz -o=./READ_BUNZIP.txt 

./EU.CqrXs.Console -M=CBC -i=./README.MD  -k=io.cqrxs.eu -H=SCrypt -z=zip -C=Aes,Blowfish,ChaCha.Des3,Fish2,Fish3,RC4,Serpent  -e=uu -o=./README.MD.SCrypt.zip.uu
./EU.CqrXs.Console -D -M=CBC -i=./README.MD.SCrypt.zip.uu -e=uu -k=io.cqrxs.eu -H=SCrypt -z=zip -C=Aes,Blowfish,ChaCha.Des3,Fish2,Fish3,RC4,Serpent   -o=./READ_UNZIP.txt

./EU.CqrXs.Console -i=./README.MD -S -k=io.cqrxs.eu -o=./README.MD.Crypt.gz.base64
./EU.CqrXs.Console -D -i=./README.MD.Crypt.gz.base64 -S -k=io.cqrxs.eu  -o=./README_SECURE.txt


sleep 1
diff  README.MD READ_MD.txt
if [ $? -eq 0 ] ; then 
  echo "diff comparing original with original => encrypted => decrypted [OK]" 
fi
diff  README.MD READ_GUNZIP.txt 
diff  README.MD  READ_BUNZIP.txt
if [ $? -eq 0 ] ; then 
  echo "diff comparing original with original => encrypted => decrypted [OK]" 
fi
diff  README.MD  READ_UNZIP.txt 
diff  README.MD README_SECURE.txt
if [ $? -eq 0 ] ; then 
  echo "diff comparing original with original => encrypted => decrypted [OK]" 
fi
sleep  1
#
# console finished
# 
echo "$0: finished, waiting 30 seconds to close."
sleep 30


