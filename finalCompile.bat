@echo off


REM [Author]: John Bostater

REM [Date]: 9/9/26

REM [Description]: Make the program as an executable  [This file resides in the Dir outside of  src]



call compileAllExecutables.bat

if not exist bin mkdir bin
if not exist dist mkdir dist
if not exist executables mkdir executables

javac --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml -d bin src\*.java

jar --create --file dist\LinkManager.jar --main-class=Main -C bin .

jpackage ^
 --type app-image ^
 --name LinkManager ^
 --input dist ^
 --main-jar LinkManager.jar ^
 --main-class Main ^
 --java-options "--module-path C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" ^
 --java-options "--add-modules javafx.controls,javafx.fxml"



REM [Copy Files to Program Dir]
xcopy executables LinkManager\executables /E /I
xcopy dist LinkManager\dist /E /I
mkdir LinkManager\LinkFolders


REM [Zip the Program Dir]
tar -a -c -f "LinkManager.zip" "LinkManager" 

REM [Zip the Release]
tar -a -c -f "Release.zip" -C "executables" "Install.exe" -C "..\src" "Uninstall.bat" -C ".." "LinkManager.zip"

REM [Clear old Zips & Dirs]
del /Q "LinkManager.zip" & rmdir /S /Q "LinkManager"