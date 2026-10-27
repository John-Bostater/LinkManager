@echo off 


REM [Author]: John Bostater

REM [Creation Date]: 7/4/26

REM [Description]: Test run of the program using the [bin] directory & the javafx SDK



REM Create the Directory for binary C# Files (if it DNE already)
if not exist executables mkdir executables


REM Recompile all of the executables (in case of any changes or updates)
REM call compileAllExecutables.bat


REM Clear the terminal
cls

REM Create the Directory for binary Java Files (if it DNE already)
if not exist bin mkdir bin

REM Change Directory to src
cd src


REM Copy the updated styles sheet to the bin folder
copy Styles.css ..\bin\Styles.css >nul


REM Create Class(s)/Object(s) of specified .java file(s), place into [bin] of LinkManager
javac -Xlint:unchecked -Xlint:deprecation --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -d "C:\Users\%USERNAME%\CodingWorkSpace\LinkManager\bin" Main.java

   
REM Navigate to the bin directory/folder  {Assuming we are in \src}
cd .. & cd bin


REM [Program Execution W/ Garbage Collection Logs]
REM java -Xlog:gc* --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -verbose:gc Main

REM [Regular Program Execution]
java --module-path "C:\Users\%USERNAME%\Downloads\javafx-sdk-22.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -verbose:gc Main


REM Navigate back to the Main Directory: LinkManager
cd ..

REM Clear/Remove the [bin] directory (temp)
rmdir /s /q bin