/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:

  Driver of the program.  {JavaFX - 22.0.1}


[TO DO!!]

  Run the welcome page for the users first time running the program
    (include a tutorial in this?)

  Every other time load the ManagerLinks 

  Create Data folders within:  C:\\Users\\<username>\\AppData\\Local\\LinkManager\\LinkFolders

*/


//[Libraries]
//------------------------------------
import javafx.application.Application;
import javafx.stage.Stage;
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
          

// Heap monitor
//==========================================
///*

   Thread heapMonitor = new Thread(() -> {

    while (true) {

        System.gc();

        Runtime runtime = Runtime.getRuntime();

        long used = runtime.totalMemory() - runtime.freeMemory();
        long total = runtime.totalMemory();
        long max = runtime.maxMemory();

        System.out.println(
            "Heap: " +
            used / 1024 / 1024 + " MB used / " +
            total / 1024 / 1024 + " MB allocated / " +
            max / 1024 / 1024 + " MB max\n"
        );

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            break;
        }
    }

});

heapMonitor.setDaemon(true);
heapMonitor.start();
//*/
//==========================================


        //[Run the program/load the welcome page]
          driver.loadWelcomePage();
      //---------------------------------------------------------

    }
}