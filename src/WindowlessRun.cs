/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:

  Start links without making a terminal appear. (Just gives it a cleaner look)
	This file should be compiled as a windows exe using:	/t:winexe


  A true windowless run can be acheived by creating a  .lnk 
	The .lnk for this program will run with the command arg relating to the folder name & what link(s) we would like to run

*/


//[Libraries]
//------------------------
using System;
using System.IO;
using System.Diagnostics;
using System.Text.Json;
//------------------------


public class WindowlessRun{

  //[Main]
  //-------------------------------------------------------------------------------------------------------------------------
	public static void Main(String[] args){

	  // args  will be used to specify what [LinkFolder] we will be opening all, some, or one of the links from
	  //
	  //	arg #0:	The folder number or name we would like to open one, some, or all the links within
	  //				'LinkFolder(s)' can/will be found within:  C:\\Users\\<username>\\AppData\\LinkManager\\LinkFolders
	  //
	  //	arg #1:	One of three chars  "A" == Open all Links	"S" = Open some links   "O": Open 1 link
	  //
	  //	arg #2-n: Number corresponding to the saved link the user would like to open/run  ONLY PROCESS IF   "S"   is given


	  //Load the JSON data of the 'LinkFolder' name given in:  arg[0]
		JsonDocument linkFolderJSON = JsonDocument.Parse( File.ReadAllText(args[0]) );



	  //[DEBUG!!]
		Console.WriteLine($"JSON DATA: {linkFolderJSON.RootElement.GetProperty("name").GetString()}");

	  //Iterate & open either All Links, SOME Links, or ONE link	
	  //  This is based on the state of arg #1 either:  A  S  O:	arg[1]
		//Code here...

	}
  //-------------------------------------------------------------------------------------------------------------------------


  //[Functions]
  //-------------------------------------------------------------------------------------------------------------------------

	//[Opens a Single Given Link]
	  private static void OpenLink(String givenLink){

		//[Open the Link given]
		  Process.Start(new ProcessStartInfo{

			//[Link Path]
			  FileName = givenLink,

			//[Prevents Terminal from appearing]
			  UseShellExecute = true
		  });

	  }
  //-------------------------------------------------------------------------------------------------------------------------

}
