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

	REM Delete/Self-Destruct this batch script (Complete uninstall)
	del "%~f0"
)
