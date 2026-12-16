@echo off

REM [Author]: John Bostater

REM [Date]: 7/24/26

REM [Description]: Uninstall the program & all of it's data


REM Delete Application files & folder relating to the program  (if it exists)
if exist "C:\Users\%USERNAME%\AppData\Local\LinkManager" (

	REM Delete the Application Folder
	rmdir /s /q "C:\Users\%USERNAME%\AppData\Local\LinkManager"


	REM Delete the Desktop Shortcut  (if one exists)
	if exist "C:\Users\%USERNAME%\OneDrive\Desktop\LinkManager.lnk" (

		REM Delete the Application Folder
		del "C:\Users\%USERNAME%\OneDrive\Desktop\LinkManager.lnk"

	)


	REM Create a new Batch Script that we will call, it will be placed outside of the directory this script is within (Release)
	REM 	Delete the directory & it's contents ONLY if it is named Release
	REM 		Then Delete/Self-Destruct the Batch script
	(
		echo @echo off
		echo rmdir /s /q "%%~dp0LinkManager-Release"
		echo del "%%~f0"

	) > ..\FinalRemoval.bat


	REM Leave the current Directory (allows us to delete Release Dir without permission issues)
	cd ..

	REM Call the final removal Batch Script we created
	call FinalRemoval.bat

	REM Exit the script
	exit
)