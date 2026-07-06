/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:

  Driver of the program.  {JavaFX - 22.0.1}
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
  //   (pass the primaryStage to other Objects to display that objects content)
    public void start(Stage primaryStage) {

      //Program Loop: 
      //---------------------------------------------------------

        //[Set the Program's Title]
          primaryStage.setTitle("Link Manager");
      
        //[Load the Landing Portal Page]
          LandingPortal driver = new LandingPortal(primaryStage);
          
        //[Run the program/load the welcome page]
          driver.loadWelcomePage();
      //---------------------------------------------------------

    }
}