/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Settings Page/Object for allowing a user to edit certain program behaviors as they see fit

  This Object will Display a Window For Adjusting Settings while also managing settings values via  getters and setters
    Data values can be called/seen from  LinkFolder.java and MainPage.java

  Settings Data will be saved to:   data\UserSettings.txt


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
  //--------------------------------------

    //[Stage]
      private Stage settingsStage;

    //[Scene]
      private Scene settingsScene;

    //[Strings]
      private String userSettingsFilePath;

  //--------------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Settings(){

        //[Stage]
          settingsStage = new Stage();
            settingsStage.setTitle("Settings");


//[LEFT OFF HERE!!]

//[TO DO!!]
//  Finish this up below


        //[Path to UserSettings TXT File]
          userSettingsFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\UserSettings.txt", System.getProperty("user.name"));


        //Create the UserSettings.txt  file if it DNE yet
//          if(Files.exists()){}


        //Construct the Settings Scene here & Assign it
        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

          //[Labels]
          //-----------------------------------------------------------------------

            //[Main Header]
              Label mainText = new Label("Settings");
                mainText.getStyleClass().add("welcomeHeader");

            //Description here...
              //Code here...

          //-----------------------------------------------------------------------


          //[NOTE]:
          //   Use a series of DropDown(s) for letting a user select between pre-defined settings


          //[Dropdowns]
          //-----------------------------------------------------------------------

            //Description here...
              //Code here...

          //-----------------------------------------------------------------------


          //[Buttons]
          //-----------------------------------------------------------------------

            //Save Button
              Button saveButton = new Button("Save");

            //Undo Button
              Button undoButton = new Button("Undo");

            //Go Back Button
              Button goBackButton = new Button("Go Back");

            //Set CSS styling
              goBackButton.getStyleClass().add("exitButton0");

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

            //Horizontal Alignment for the Save & Undo Button
              HBox functionalityButtonBox = new HBox(5, saveButton, undoButton);
                functionalityButtonBox.getStyleClass().add("buttonAlign");

            //Main/Final Vertical Alignment
              VBox finalAlignment = new VBox(10, mainText, functionalityButtonBox, goBackButton);
                finalAlignment.getStyleClass().add("buttonAlign");

          //------------------------------------------------------------------------------

        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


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