/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Settings Page/Object for allowing a user to edit certain program behaviors as they see fit

  This Object will Display a Window For Adjusting Settings while also managing settings values via  getters and setters
    Data values can be called/seen from  LinkFolder.java and MainPage.java

[IDEAS FOR SETTINGS]

 - Implement a settings  where the user can choose to NOT have back-up LinkFolders clear themselves when the program ends. 

 - Implement a settings page where the user can choose to NOT have back-up LinkFolders clear themselves when the program ends. 

 - Open the settings page as a secondary window (use another Stage for it)

 - Have public methods for  getting/returning  a user's specific setting(s) value:  i.e. return  [true/false] for  'Fullscreen', NightMode, etc.

*/


//[Libraries]
//--------------------------------------
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.input.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.Node;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.stage.WindowEvent;


//File I/O
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardCopyOption;
//--------------------------------------


public class Settings{

  //[Elements]
  //-------------------------------

    //[Stage]
      private Stage settingsStage;

    //[Scene]
      private Scene settingsScene;

  //-------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Settings(){

        //[Stage]
          settingsStage = new Stage();
            settingsStage.setTitle("Settings");


        //Construct the Settings Scene here & Assign it


        //[Labels]
        //-----------------------------------------------------------------------
          Label mainText = new Label("Settings");
            mainText.getStyleClass().add("welcomeHeader0");
        //-----------------------------------------------------------------------


        //[Buttons]
        //-----------------------------------------------------------------------

        //-----------------------------------------------------------------------


        //[Action-Event Handling]
        //-----------------------------------------------------------------------------------------------------

          //[Stage Handling]
            settingsStage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[Ctrl + Q]: Leave the Page
                if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){ settingsStage.close(); }

              //[Escape]: Leave the Page  (if nothing is already opened)
                else if(keyPressed.getCode() == KeyCode.ESCAPE){ settingsStage.close(); }

            });

        //-----------------------------------------------------------------------------------------------------


        //[Alignments]
        //------------------------------------------------------------------------------

          //Main/Final Vertical Alignment
            VBox finalAlignment = new VBox(5, mainText);
              finalAlignment.getStyleClass().add("buttonAlign");

        //------------------------------------------------------------------------------


        //Assign the Scene & set it's CSS
          settingsScene = new Scene(finalAlignment, 800, 800);
            settingsScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );

        //Set the Scene in the Stage
          settingsStage.setScene(settingsScene);

      }

  //---------------------------------------------------------------------------------


  //[Methods]
  //-----------------------------------------------------------------------------------------------------

    //Method to Display the Window for the Settings Page
      public void DisplaySettingsWindow(){ settingsStage.show(); }

    //Method to close the Window for the Settings Page (does nothing if nothing is being shown)
      public void CloseSettingsWindow(){ if(settingsStage.isShowing()){ settingsStage.close(); } }

  //-----------------------------------------------------------------------------------------------------

}