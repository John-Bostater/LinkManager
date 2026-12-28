/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Settings Page/Object for allowing a user to edit certain program behaviors as they see fit

  This Object will Display a Window For Adjusting Settings while also managing settings values via  getters and setters
    Data values can be called/seen from  LinkFolder.java and MainPage.java

  Settings Data will be saved to:   data\UserSettings.txt


[TO DO(S)]

 - Change the color of headers & certain text to prevent it from disappearing depending on the background color the user chooses.

 - Implement an input area for users to custom define colors & other settings (maybe have it appear everytime a user interacts with a dropdown?)

*/


//[Packages]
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
      private Stage settingsStage, primaryStage, secondaryStage;

    //[Scene]
      private Scene settingsScene, unsavedChangesScene;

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

    //[Flags]
      private boolean undoFlag = false, fullExit = false;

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

        //[ArrayList<ArrayList<String>>]
          undoLinesSettingsFile = new ArrayList<ArrayList<String>>();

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


                //[IMPORTANT!!]
                //  Adjust this number below as we add more settings


                //[Return check, corrupted file, set:  linesOfSettingsFile  to default]
                  if(linesOfSettingsFile.length != 8){ System.out.println("Settings File Corrupt: File Size does not meet expectation, using Default"); DefaultSettingsFileLines(); }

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

            //[Sub Header]    (TEMPORARY)
              Label subText = new Label("Some settings are temporarily unavailable, their headers are marked red, sorry for any inconveniences.");
                subText.getStyleClass().add("subHeader2");

            //[Changes Alert Label]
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
                fullScreenHeaderLabel.getStyleClass().add("temporarilyUnavailable");


            //[Selected Row Highlight Color]
              Label selectedRowHighlightHeaderLabel = new Label("Selected Row Highlight Color");
                selectedRowHighlightHeaderLabel.getStyleClass().add("subHeader0");

            //[Paused Row Highlight Color]
              Label pausedRowHighlightHeaderLabel = new Label("Paused Row Highlight Color");
                pausedRowHighlightHeaderLabel.getStyleClass().add("subHeader0");


            //[Links Editable by Default]
              Label linksEditableByDefaultHeaderLabel = new Label("Links Editable by Default");
                linksEditableByDefaultHeaderLabel.getStyleClass().add("subHeader0");

//[NEW!!]
            //[Remove Non-Compliant Rows]
              Label removeNonCompliantRowsByDefaultHeaderLabel = new Label("Remove Non-Compliant Rows");
                removeNonCompliantRowsByDefaultHeaderLabel.getStyleClass().add("subHeader0");

            //[Background Color]
              Label backgroundColorHeaderLabel = new Label("Background Color");
                backgroundColorHeaderLabel.getStyleClass().add("subHeader0");

            //[Link Name Color]
              Label linkNameColorHeaderLabel = new Label("Link Name Color");
                linkNameColorHeaderLabel.getStyleClass().add("subHeader0");

          //-----------------------------------------------------------------------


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

//[NEW!!]
            //Links Editable By Default Row Highlight Color
              ComboBox<String> removeNonCompliantRowsByDefaultDropdown = new ComboBox<>();

            //Set the Background Color
              ComboBox<String> backgroundColorDropdown = new ComboBox<>();

            //Link Name Color
              ComboBox<String> linkNameColorDropdown = new ComboBox<>();

          //-----------------------------------------------------------------------


          //[Dropdowns - Populate with Data]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

            //[FullScreen]
              fullScreenDropdown.getItems().addAll( new String[]{ "false" });
                //Set the Data point to whatever the user has saved
                  fullScreenDropdown.setValue(linesOfSettingsFile[0]);
