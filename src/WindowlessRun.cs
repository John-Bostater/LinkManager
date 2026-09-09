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

//[NEW!!]
			  //Gather the current day of the week
				string dayOfTheWeek = DateTime.Now.DayOfWeek.ToString();


			  //Process all Links (starting at index: 1  onward) repect the time of day the link is to be executed
				for(short i=1; i < allLinks.Length; i++){

				  //[TO DO!!]
				  //	Check the date first before opening the Link (if  N/A  open link,  if dates match today  open link)

				  //Open the Link if no date was given
					if( allLinks[i].Split('\t')[1].Contains("N/A") ){ OpenLink(allLinks[i].Split('\t')[0]); }


//[LEFT OFF HERE!!]
				  ///*


				  //Else if, check the date with today's to see if we are allowed to execute 
				  // Split  allLinks[i].Split('\t')[1]  with  '/'  to get the Days of Week we are to execute
					else if( allLinks[i].Split('\t')[1].Contains("/") ){

					  //Collect all of the dates, parse, execute when there is a match (return) so we don't waste time parsing the rest
						string[] daysToExecute = allLinks[i].Split('\t')[1].Split('/');


					  //Parse all days to execute (OpenLink & Return when we get a match)
						foreach(string dayParsed in daysToExecute){

						  //Match in dates check
							if( dayOfTheWeek.Contains(dayParsed) ){ OpenLink(allLinks[i].Split('\t')[0]); return; }

						  //Else, continue

						}

					}

					//*/

				}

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
