@echo off 


REM [Author]: John Bostater

REM [Creation Date]: 10/20/26

REM [Description]:
REM	 Unzip  Release.zip  & then run   Release\Install.exe   then move LinkFolders from  [LinkFolder-Backup] to  [AppData\LinkManager\LinkFolders]
REM		Finally move  data  from  [data-Backup]  to  [AppData\LinkManager\LinkFolders]


REM Create the Release Directory
if not exist Release mkdir Release


REM Unzip Release.zip  (if it exists)
tar -xf "Release.zip" -C "Release"


REM Run:  Install.exe
cd Release
call Install.exe
cd ..


REM Move personal data into  AppData
xcopy "LinkFolder-Backup" "C:\Users\%USERNAME%\AppData\Local\LinkManager\LinkFolders" /E /I /Y >nul
xcopy "data-Backup" "C:\Users\%USERNAME%\AppData\Local\LinkManager\data" /E /I /Y >nul

REM [Statement]
echo Unzipping and running