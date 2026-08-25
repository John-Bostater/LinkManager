@echo off

REM [Author]: John Bostater

REM [Date]: 7/24/26

REM [Description]: Uninstall the program & all of it's data


REM Delete Application files & folder relating to the program  (if it exists)
if exist "C:\Users\%USERNAME%\AppData\Local\LinkManager" (

	REM Delete the Application Folder
	rmdir /s /q "C:\Users\%USERNAME%\AppData\Local\LinkManager"


REM Might have to update this to delete all the dirs within LinkManager first before deleting the dir  LinkManager  itself?
REM		this is because this script is contained within the  LinkManager  directory
REM			we also want to be able to call this script from the LinkManager.exe (Main program)


	REM Delete/Self-Destruct this batch script
	REM del "%~f0"
)
