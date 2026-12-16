@echo off

REM [Author]: John Bostater

REM [Creation Date]: 11/10/26

REM 	This script must be in the same dir as  [finalCompile.bat]


REM [Make data if it DNE]
if not exist "data-Backup" mkdir "data-Backup"


REM [Save the LinkFolder AppData before we delete it]
xcopy "C:\Users\%USERNAME%\AppData\Local\LinkManager\LinkFolders" "LinkFolder-Backup" /E /I /Y >nul
xcopy "C:\Users\%USERNAME%\AppData\Local\LinkManager\data" "data-Backup" /E /I /Y >nul

REM Delete old Release Zip file
del LinkManager-Release.zip

REM Call the Old version of the uninstall script
call src\OldUninstall.bat
