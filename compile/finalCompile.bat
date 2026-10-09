@echo off


REM [Author]: John Bostater

REM [Date]: 9/9/26

REM [Description]: Make the program as an executable  [This file resides in the Dir outside of  src]


call Clear.bat

call compileAllExecutables.bat

REM Create the Directory for binary Java Files (if it DNE already)
if not exist bin mkdir bin

REM Change Directory to src
cd src


REM Copy the updated styles sheet to the bin folder
copy Styles.css ..\bin\Styles.css >nul


REM Create Class(s)/Object(s) of specified .java file(s), place into [bin] of LinkManager
javac -Xlint:unchecked -Xlint:deprecation --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml -d "C:\Users\%USERNAME%\CodingWorkSpace\LinkManager\bin" Main.java

   
REM Navigate to the bin directory/folder  {Assuming we are in \src}
cd .. & cd bin

REM Finish creating and run the program
REM java --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml -verbose:gc Main

cd ..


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


REM Clear/Remove the [bin] directory (temp)
rmdir /s /q bin