//[TO DO!!]
//  Delete this line of code once the functionality is working
                fullScreenDropdown.setDisable(true);


            //[WindowSize]
              windowSizeDropdown.getItems().addAll( new String[]{ "1024x768" });
                //Set the Data point to whatever the user has saved
                  windowSizeDropdown.setValue(linesOfSettingsFile[1]);


            //[Populate SELECTED Row Highlight Color]
              selectedRowHighlightColorDropdown.getItems().addAll( new String[]{

                //Colors
                  "lightblue", "yellow", "orange", "violet"

              });
                //Set the Data point to whatever the user has saved
                  selectedRowHighlightColorDropdown.setValue(linesOfSettingsFile[2]);


            //[Populate PAUSED Row Highlight Color]
              pausedRowHighlightColorDropdown.getItems().addAll( new String[]{

                //Colors
                  "yellow", "orange", "purple", "lightgray"

              });
                //Set the Data point to whatever the user has saved
                  pausedRowHighlightColorDropdown.setValue(linesOfSettingsFile[3]);


            //[Populate PAUSED Row Highlight Color]
              linksEditableByDefaultDropdown.getItems().addAll( new String[]{ "false", "true" });
                //Set the Data point to whatever the user has saved
                  linksEditableByDefaultDropdown.setValue(linesOfSettingsFile[4]);


            //[Background Color]
              backgroundColorDropdown.getItems().addAll( new String[]{

                //Colors
                  "black", "saddlebrown", "orange", "violet", "purple"

              });
                //Set the Data point to whatever the user has saved
                  backgroundColorDropdown.setValue(linesOfSettingsFile[5]);


            //[Link Name Color]
              linkNameColorDropdown.getItems().addAll( new String[]{

                //Colors
                  "blue", "red", "green", "purple"

              });
                //Set the Data point to whatever the user has saved
                  linkNameColorDropdown.setValue(linesOfSettingsFile[6]);


            //[Remove NonCompliant Rows]
              removeNonCompliantRowsByDefaultDropdown.getItems().addAll( new String[]{ "false", "true" });
                //Set the Data point to whatever the user has saved
                  removeNonCompliantRowsByDefaultDropdown.setValue(linesOfSettingsFile[7]);

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


          //[Buttons]
          //-----------------------------------------------------------------------

            //Save Button
              Button saveButton = new Button("Save");
                saveButton.getStyleClass().add("continueButton0");

            //Undo Button
              Button undoButton = new Button("Undo");
                undoButton.getStyleClass().add("regularButton0");

            //Go Back Button
              Button exitButton = new Button("Exit");
                exitButton.getStyleClass().add("exitButton5");

          //-----------------------------------------------------------------------


          //[Action-Event Handling]
          //-----------------------------------------------------------------------------------------------------

//[TO DO!!]
//  Add more Combobox Event Handlers here as you go!
//    such as:  fullScreenDropdown

            //[Selected Row Highlight Color]
              selectedRowHighlightColorDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)2, selectedRowHighlightColorDropdown.getValue());

              });


            //[Paused Row Highlight Color]
              pausedRowHighlightColorDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)3, pausedRowHighlightColorDropdown.getValue());

              });


            //[Links Editable by Default]
              linksEditableByDefaultDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)4, linksEditableByDefaultDropdown.getValue());

              });


            //[Background Color]
              backgroundColorDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)5, backgroundColorDropdown.getValue());

                //Let the user's preview the background color they have changed too!
                  settingsScene.getRoot().setStyle( String.format("-fx-background-color: %s", updatedLinesSettingsFile.get(5)) );
                    mainPageObject.SetBackgroundColor(updatedLinesSettingsFile.get(5));

              });


            //[Link Name Color]
              linkNameColorDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)6, linkNameColorDropdown.getValue());

              });

