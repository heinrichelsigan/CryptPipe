@echo off

echo Staring console EU.CqrXs.Console.exe tests
echo deleting README_MD.base16 README.MD.gz.BfF.ascii85 README.MD.Whirlpool.bz.Hex32 README.MD.SCrypt.zip.uu README.MD.BCrypt.zip.xx READ_MD.txt READ_GUNZIP.txt READ_UNZIP.txt READ_BUNZIP.txt README_SYM_BCRYPT_UNZIP.txt

del /q README_MD.base16 README.MD.gz.BfF.ascii85 README.MD.Whirlpool.bz.Hex32 README.MD.SCrypt.zip.uu README.MD.BCrypt.zip.xx READ_MD.txt READ_GUNZIP.txt READ_UNZIP.txt READ_BUNZIP.txt README_SYM_BCRYPT_UNZIP.txt
@echo on

EU.CqrXs.Console.exe -V -i=.\README.MD -e=base16 -o=.\README_MD.base16 
EU.CqrXs.Console.exe -V -D  -i=.\README_MD.base16 -e=base16 -o=.\READ_MD.txt 

EU.CqrXs.Console.exe -V -i=.\README.MD -k=heinrich.elsigan@heinrichelsigan.area23.at  -H=Sha256  -z=gzip  -C=BlowFish,Fish2,Fish3 -e=ascii85 -o=.\README.MD.gz.BfF.ascii85
EU.CqrXs.Console.exe -V -D -i=.\README.MD.gz.BfF.ascii85 -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Sha256 -e=ascii85 -C=BlowFish,Fish2,Fish3 -z=gzip -o=.\READ_GUNZIP.txt 
 
EU.CqrXs.Console.exe -V -M=CFB -i=.\README.MD -A -z=bz -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Whirlpool -e=hex32 -o=.\README.MD.Whirlpool.bz.Hex32 
EU.CqrXs.Console.exe -V -D -M=CFB -i=.\README.MD.Whirlpool.bz.Hex32 -A -e=hex32 -k=heinrich.elsigan@heinrichelsigan.area23.at -H=Whirlpool -z=bz -o=.\READ_BUNZIP.txt 

EU.CqrXs.Console.exe -M=CBC -i=.\README.MD  -k=io.cqrxs.eu -H=SCrypt -z=zip -C=Aes,Blowfish,ChaCha.Des3,Fish2,Fish3,RC4,Serpent  -e=uu -o=.\README.MD.SCrypt.zip.uu
EU.CqrXs.Console.exe -D -M=CBC -i=.\README.MD.SCrypt.zip.uu -e=uu -k=io.cqrxs.eu -H=SCrypt -z=zip -C=Aes,Blowfish,ChaCha.Des3,Fish2,Fish3,RC4,Serpent   -o=.\READ_UNZIP.txt

EU.CqrXs.Console.exe -i=.\README.MD -S -k=io.cqrxs.eu -o=.\README.MD.Crypt.gz.base64
EU.CqrXs.Console.exe -D -i=.\README.MD.Crypt.gz.base64 -S -k=io.cqrxs.eu  -o=.\README_SECURE.txt

timeout 1 > NUL
start notepad READ_MD.txt
timeout 1 > NUL
start notepad READ_GUNZIP.txt
start notepad READ_BUNZIP.txt 
timeout 1 > NUL
start notepad READ_UNZIP.txt 
start notepad README_SECURE.txt

echo finished, waiting 30 seconds to close
timeout 30 > NUL
REM pause
