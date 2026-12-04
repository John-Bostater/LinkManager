/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:

  Driver of the program.  {JavaFX - 22.0.1}


[TO DO]:

 - Have a function that will check if there is a new version released on github & inform the user to update if so?
    (think of how that one Steam Mod was able to inform you of a new release version on github)


{CURRENT TO DO!!}
 -----------------------------------------------------------------------------------------------
  - Record Tutorials, check license stuff & other legal info and then make LinkManager public! 
    (will focus on making it perfect later, want to move onto other projects for now)
 -----------------------------------------------------------------------------------------------


{TEST OUT/IMPLEMENT when ready}:
  This could be a pain lol

 ~ Create a program flow that will allow/prompt users to install updated versions/releases of this software:  LinkManager.exe

    [Proposed workflow:]

      - fetch Github Page/Repo for LinkManager
          only runs once a day, will write the version gathered into a file. (if there is a missmatch in versions reprompt the user to update the program, unless they hit
            (ignore updates, then reprompt tommorrow (or never based on the user settings check {create a new setting for this:  updateReminders? [true] [false]  })))
              (DO NOT FETCH EVERYTIME LINKMANAGER RUNS!!, WRITE THE FETCHED VERSION FOR THE DAY INTO A .TXT to compare versions)

          if there is a difference between the current software's version #/Text & what is returned from github prompt the user if they would like to update to a new version

      - User agrees to update 
          Save a backup of the user's current data  [LinkFolders-Backup]   [data-Backup]  then use Uninstall.bat to delete the current version of the software

      - Initiate a download for the current release of the LinkManager's  .zip from the Github Page/Repo for LinkManager
      
      - Unzip the download 

      - Run:  Install.exe

*/


//[Packages]
//------------------------------------
import javafx.application.Application;
import javafx.stage.Stage;
import java.nio.file.Files;
import java.nio.file.Path;
//------------------------------------


//[Main Class]
public class Main extends Application{

  //[Driver]
    public static void main(String[] args) { launch(args); }


  //Start the Application
  //  Pass the primaryStage to other Objects via constructors to display scenes that the objects correlate to/create
    public void start(Stage primaryStage) {

      //Program Loop: 
      //---------------------------------------------------------

        //[Set the Program's Title]
          primaryStage.setTitle("Link Manager");
      
        //[Load the Landing Portal Page]
          MainPage driver = new MainPage(primaryStage);

        //[Run the program/load the welcome page]
          driver.LoadMainPage();


        //Run a Simultaneous thread to request garbage collection every 15 seconds
          Thread garbageCollectionThread = new Thread(() -> {

            //Infinite Loop
              while(true){

                //Sleep the thread & Request GC
                  try{ Thread.sleep(15000); System.gc(); System.out.println("\nGarbage Collection Requested"); }

                //Catch the Exceptions
                  catch(InterruptedException e) { Thread.currentThread().interrupt(); break; }

              }

          });

        //Stop thread from preventing the program from stopping
          garbageCollectionThread.setDaemon(true);

        //Start the thread
          garbageCollectionThread.start();

      //---------------------------------------------------------

    }

}