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
//------------------------


public class WindowlessRun{

  //[Main]
  //-------------------------------------------------------------------------------------------------------------------------
	public static void Main(String[] args){


	  //[NEW STRUCTURE!!]
	  /*

		- arg[0]:  C:// or Http(s)  Link Passed to be processed

		- arg[1]: (Y/N) - if [Y] Will execute all links within a certain LinkFolder (respecting the  'days of the week' specified by each Link) [Used in Args of Desktop Shortcuts]
						  if [N] Will Open whatever link has been passed (as one instance)

	  */


	  //[Return Case]
		if( !(args.Length > 0)){ return; }


	  //[Open ONE Link]
		if(args[1] == "N"){ Console.WriteLine("OPENING LINK!!: " + args[0]); OpenLink(args[0]); }


//[TO DO!!]
//	Finish the branch below for processing all links passed!

	  //[Open ALL Links in a LinkFolder]
		else if(args[1] == "Y"){

		  //Open the specified LinkFolder 
		  //	(check if it exists first)
			if(File.Exists(args[0])){

			  //Access all lines of the file (past starting index 0) & Open/Process the link via our method
				string[] allLinks = File.ReadAllLines(args[0]);


			  //[TEST!!]: Open the first link
				OpenLink(allLinks[1].Split('\t')[0]);



			  //[DEBUG!!]
				//File.WriteAllText("HelloTest.txt", $"LinkFolder Exists\nWe would start to open every link now: {args[0]}\n");

			}

		}

	}
  //-------------------------------------------------------------------------------------------------------------------------


  //[Methods]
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
