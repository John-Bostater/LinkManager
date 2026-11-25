@echo off


REM [Author]: John Bostater

REM [Date]: 9/9/26

REM [Description]: Make the program as an executable  [This file resides in the Dir outside of  src]


REM [Link to JavaFX-SDK & JMOD Download(s)]:

REM		https://gluonhq.com/products/javafx/    [SDK DOWNLOAD, JMOD can be found here too!]

REM		https://download2.gluonhq.com/openjfx/22.0.1/openjfx-22.0.1_windows-x64_bin-jmods.zip    [22.0.1 JMOD DOWNLOAD]

REM (For compilation I used [JavaFX-SDK 22.0.1] but newer SDK & JMOD versions should be able to compile this program & make it work too.)




REM Call Batch Scripts
call Clear.bat
call compileAllExecutables.bat


REM Create the Directory for binary Java Files (if it DNE already)
if not exist bin mkdir bin


REM Change Directory to src
cd src


REM Copy the updated styles sheet & README to their respective folders
copy Styles.css ..\bin\Styles.css >nul
copy ..\README.md ..\info\README.md >nul


REM Create Class(s)/Object(s) of specified .java file(s), place into [bin] of LinkManager
javac -Xlint:unchecked -Xlint:deprecation --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -d "C:\Users\%USERNAME%\CodingWorkSpace\LinkManager\bin" Main.java

REM Go back one directory
cd ..

REM Create Directory based on their existence
if not exist executables mkdir executables
if not exist data mkdir data


REM Compile Java source files
javac --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -d bin src\*.java


REM Create the application JAR
if not exist dist mkdir dist
jar --create --file dist\LinkManager.jar --main-class=Main -C bin .


REM Create a self-contained Java runtime with JavaFX modules
jlink ^
 --module-path "%JAVA_HOME%\jmods;C:\Users\%USERNAME%\Downloads\javafx-jmods-22.0.1" ^
 --add-modules javafx.controls,javafx.fxml,javafx.media ^
 --output runtime

REM Package the application using the bundled runtime
REM No --dest: output is created in the current working directory
jpackage ^
 --type app-image ^
 --name LinkManager ^
 --input dist ^
 --main-jar LinkManager.jar ^
 --main-class Main ^
 --runtime-image runtime


REM [Copy Files & Folders to Program Dir]
xcopy executables LinkManager\executables /E /I >nul
xcopy dist LinkManager\dist /E /I >nul
xcopy data LinkManager\data /E /I >nul
xcopy tutorials LinkManager\tutorials /E /I >nul
xcopy info LinkManager\info /E /I >nul
mkdir LinkManager\LinkFolders >nul


REM [Zip the Program Dir]
tar -a -c -f "LinkManager.zip" "LinkManager" 

REM [Zip the Release]
tar -a -c -f "Release.zip" -C "executables" "Install.exe" -C "..\src" "Uninstall.bat" -C ".." "LinkManager.zip"

REM [Clear old Zips & Dirs]
del /Q "LinkManager.zip" & rmdir /S /Q "LinkManager"
del /Q "info\\README.md"

REM Clear/Remove the [bin] directory (temp)
rmdir /s /q bin
rmdir /s /q runtime
rmdir /s /q data

REM Closing Statement
echo Program successfully compiled!

REM Call the script to Unrelease & run our  'final' compilation  (look for JVM  &  other  .exe  errors)
call runRelease

REM Print the time of Release
echo Time of release %TIME%
