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
import javafx.geometry.*;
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


        //Set the UpdatedLines to the linesOfSettingsFile (allows us to update the ArrayList)
          updatedLinesSettingsFile = new ArrayList<>(Arrays.asList(linesOfSettingsFile));


        //Construct the Settings Scene here & Assign it
        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

          //[Labels]
          //-----------------------------------------------------------------------

            //[Main Header]
              Label mainText = new Label("Settings");
                mainText.getStyleClass().add("welcomeHeader1");

            //Changes Alert Label
              changesAlertLabel = new Label("");
                changesAlertLabel.getStyleClass().add("changesAlertLabel");


            //[Display Settings Header]
              Label displaySettingsLabel = new Label("Display");
                displaySettingsLabel.getStyleClass().add("welcomeHeader3");

            //[Visual Settings Header]
              Label visualSettingsLabel = new Label("Visual");
                visualSettingsLabel.getStyleClass().add("welcomeHeader3");

            //[Other Settings Header]
              Label otherSettingsLabel = new Label("Other");
                otherSettingsLabel.getStyleClass().add("welcomeHeader3");


            //[Fullscreen]
              Label fullScreenHeaderLabel = new Label("Fullscreen");
                fullScreenHeaderLabel.getStyleClass().add("subHeader");


            //[Selected Row Highlight Color]
              Label selectedRowHighlightHeaderLabel = new Label("Paused Row Highlight Color");
                selectedRowHighlightHeaderLabel.getStyleClass().add("subHeader");

            //[Paused Row Highlight Color]
              Label pausedRowHighlightHeaderLabel = new Label("Paused Row Highlight Color");
                pausedRowHighlightHeaderLabel.getStyleClass().add("subHeader");


            //[Links Editable by Default]
              Label linksEditableByDefaultHeaderLabel = new Label("Links Editable by Default");
                linksEditableByDefaultHeaderLabel.getStyleClass().add("subHeader");

          //-----------------------------------------------------------------------


          //[NOTE]:
          //   Use a series of DropDown(s) for letting a user select between pre-defined settings


//[LEFT OFF HERE!!!]


//[TO DO!!]
//  Set the Dropdowns values to the whatever can be found within:  linesOfSettingsFile[0 - n]

/*[Example Usage]


  //[ComboBox Dropdown Action Handling]
    fullScreenDropdown.setOnAction(event -> { 

    });

  //[ComboBox Add Items]
    fullScreenDropdown.getItems().add("Hello!");
    fullScreenDropdown.getItems().add("Goodbye!");


//*/


          //[Dropdowns]
          //-----------------------------------------------------------------------

            //FullScreen
              ComboBox<String> fullScreenDropdown = new ComboBox<>();

            //Window Size
              ComboBox<String> windowSizeDropdown = new ComboBox<>();

            //SELECTED Row Highlight Color
              ComboBox<String> selectedRowHighlightColorDropdown = new ComboBox<>();

            //PAUSED Row Highlight Color
              ComboBox<String> pausedRowHighlightColorDropdown = new ComboBox<>();

            //Links Editable By Default Row Highlight Color
              ComboBox<String> linksEditableByDefaultDropdown = new ComboBox<>();

          //-----------------------------------------------------------------------


          //[Buttons]
          //-----------------------------------------------------------------------

            //Save Button
              Button saveButton = new Button("Save");
                saveButton.getStyleClass().add("continueButton0");

            //Undo Button
              Button undoButton = new Button("Undo");
                undoButton.getStyleClass().add("regularButton0");

            //Go Back Button
              Button closeButton = new Button("Close");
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

            //[Save & Undo Button Horizontal Alignment]
              HBox functionalityButtonBox = new HBox(10, saveButton, undoButton);
                functionalityButtonBox.getStyleClass().add("buttonAlign");
                  functionalityButtonBox.setStyle("-fx-padding: 15px;");


            //[Separators (horizontal lines)]
              Separator horizontalLine = new Separator();
                horizontalLine.setOrientation(Orientation.HORIZONTAL);
                  horizontalLine.getStyleClass().add("horizontalLine");
              Separator horizontalLine0 = new Separator();
                horizontalLine0.setOrientation(Orientation.HORIZONTAL);
                  horizontalLine0.getStyleClass().add("horizontalLine");
              Separator horizontalLine1 = new Separator();
                horizontalLine1.setOrientation(Orientation.HORIZONTAL);
                  horizontalLine1.getStyleClass().add("horizontalLine");


