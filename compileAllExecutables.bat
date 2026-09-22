@echo off


REM [Author]: John Bostater

REM [Creation Date]: 7/24/26

REM [Description]: Make the program as an executable  
REM		This file resides in the Dir outside of [src]



REM Change directory to executables for compilation of all the program files
cd executables


REM [Install]
C:\Users\%USERNAME%\Downloads\Microsoft.CodeDom.Providers.DotNetCompilerPlatform.2.0.1\tools\RoslynLatest\csc.exe /r:System.IO.Compression.FileSystem.dll /t:winexe ..\src\Install.cs

REM [CreateShortcut]
C:\Users\%USERNAME%\Downloads\Microsoft.CodeDom.Providers.DotNetCompilerPlatform.2.0.1\tools\RoslynLatest\csc.exe /t:winexe ..\src\CreateShortcut.cs

REM [WindowLessRun]
C:\Users\%USERNAME%\Downloads\Microsoft.CodeDom.Providers.DotNetCompilerPlatform.2.0.1\tools\RoslynLatest\csc.exe /t:winexe ..\src\WindowlessRun.cs


REM Move back to where we were
cd ..
