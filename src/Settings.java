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
      private Stage settingsStage, primaryStage;

    //[Scene]
      private Scene settingsScene;

    //[Labels]
      private Label changesAlertLabel;

    //[Strings]
      private String settingsFilePath;

    //[String Array]
      private String[] linesOfSettingsFile;

    //[ArrayLists]
    //  ArrayList we will use to write the updated lines of the .txt file
      ArrayList<String> updatedLinesSettingsFile;

    //[ArrayList of ArrayLists]
      private ArrayList<ArrayList<String>> undoLinesSettingsFile;

    //[MainPage]
      private MainPage mainPageObject;

  //---------------------------------------------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Settings(Stage primaryStage, MainPage mainPageObject){

        //[Stage]
          settingsStage = new Stage();
            settingsStage.setTitle("Settings");
          this.primaryStage = primaryStage;

        //[MainPage]
          this.mainPageObject = mainPageObject;


//[LEFT OFF HERE!!]

//[TO DO!!]
//  Finish the code below

        //[Path to UserSettings TXT File]
          settingsFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\UserSettings.txt", System.getProperty("user.name"));


        //Create the UserSettings.txt  file if it DNE yet
          if(!(Files.exists( Path.of(settingsFilePath) ))){ DefaultSettingsFileLines(); }

        //Else, the file exists, read all data & save it to String Array
          else{

            //[Try]
              try{

                //Read all of the lines of the Settings File
                  linesOfSettingsFile = Files.readAllLines(Path.of(settingsFilePath)).toArray(new String[0]); 

//[TO DO!!]
//  Adjust this number below as we add more settings

                //[Return check, corrupted file, set:  linesOfSettingsFile  to default]
                  if(linesOfSettingsFile.length != 5){ System.out.println("Settings File Corrupt: File Size does not meet expectation, using Default"); DefaultSettingsFileLines(); }

              }

            //[Catch File IO Errors]
              catch(Exception settingsFileReadError){ System.out.println("Error Reading Settings File: " + settingsFileReadError); }

          }


//[TO DO!!]
//  Make the line of code below only execute whenever a change is made to a Dropdown or Input Txt & the updatedLnesSettingsFile is empty
//    (may not matter, test it out, only metioning because this is how  LinkFolder.java  does it)

        //Set the UpdatedLines to the linesOfSettingsFile (allows us to update the ArrayList)
          updatedLinesSettingsFile = new ArrayList<>(Arrays.asList(linesOfSettingsFile));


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

            //Display Settings
              Label displaySettingHeaderLabel = new Label("Display");
                displaySettingHeaderLabel.getStyleClass().add("changesAlertLabel");

            //Highlight Settings
              Label highlightSettingHeaderLabel = new Label("Highlighting");
                highlightSettingHeaderLabel.getStyleClass().add("changesAlertLabel");

            //Other Settings
              Label otherSettingHeaderLabel = new Label("Other");
                otherSettingHeaderLabel.getStyleClass().add("changesAlertLabel");

//[TO DO!!]
//  MAKE THESE HEADERS/LABELS UNDERLINED!! (gives a cleaner look)

          //-----------------------------------------------------------------------


          //[NOTE]:
          //   Use a series of DropDown(s) for letting a user select between pre-defined settings


          //[Dropdowns]
          //-----------------------------------------------------------------------

            //FullScreen
              ComboBox<String> fullScreenDropdown = new ComboBox<>();

            //Window Size
              ComboBox<String> windowSizeDropdown = new ComboBox<>();

            //PAUSED Row Highlight Color
              ComboBox<String> pausedRowHighlightColorDropdown = new ComboBox<>();

            //SELECTED Row Highlight Color
              ComboBox<String> selectedRowHighlightColorDropdown = new ComboBox<>();

            //Links Editable By Default Row Highlight Color
              ComboBox<String> linksEditableByDefaultDropdown = new ComboBox<>();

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
              saveButton.getStyleClass().add("continueButton0");
              undoButton.getStyleClass().add("regularButton0");
              closeButton.getStyleClass().add("exitButton0");

          //-----------------------------------------------------------------------


          //[Action-Event Handling]
          //-----------------------------------------------------------------------------------------------------

            //[Save Button]
              saveButton.setOnAction(e -> {

                //[Return Check]: No Settings Staged to be Saved
                  if(changesAlertLabel.getText().isEmpty()){ return; }


                //[Try]
                  try{

                    //Save/Write the data from:  updatedLinesSettingsFile  to  data\UserSettings.txt
                      Files.writeString(Path.of(settingsFilePath), String.join("\n", updatedLinesSettingsFile.toArray(new String[0])));

                    //Set 'linesOfSettingsFile' to updatedLinesSettingsFile  since new updates have been saved
                    //  (also allows us to undo changes back to the original file's state)
                      linesOfSettingsFile = updatedLinesSettingsFile.toArray(new String[0]);

                    //Clear the undoLinesSettingsFile  ArrayList 
                      undoLinesSettingsFile.clear();

                  }

                //[Catch Errors]
                  catch(Exception settingsError){ System.out.println("Settings File Write Error: " + settingsError); }

              });


            //[Undo Button]
              undoButton.setOnAction(e -> {

                //Return case for no data to undo
                  if(undoLinesSettingsFile.isEmpty()){ return; }


                //Incrementally Undo the user's changes to what it originally was before
                  linesOfSettingsFile = undoLinesSettingsFile.get(undoLinesSettingsFile.size()-1).toArray(new String[0]); 


                //Remove the last undo from the ArrayList<ArrayList<String>> for undoing changes staged for saving (similar to popping it)
                  undoLinesSettingsFile.remove(undoLinesSettingsFile.size()-1); 

                //Clear the  updatedLinesSettingsFile 
                  updatedLinesSettingsFile.clear();

                //Clear the Text if there are no more versions to be undone
                  if(undoLinesSettingsFile.isEmpty()){ changesAlertLabel.setText(""); }

              });


            //[Close Button]
              closeButton.setOnAction(e -> { settingsStage.close(); });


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

//[NEW!!]

    //[Getters]
    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

      //[Color of Highlighted SELECTED row]
        public String GetSelectedRowHighlightColor(){ return linesOfSettingsFile[2]; }

      //[Color of Highlighted PAUSED row]
        public String GetPausedRowHighlightColor(){ return linesOfSettingsFile[3]; }

    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

    //Set default LinesOfSettings File
      private void DefaultSettingsFileLines(){

        //Set the linesOfSettingsFile to what our default write/text will be within the .txt file
        //  (i.e. default settings, line[0] == fullscreen setting, stuff like that)
          linesOfSettingsFile = new String[]{

            //[Fullscreen]
              "false",

            //[Window Size]  Default: {1024 x 768}
              "1024x768",

            //[Selected Row Color]  Default: lightblue
              "lightblue",   //Color the checkbox dropdown to whatever color is selected? or make a box as an example of what it would look like

            //[Paused Row Color]  Default: yellow
              "yellow",   //Color the checkbox dropdown to whatever color is selected? or make a box as an example of what it would look like

            //[Links Editable By Default]
              "false" 

          };

      }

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