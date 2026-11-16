/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:

  Driver of the program.  {JavaFX - 22.0.1}


[TO DO!!]

 - Run the welcome page for the users first time running the program
    (include a tutorial in this?)

 - Have a function that will check if there is a new version released on github & inform the user to update if so?
    (think of how that one Steam Mod was able to inform you of a new release version on github)

 - Include footers for links to support pages (personal website on github, github account, venmo? stuff like that!!)

*/


//[Libraries]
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
          driver.loadWelcomePage();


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