//[TO DO!!]
//  Add more Settings & their:  VertAlign(s)  as we create them


            //[Display Settings]
            //==========================================================================================================================================

              //FullScreen Vertical Alignment
                VBox fullScreenVertAlign = new VBox(5, fullScreenHeaderLabel, fullScreenDropdown);

              //Horizontally align all of the Dropdown settings for [Display]
                HBox displayDropdownAlign = new HBox(15, fullScreenVertAlign);
                  displayDropdownAlign.getStyleClass().add("buttonAlign");

              //Vertically Align the Display Settings
              //   Alleviates space within editable settings align
                VBox displaySettingsVertAlign = new VBox(10, displaySettingsLabel, horizontalLine, displayDropdownAlign);
                  displaySettingsVertAlign.getStyleClass().add("buttonAlign");

            //==========================================================================================================================================


            //[Visual Settings]
            //==========================================================================================================================================

              //Selected Row Highlight Vertical Align
                VBox selectedRowHighlightColorVertAlign = new VBox(5, selectedRowHighlightHeaderLabel, selectedRowHighlightColorDropdown);
                  selectedRowHighlightColorVertAlign.getStyleClass().add("buttonAlign");

              //Paused Row Highlight Vertical Align
                VBox pausedRowHighlightColorVertAlign = new VBox(5, pausedRowHighlightHeaderLabel, pausedRowHighlightColorDropdown);
                  pausedRowHighlightColorVertAlign.getStyleClass().add("buttonAlign");

              //Horizontally align all of the Dropdown settings for [Visual]
                HBox visualDropdownAlign = new HBox(15, selectedRowHighlightColorVertAlign, pausedRowHighlightColorVertAlign);
                  visualDropdownAlign.getStyleClass().add("buttonAlign");

              //Vertically Align the Display Settings
              //   Alleviates space within editable settings align
                VBox visualSettingsVertAlign = new VBox(10, visualSettingsLabel, horizontalLine0, visualDropdownAlign);
                  visualSettingsVertAlign.getStyleClass().add("buttonAlign");

            //==========================================================================================================================================


            //[Other Settings]
            //==========================================================================================================================================

              //Other Highlight Vertical Align
                VBox linksEditableByDefaultVertAlign = new VBox(5, linksEditableByDefaultHeaderLabel, linksEditableByDefaultDropdown);
                  linksEditableByDefaultVertAlign.getStyleClass().add("buttonAlign");

              //Horizontally align all of the Dropdown settings for [Other]
                HBox otherDropdownAlign = new HBox(5, linksEditableByDefaultVertAlign);
                  otherDropdownAlign.getStyleClass().add("buttonAlign");

              //Vertically Align the Display Settings
              //   Alleviates space within editable settings align
                VBox otherSettingsVertAlign = new VBox(10, otherSettingsLabel, horizontalLine1, otherDropdownAlign);
                  otherSettingsVertAlign.getStyleClass().add("buttonAlign");

            //==========================================================================================================================================


            //Alignment of all the editable settings
            //  Just alleviates some space within the finalAlignment
              VBox editableSettingsAlign = new VBox(60, displaySettingsVertAlign, visualSettingsVertAlign, otherSettingsVertAlign);
                editableSettingsAlign.getStyleClass().add("editableSettingsAlign");

            //Main/Final Vertical Align
              VBox finalAlign = new VBox(15, mainText, changesAlertLabel, editableSettingsAlign, functionalityButtonBox, closeButton);
                finalAlign.getStyleClass().add("buttonAlign");

          //------------------------------------------------------------------------------

        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


        //Assign the Scene & set it's CSS
          settingsScene = new Scene(finalAlign, 800, 800);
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

    //[Getters]
    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

      //[Color of Highlighted SELECTED row]
        public boolean GetFullScreenBool(){ return Boolean.parseBoolean(linesOfSettingsFile[0]); }

      //Array containing window values:   0 = Width    1 = Height
        public short[] GetWindowSizeValue(){

          //Split the window into a split array
            if(linesOfSettingsFile[1].contains("x")){

              //Capture the Width
                short windowWidth = Short.parseShort(linesOfSettingsFile[1].split("x")[0]);

              //Capture the Height
                short windowHeight = Short.parseShort(linesOfSettingsFile[1].split("x")[1]);

              //Array Containing the Values
                return new short[]{windowWidth, windowHeight};

            }

          //Else, return null
            else{ return null; }

        }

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