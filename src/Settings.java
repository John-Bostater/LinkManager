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

 - Have a Checkbox whether the user would like settings to auto-save everytime a change is made (off by default)

 - Keybinds  (Ctrl + S : Fire Save Button)  (Ctrl + Z : Undo Staged Changes)  (etc..)

 - Maybe delete the settingsObject whenever we close the window/Stage? 
    (would need to pass the mainPageObject so we can call a method to delete the object from a method outside of it)
      [i.e.  mainPageObject.DeleteSettingsObject();  DeleteSettingsObject(){ settingsObject = null; } ]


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
  //---------------------------------------------------------------------

    //[Stage]
      private Stage settingsStage;

    //[Scene]
      private Scene settingsScene;

    //[Labels]
      private Label changesAlertLabel;

    //[Strings]
      private String userSettingsFilePath;

    //[String Array]
      private String[] linesOfSettingsFile;

    //[ArrayLists]
    //  ArrayList we will use to write the updated lines of the .txt file
      ArrayList<String> updatedLinesSettingsFile;

    //[ArrayList of ArrayLists]
      private ArrayList<ArrayList<String>> undoLinesSettingsFile;

  //---------------------------------------------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Settings(){

        //[Stage]
          settingsStage = new Stage();
            settingsStage.setTitle("Settings");


//[LEFT OFF HERE!!]

//[TO DO!!]
//  Finish the code below

        //[Path to UserSettings TXT File]
          userSettingsFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\UserSettings.txt", System.getProperty("user.name"));


        //Create the UserSettings.txt  file if it DNE yet
          if(!(Files.exists( Path.of(userSettingsFilePath) ))){

            //[IDEA]:
            //  Place the default userSettingsData into the file? (i.e.  Setting 0: Fullscreen On/Off would be stored in  Line 0 of the .txt files)
            //    This way we can quickly modify & save data via the indexes (indicies)

            //Set the linesOfSettingsFile to what our default write/text will be within the .txt file
            //  (i.e. default settings, line[0] == fullscreen setting, stuff like that)
              linesOfSettingsFile = new String[]{

                "false",  //[Fullscreen]
                "false"   //[Fullscreen]
              };

          }

        //Else, the file exists, read all data & save it to String Array
          else{

            //[Try]
              try{

                //Read all of the lines of the Settings File
                  linesOfSettingsFile = Files.readAllLines(Path.of(userSettingsFilePath)).toArray(new String[0]); 

              }

            //[Catch File IO Errors]
              catch(Exception settingsFileReadError){ System.out.println("Error Reading Settings File: " + settingsFileReadError); }

          }


        //Construct the Settings Scene here & Assign it
        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

          //[Labels]
          //-----------------------------------------------------------------------

            //[Main Header]
              Label mainText = new Label("Settings");
                mainText.getStyleClass().add("welcomeHeader");

            //Changes Alert Label
              changesAlertLabel = new Label("");
                changesAlertLabel.getStyleClass().add("changesAlertLabel");

            //Labels regarding what Setting we will change
              //Code here...

          //-----------------------------------------------------------------------


          //[NOTE]:
          //   Use a series of DropDown(s) for letting a user select between pre-defined settings


          //[Dropdowns]
          //-----------------------------------------------------------------------

            //FullScreen
              ComboBox<String> fullScreenDropdown = new ComboBox<>();

          //-----------------------------------------------------------------------


          //[Buttons]
          //-----------------------------------------------------------------------

            //Save Button
              Button saveButton = new Button("Save");

            //Undo Button
              Button undoButton = new Button("Undo");

            //Go Back Button
              Button closeButton = new Button("Close");

            //Set CSS styling
              closeButton.getStyleClass().add("exitButton0");

          //-----------------------------------------------------------------------


          //[Action-Event Handling]
          //-----------------------------------------------------------------------------------------------------


            //[Save Button]
              saveButton.setOnAction(e -> {

                //Save/Write the data from:  updatedLinesSettingsFile  to  data\UserSettings.txt
                  //Code here...

                //Set 'linesOfSettingsFile' to updatedLinesSettingsFile  since new updates have been saved
                //  (also allows us to undo changes back to the original file's state)
                  //Code here...

                //Clear the undoLinesSettingsFile  ArrayList 
                  //Code here...

              });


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

            //[Fullscreen]
              HBox fullScreenAlignment = new HBox(5, fullScreenDropdown);
                fullScreenAlignment.getStyleClass().add("buttonAlign");

            //[Save & Undo Button Horizontal Alignment]
              HBox functionalityButtonBox = new HBox(5, saveButton, undoButton);
                functionalityButtonBox.getStyleClass().add("buttonAlign");


            //Main/Final Vertical Alignment
              VBox finalAlignment = new VBox(10, mainText, changesAlertLabel, fullScreenAlignment, functionalityButtonBox, closeButton);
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


    //Temporarily display an Alert
      private void TemporaryChangeAlert(String changeAlert, int changeDuration){

        //[Return Check]
          if(changesAlertLabel == null){ return; }


        //Determine if there are changes staged or not
          boolean changesFlag = changesAlertLabel.getText().equals("*Changes to be Saved") ? true : false;


        //Changes are staged, so set the text back
          if(changesFlag){

            //Set a 2-second timer to display a notification to the user about this				
              PauseTransition shortTextDisplay = new PauseTransition(Duration.seconds(changeDuration));

            //Set the temp-notification
              changesAlertLabel.setText(changeAlert);

            //Will execute when timer is up (clear notification)
              shortTextDisplay.setOnFinished(event -> { if(changesAlertLabel != null){ changesAlertLabel.setText("*Changes to be Saved"); } });

            //Activate
              shortTextDisplay.play();

          }

        //Else, set text back to empty
          else{

            //Set a 2-second timer to display a notification to the user about this				
              PauseTransition shortTextDisplay = new PauseTransition(Duration.seconds(changeDuration));

            //Set the temp-notification
              changesAlertLabel.setText(changeAlert);

            //Will execute when timer is up (clear notification)
              shortTextDisplay.setOnFinished(event -> { if(changesAlertLabel != null){ changesAlertLabel.setText(""); } });

            //Activate
              shortTextDisplay.play();

          }

      }

  //-----------------------------------------------------------------------------------------------------

}