//[NEW!!]
            //[Non-Compliant Row Removal]
              removeNonCompliantRowsByDefaultDropdown.setOnAction(e -> {

                //Stage the changes a user has made to the Dropdown
                  StageUsersChanges((short)7, removeNonCompliantRowsByDefaultDropdown.getValue());

              });


            //[Save Button]
              saveButton.setOnAction(e -> {

                //[Return Check]: No Settings Staged to be Saved
                  if(changesAlertLabel.getText().isEmpty()){ return; }


                //Secondary Stage Check (edge case)
                  if(secondaryStage != null){

                    //Close the Secondary Stage (if it is opened)
                      if(secondaryStage.isShowing() && secondaryStage.getScene() != null){ secondaryStage.close(); }

                  }


                //[Try]
                  try{

                    //Save/Write the data from:  updatedLinesSettingsFile  to  data\UserSettings.txt
                      Files.writeString(Path.of(settingsFilePath), String.join("\n", updatedLinesSettingsFile.toArray(new String[0])));

                    //Set 'linesOfSettingsFile' to updatedLinesSettingsFile  since new updates have been saved
                    //  (also allows us to undo changes back to the original file's state)
                      linesOfSettingsFile = updatedLinesSettingsFile.toArray(new String[0]);

                    //Clear the undoLinesSettingsFile  ArrayList 
                      undoLinesSettingsFile.clear();

                    //Clear the notification label
                      changesAlertLabel.setText("");

                  }

                //[Catch Errors]
                  catch(Exception settingsError){ System.out.println("Settings File Write Error: " + settingsError); }

              });


            //[Undo Button]
              undoButton.setOnAction(e -> {

                //Return case for no data to undo
                  if(undoLinesSettingsFile.isEmpty()){ TemporaryChangeAlert("There are no Changes Staged to Undo", 2); return; }


                //Incrementally Undo the user's changes to what it originally was before
                  linesOfSettingsFile = undoLinesSettingsFile.get(undoLinesSettingsFile.size()-1).toArray(new String[0]); 

                //Update the updatedLinesSettingsFile
                  updatedLinesSettingsFile = new ArrayList<>(Arrays.asList(linesOfSettingsFile));


//[TO DO!!]
//  Add more Combobox Undo(s) as we create more comboboxs (i.e. within  Repopulate //~~~~~~~~~ )

                //Set the flag (ensures we don't rewrite undone data)
                  undoFlag = true;

                //Repopulate the ComboBox(s) with the 'undone' data
                //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                  fullScreenDropdown.setValue(linesOfSettingsFile[0]);
                  windowSizeDropdown.setValue(linesOfSettingsFile[1]);
                  selectedRowHighlightColorDropdown.setValue(linesOfSettingsFile[2]);
                  pausedRowHighlightColorDropdown.setValue(linesOfSettingsFile[3]);
                  linksEditableByDefaultDropdown.setValue(linesOfSettingsFile[4]);
                  backgroundColorDropdown.setValue(linesOfSettingsFile[5]);
                  linkNameColorDropdown.setValue(linesOfSettingsFile[6]);
                  removeNonCompliantRowsByDefaultDropdown.setValue(linesOfSettingsFile[7]);

                //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                //Set the flag back to false (relax limit)
                  undoFlag = false;


                //Remove the last undo from the ArrayList<ArrayList<String>> for undoing changes staged for saving (similar to popping it)
                  undoLinesSettingsFile.remove(undoLinesSettingsFile.size()-1); 


                //Clear the Text if there are no more versions to be undone
                  if(changesAlertLabel.getText().equals("*Changes to be Saved") && (undoLinesSettingsFile.size() == 0)){ changesAlertLabel.setText(""); }

              });


            //[Exit Button]
              exitButton.setOnAction(e -> {

                //Leave the Page  (No changes staged for saving)
                  if(secondaryStage == null){ updatedLinesSettingsFile.clear(); mainPageObject.SetBackgroundColor(GetBackgroundColor()); settingsStage.close(); }


                //[Escape]:  Leave the Page (Catch the user from leaving if there are changes to be saved)
                  if(changesAlertLabel.getText().equals("*Changes to be Saved") && !secondaryStage.isShowing()){

                    //Update the background color of the Secondary Scene
                      if(!updatedLinesSettingsFile.isEmpty()){ unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", updatedLinesSettingsFile.get(5)) ); }
                        else{ unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", GetBackgroundColor()) ); }


                    //Reset the Scene
                      secondaryStage.setScene(unsavedChangesScene);

                    //Show the Secondary Stage
                      secondaryStage.show();

                  }

                //[Escape]:  Leave the Page (If requested but changes staged & 'Unsaved Changes scene' is showing, just close it)
                  else if(changesAlertLabel.getText().equals("*Changes to be Saved") && secondaryStage.isShowing()){ secondaryStage.close(); settingsStage.close(); }

                //Else, Leave the Page  (No changes staged for saving)
                  else{ updatedLinesSettingsFile.clear(); mainPageObject.SetBackgroundColor(GetBackgroundColor()); settingsStage.close(); }

              });


            //[Stage Handling]
              settingsStage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

                //[Ctrl + Q]: Leave the Page  (Force Quit)
                  if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){ mainPageObject.SetBackgroundColor(GetBackgroundColor()); settingsStage.close(); }

                //[Escape]:  Leave the Page (Catch th euser if there are changes to be saved)
                  else if(keyPressed.getCode() == KeyCode.ESCAPE){ exitButton.fire(); }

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

              //Background Color Vertical Align
                VBox backgroundColorVertAlign = new VBox(5, backgroundColorHeaderLabel, backgroundColorDropdown);
                  backgroundColorVertAlign.getStyleClass().add("buttonAlign");

              //Link Name Color Vertical Align
                VBox linkNameColorVertAlign = new VBox(5, linkNameColorHeaderLabel, linkNameColorDropdown);
                  linkNameColorVertAlign.getStyleClass().add("buttonAlign");


              //Horizontally align all of the Dropdown settings for [Visual]
                HBox visualDropdownAlign = new HBox(15, selectedRowHighlightColorVertAlign, pausedRowHighlightColorVertAlign);
                  visualDropdownAlign.getStyleClass().add("buttonAlign");

              //Horizontally align all of the Dropdown settings for [Visual]
                HBox visualDropdownAlign0 = new HBox(15, backgroundColorVertAlign, linkNameColorVertAlign);
                  visualDropdownAlign0.getStyleClass().add("buttonAlign");


              //Vertically Align the Display Settings
              //   Alleviates space within editable settings align
                VBox visualSettingsVertAlign = new VBox(10, visualSettingsLabel, horizontalLine0, visualDropdownAlign, visualDropdownAlign0);
                  visualSettingsVertAlign.getStyleClass().add("buttonAlign");

            //==========================================================================================================================================


            //[Other Settings]
            //==========================================================================================================================================

              //Links Editable by Default
                VBox linksEditableByDefaultVertAlign = new VBox(5, linksEditableByDefaultHeaderLabel, linksEditableByDefaultDropdown);
                  linksEditableByDefaultVertAlign.getStyleClass().add("buttonAlign");

              //Remove Non Compliant Rows by Default
                VBox removeNonCompliantRowsByDefaultVertAlign = new VBox(5, removeNonCompliantRowsByDefaultHeaderLabel, removeNonCompliantRowsByDefaultDropdown);
                  removeNonCompliantRowsByDefaultVertAlign.getStyleClass().add("buttonAlign");


              //Horizontally align all of the Dropdown settings for [Other]
                HBox otherDropdownAlign = new HBox(15, linksEditableByDefaultVertAlign, removeNonCompliantRowsByDefaultVertAlign);
                  otherDropdownAlign.getStyleClass().add("buttonAlign");

              //Vertically Align the Display Settings
              //   Alleviates space within editable settings align
                VBox otherSettingsVertAlign = new VBox(10, otherSettingsLabel, horizontalLine1, otherDropdownAlign);
                  otherSettingsVertAlign.getStyleClass().add("buttonAlign");

            //==========================================================================================================================================


            //Alignment of all the editable settings
            //  Just alleviates some space within the finalAlignment
              VBox editableSettingsAlign = new VBox(40, visualSettingsVertAlign, displaySettingsVertAlign, otherSettingsVertAlign);
                editableSettingsAlign.getStyleClass().add("editableSettingsAlign");

            //Main/Final Vertical Align
              VBox finalAlign = new VBox(15, mainText, subText, changesAlertLabel, editableSettingsAlign, functionalityButtonBox, exitButton);
                finalAlign.getStyleClass().add("buttonAlign");

          //------------------------------------------------------------------------------

        //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


        //Assign the Scene & set it's CSS
          settingsScene = new Scene(finalAlign, 800, 800);
            settingsScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
              settingsScene.getRoot().setStyle( String.format("-fx-background-color: %s", GetBackgroundColor()) );


        //[Scene & Stage Handling]
        //----------------------------------------------------------------------------------

          //Keybinds
            settingsScene.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[Ctrl + S]: Save
                if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.S){
          
                  //Activate the button to save changes
                    saveButton.fire();

                  //Ignore the input
                    keyPressed.consume();

                }

              //[Ctrl + Z]: Undo Button
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Z){ undoButton.fire(); }

            });


          //Stage Closing Event
            settingsStage.addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, event -> {

              //Set the flag to true
                fullExit = true;

              //Secondary Stage Check (edge case)
                if(secondaryStage != null){

                  //Close the Secondary Stage (if it is opened)
                    if(secondaryStage.isShowing()){ secondaryStage.close(); settingsStage.close(); return; }

                  //Else, display the secondary stage when the user tries to leave
                  //  Prevent the main window from closing
                    else if(changesAlertLabel.getText().equals("*Changes to be Saved") && settingsStage.getScene() == settingsScene){

                      //Consume the event (we do NOT want it to process)
                        event.consume(); 

                      //Update the background color of the Secondary Scene
                        if(!updatedLinesSettingsFile.isEmpty()){ unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", updatedLinesSettingsFile.get(5)) ); }
                          else{ unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", GetBackgroundColor()) ); }


                      //Reset the Scene
                        secondaryStage.setScene(unsavedChangesScene);

                      //Show the 'Unsaved Changes' Scene
                        secondaryStage.show();

                    }

                }

            });

        //==============================================================================================================================


        //----------------------------------------------------------------------------------


        //Set the Scene in the Stage
          settingsStage.setScene(settingsScene);


        //Create a second window to check the user if they try to leave when there are  "*Changes to be Saved"
          secondaryStage = new Stage();


        //[Label(s)]
        //-----------------------------------------------------------------------
          Label mainText0 = new Label("There are Changes Stages to be Saved");
            mainText0.getStyleClass().add("welcomeHeader0");
          Label secondaryText = new Label("How would you like to Proceed?");
            secondaryText.getStyleClass().add("subHeader0");
        //-----------------------------------------------------------------------


        //[Button(s)]
        //-----------------------------------------------------------------
          Button secondarySaveButton = new Button("Save");
            secondarySaveButton.getStyleClass().add("secondarySaveButton");
          Button secondaryExitButton = new Button("Exit Anyway");
            secondaryExitButton.getStyleClass().add("exitButton1");
          Button secondaryCancelButton = new Button("Close");
            secondaryCancelButton.getStyleClass().add("cancelButton0");
        //-----------------------------------------------------------------


        //VBox to align items
          VBox secondaryButtonBox = new VBox(10, secondarySaveButton, secondaryExitButton, secondaryCancelButton);
            secondaryButtonBox.setAlignment(Pos.CENTER);

        //VBox to align the items
          VBox secondaryFinalAlignment = new VBox(10, mainText0, secondaryText, secondaryButtonBox);
            secondaryFinalAlignment.setAlignment(Pos.CENTER);

        //Define the Scene
          unsavedChangesScene = new Scene(secondaryFinalAlignment, 400, 300);
            unsavedChangesScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
              unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", GetBackgroundColor()) );


        //[Action-Event Handling]:  
        //---------------------------------------------------------------------------

          //[Save Handling]
            secondarySaveButton.setOnAction(e -> {

              //Fire the Save button
                saveButton.fire();

              //Close the Secondary Stage
                secondaryStage.close();

              //Close the Prime Stage (if the user has initiated a full exit Program Window's [X] Button)
                if(fullExit){ settingsStage.close(); return; }

              //Activate the gobackButton
                exitButton.fire();


              //[DEBUG!!]
                System.out.println("Saving");

            });

          //[Exit Handling]
            secondaryExitButton.setOnAction(e -> {
           
              //Clear Notifications Text Label
                changesAlertLabel.setText("");

              //Set the Settings/ComboBox values back to what they originally were
              //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                fullScreenDropdown.setValue(linesOfSettingsFile[0]);
                windowSizeDropdown.setValue(linesOfSettingsFile[1]);
                selectedRowHighlightColorDropdown.setValue(linesOfSettingsFile[2]);
                pausedRowHighlightColorDropdown.setValue(linesOfSettingsFile[3]);
                linksEditableByDefaultDropdown.setValue(linesOfSettingsFile[4]);
                backgroundColorDropdown.setValue(linesOfSettingsFile[5]);
                linkNameColorDropdown.setValue(linesOfSettingsFile[6]);

              //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

              //Clear the user's updates (if any exist)
                updatedLinesSettingsFile.clear();


              //Close the Scenes
                secondaryStage.close();
                  settingsStage.close();

              //Do not continue (treats the code below like an else branch)
                return;

            });

          //[Cancel Handling]
            secondaryCancelButton.setOnAction(e -> { secondaryStage.close(); });


          //[Scene Handling/Key Listening]
            unsavedChangesScene.addEventFilter(KeyEvent.KEY_PRESSED, secondaryKeyPressed -> {

              //[Ctrl + S]
                if(secondaryKeyPressed.isControlDown() && secondaryKeyPressed.getCode() == KeyCode.S){ secondarySaveButton.fire(); }

              //[Ctrl + Q || Esc]
                else if(secondaryKeyPressed.isControlDown() && secondaryKeyPressed.getCode() == KeyCode.Q || secondaryKeyPressed.getCode() == KeyCode.ESCAPE){ secondaryExitButton.fire(); }

              //[Escape]
                else if(secondaryKeyPressed.getCode() == KeyCode.ESCAPE){ System.out.println("Should be exiting?"); secondaryExitButton.fire(); }

            });

        //---------------------------------------------------------------------------


        //Set the Scene & it's Title
          secondaryStage.setScene(unsavedChangesScene);
            secondaryStage.setTitle("Unsaved Changes - Settings");

      }

  //---------------------------------------------------------------------------------


  //[Methods]
  //-----------------------------------------------------------------------------------------------------

    //Method to Display the Window for the Settings Page
      public void DisplaySettingsWindow(){ settingsStage.show(); }

    //Method to close the Window for the Settings Page (does nothing if nothing is being shown)
      public void CloseSettingsWindow(){ if(settingsStage.isShowing()){ settingsStage.close(); } }

    //[Stage a user's changes]
      private void StageUsersChanges(short indexToReplace, String dropDownValue){

        //[Return check]
        //  A user is undoing settings (don't want to remember settings we have just undone)
          if(undoFlag){ return; }


        //[Add the latest version of 'updatedLinesOfSettingsFile' to undoLinesSettingsFile]
          if(undoLinesSettingsFile.size() == 0){ undoLinesSettingsFile.add(new ArrayList<>(Arrays.asList(linesOfSettingsFile))); }

        //Else, add the latest version of the updated LinesSettingsFile
        //  (we create a  new ArrayList<>  to prevent two pointers to the same version of updatedLinesSettingsFile  we would like to undo)
          else{ undoLinesSettingsFile.add( new ArrayList<>(updatedLinesSettingsFile) ); }


        //Stage Changes to:  updatedLinesSettingsFile
          if(!updatedLinesSettingsFile.isEmpty()){ updatedLinesSettingsFile.set(indexToReplace, dropDownValue); }

        //Else, empty object, fill with data from linesOfSettingsFile
          else{ updatedLinesSettingsFile = new ArrayList<>(Arrays.asList(linesOfSettingsFile)); updatedLinesSettingsFile.set(indexToReplace, dropDownValue); }


        //Update the ChangesAlertLabel
        //  Since Stages have been staged, just do it here quickly
          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

        //Else, no changes staged (or returned to original state, set text to empty)
          else{ changesAlertLabel.setText(""); undoLinesSettingsFile.clear(); }
  
      }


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

      //[Set Links as Editable by Default value]
        public boolean GetLinksEditableValue(){ return Boolean.parseBoolean(linesOfSettingsFile[4]); }

      //[Get the Background Color]
        public String GetBackgroundColor(){ return linesOfSettingsFile[5]; }

      //[Get the Background Color]
        public String GetLinkNameColor(){ return linesOfSettingsFile[6]; }

      //[Get the Remove Non-Compliant Rows Status]
        public boolean GetNonCompliantRowRemovalStatus(){ return Boolean.parseBoolean(linesOfSettingsFile[7]); }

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
              "false",

            //[Background Color]
              "black",

            //[Link Name Color]
              "blue",

            //[Remove Non-Compliant Rows]
              "true"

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


    //Compare changes between what is currently in place & what is the 'Original'
      private boolean StagedChangesDiffCheck(){

        //Parse all of the  updatedLinesSettingsFile  & compare with  linesOfSettingsFile  to check for differences
          for(short i=0; i < updatedLinesSettingsFile.size(); i++){

            //Difference found, return true
              if( !(updatedLinesSettingsFile.get(i).equals(linesOfSettingsFile[i])) ){ return true; }

          }

        //No Differences found, return false
          return false;

      }

  //-----------------------------------------------------------------------------------------------------

}