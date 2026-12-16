/*
[Author]: John Bostater

[Creation Date]: 7/7/26


[Description]:

	Create the  LinkManager  folder under:  C:\Users\{Environment.UserName}\AppData\Local\

	Install (i.e. Unzip & Move) the Program Executables/other files & folders into:  C:\Users\{Environment.UserName}\AppData\Local\LinkManager

	Create a Desktop Shortcut for:  LinkManager.exe  within the user's desktop


	THE  .exe  OF THIS PROGRAM WILL BE PACKAGED AS SUCH:


	- Files Within LinkManager.zip the user has installed from GitHub

		Install.exe
		LinkManager.zip

*/



//[Packages]
//--------------------------
using System;
using System.Diagnostics;
using System.IO;
using System.IO.Compression;
//--------------------------


public class InstallLinkManager{


  //[Main/Driver]
		static void Main(){

			//Local AppData path
				string zipDestinationPath = $@"C:\Users\{Environment.UserName}\AppData\Local\";


			//Unzip the LinkManager.Zip and move it's content to AppData\Local  if it does not already exist
			//	(*i.e. place it under  \AppData\Local\)
				if(!Directory.Exists(zipDestinationPath+@"\LinkManager")){

					//Unzip the Program's Folder and move it to AppData\Local\
						ZipFile.ExtractToDirectory("LinkManager.zip", zipDestinationPath);
					

					//Create a Shortcut for the Application on the Desktop via:  CreateShortcut.exe 
					//	{this can create the main .exe(s) shorcut as well as the LinkFolder shortcuts to open All links within a folder on a double-click}
						
					//Create a new shell
						Type shellType = Type.GetTypeFromProgID("WScript.Shell");
							dynamic shell = Activator.CreateInstance(shellType);

					//[Create the Shortcut on the user's Desktop]
						dynamic programShortcut = shell.CreateShortcut($@"C:\Users\{Environment.UserName}\OneDrive\Desktop\LinkManager.lnk");


					//[Target Executable: LinkManager.exe]
						programShortcut.TargetPath =  $@"C:\Users\{Environment.UserName}\AppData\Local\LinkManager\LinkManager.exe";
							programShortcut.WorkingDirectory = $@"C:\Users\{Environment.UserName}\AppData\Local\LinkManager\executables";


					//[Save the Shortcut]
						programShortcut.Save();

				}


			//Run the Application after you have installed it (use the shortcut reference since it handles path issues)
				Process.Start(new ProcessStartInfo{
					
					//Define the process to start
						FileName = $@"C:\Users\{Environment.UserName}\OneDrive\Desktop\LinkManager.lnk",
							UseShellExecute = true

				});

		}

}