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
		if(args[1] == "N"){ OpenLink(args[0]); }


	  //[Open ALL Links in a LinkFolder]
		else if(args[1] == "Y"){

		  //Open the specified LinkFolder 
		  //	(check if it exists first)
			if(File.Exists(args[0])){

			  //Access all lines of the file (past starting index 0) & Open/Process the link via our method
				string[] allLinks = File.ReadAllLines(args[0]);

			  //Gather the current day of the week
				string dayOfTheWeek = DateTime.Now.DayOfWeek.ToString();


//[TO DO!!]
//
//  Be able to execute formatting of  Monday-Morning,  Monday-Afternoon,  Monday-Night, etc.
//
//  Be able to execute formatting of  Monday-Friday  Monday-Friday-Night(s), etc.
//
//	Be able to handle date assignments:  Weekdays  Weekends
//
//	Handle date formatting/execution via:  [a number system]:{0 == sunday, 6 == saturday}  [an array of int(s) for dates] [an array of int(s) for times of day (Morning, Afternoon, Night, etc.)]
//		[a Switch-Case forhandling dates & Time of Day]
//
//
//[Note about formatting]:
//
//	Chunk(s)/Dates will be separated via  '/'  ALWAYS.. There will NEVER be spaces for doing such
//
//		[Mon/Tue/Wed-Fri]   just as valid as   [Mon-Fri]   or   [Weekdays]
//

//[TO DO!!]
//	CHECK IF A LINK (either website)  OR  LOCAL PROCESS  IS ALREADY RUNNING BEFORE WE TRY TO START IT!!
//		(do NOT proceed if it is already running)


//[TO DO!!]
//	If you want to be real fancy, set both the daysToExecute to lowercase as well as the dayOfTheWeek (this way we won't have issues with Capital & Non capital letters clashing)

			  //Process all Links (starting at index: 1  onward) repect the time of day the link is to be executed
				for(short i=1; i < allLinks.Length; i++){


				  //Open the Link if  [Everyday] given 	(default for empty or unentered dates)
					if( allLinks[i].Split('\t')[1].Contains("Everyday") ){ OpenLink(allLinks[i].Split('\t')[0]); }

				  //Else, check the date with today's to see if we are allowed to execute (since:  'Everyday'  is the default)
					else{

					  //Collect all of the dates, parse, execute when there is a match (return) so we don't waste time parsing the rest
						string[] daysToExecute = allLinks[i].Split('\t')[1].Split('/');


					  //Parse all days to execute (OpenLink & Return when we get a match)
						foreach(string dayParsed in daysToExecute){

						  //Match in dates check
							if( dayParsed.Contains(dayOfTheWeek) || dayOfTheWeek.Contains(dayParsed) ){ OpenLink(allLinks[i].Split('\t')[0]); }

						  //Else, continue

						}

					}

				}

			}

		}

	}
  //-------------------------------------------------------------------------------------------------------------------------


  //[Methods]
  //-------------------------------------------------------------------------------------------------------------------------

	//[Opens a Single Given Link]
	  private static void OpenLink(string givenLink){

		//Try to open the link
		  try{
			
			//[Open the Link given]
			  Process.Start(new ProcessStartInfo{

				//[Link Path]
				  FileName = givenLink,

				//[Prevents Terminal from appearing]
				  UseShellExecute = true
			  });


			//Link Successfully Opened
			  Console.Write("Link Successfully Opened: " + givenLink);
		  }

		//Catch Errors
		  catch{ Console.Write("Link Error"); }

	  }

  //-------------------------------------------------------------------------------------------------------------------------

}
