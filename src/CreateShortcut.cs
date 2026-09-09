/*
[Author]: John Bostater

[Creation Date]: 7/7/26

[Description]:

	This will create the Desktop icon(s) that the user can click on which will run (WindowlessRun.exe) 
    this will open all the links under the specified 'LinkFolder'

*/


//[Libraries]
//-----------------------
using System;
using System.IO;
//-----------------------


public class CreateShortcut{
	
  //[Main]
    static void Main(String[] args){


//[DEBUG!!]
Console.WriteLine($"Creating Shortcut for: {args[0]}");


      //[Arg #0]: 
      //  This will be the one & only argument proccessed:  create a shortcut for a certain 'LinkFolder' (the LinkFolder's name will be given)
        CreateLinkFolderShortcut(args[0]);
    }


  //['LinkFolder' Shortcut creation]
  //    (Shortcut to the exe: WindowlessRun.exe   passes:  LinkFolder name as arg#0)
    private static void CreateLinkFolderShortcut(String linkFolderPath){

//[NEW!!]

      //Extract the name of the linkfolder
        string linkFolderName = Path.GetFileNameWithoutExtension(linkFolderPath);

      //[DEBUG!!]
        Console.WriteLine("LinkFolder Name: " + linkFolderName);

//*

      //Create a new shell
        Type shellType = Type.GetTypeFromProgID("WScript.Shell");
        dynamic shell = Activator.CreateInstance(shellType);

      //[Create the Shortcut on the user's Desktop]
        dynamic linkManagerShortcut = shell.CreateShortcut($@"C:\Users\{Environment.UserName}\OneDrive\Desktop\{linkFolderName}.lnk");

      //[Target Executable]:  LinkManager.exe   pass args so the program will open
        linkManagerShortcut.TargetPath =  $@"C:\Users\{Environment.UserName}\AppData\Local\LinkManager\executables\WindowlessRun.exe";
        linkManagerShortcut.WorkingDirectory = $@"C:\Users\{Environment.UserName}\AppData\Local\LinkManager\executables";

      //Arguments for the Shortcut (notifies shortcut to open all Links)
        linkManagerShortcut.Arguments = $"{linkFolderPath} Y";

      //Create & set the icon of the Shortcut to be that of the LinkManagers
      //    (or the pixel art: 'Blue WebLink' Icon you were thinking of)
        //linkManagerShortcut.IconLocation = $@"C:\Users\{Environment.UserName}\AppData\Local\LinkManager\bin\LinkManagerIcon.png";


      //[Save the Shortcut]
        linkManagerShortcut.Save();
//*/

    }

}