/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:
  Object representing both the page for & a single: "LinkFolder"
  Here users can add links, remove them, or schedule times/days that certain links will open when opening All links within a folder
  "LinkFolder(s)"  are just .TXT files containing links that are indexed: 0-n   as well as scheduled days of the week for links to run (should they have it)


[TO DO(s)]

 - Find a way to redo staged changes by detecting the user input of:  Ctrl + Y
    (add the 'undo change' to a Redo ArrayList before we remove it from the undoChangesArrayList)

 - When saving via the Save Button in the "Unsaved Changes"/Secondary Save/Cancel Window Page/Scene create a temporary text displaying "Successfully Saved" to notify user's
    (Do this since there is no confirmation text currently displayed which could lead users to believe their save was unsuccessful (or they missclicked))

 - Get the 'Pages' concept working, or make this a paid for version of the Application


[FIX]

 - You need to fix copying, deleting, & pasting into the text area(s) of the spreadsheet (link & days text area)
    this happens when the user Right-Click(s) with their mouse or touchpad & uses the dropdown functionality
      you simply need to add an action-event handler for these events to stage changes via:  setText("*Changes to be Saved");

*/


//[Packages]
//-------------------------------------------------
import javafx.scene.control.*;
import java.util.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.input.ScrollEvent;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

//File I/O
import java.io.*;	
import java.nio.file.Path;
import java.nio.file.Files;
//-------------------------------------------------


//[Object that loads the LinkFolder Page/Scene as well as data & manager]
public class LinkFolder{

  //[Elements]
  //-----------------------------------------------------------------------------------------

    //Stage for displaying relevant Scene(s)
      private Stage primeStage, secondaryStage; 

    //LinkFolder Scene & Unsaved Changes Scene
      private Scene linkFolderScene, unsavedChangesScene;

    //Labels
      private Label mainTitle, changesAlertLabel, editableStatusLabel, linkNameLabel;

    //TableView/SpreadSheet
      private TableView<Object[]> linkFolderSpreadSheet;

    //TextAreas
      private TextArea renameLinkFolderTxt, addLinkToLinkFolderTxt, daysOfWeekToExecuteLinkTxt, nameLinkTxt;

    //Input Field HBox(s)   [EXCEPT:  bottomButtonAlign]
      private HBox inputFieldBox, renameLinkFolderInputBox, addLinkToFolderInputBox, nameLinkInputBox, bottomButtonAlign;


    //Object/Link to the MainPage
      private MainPage mainPageObject;

    //String containing the LinkFolder File Path
    //  String containing the name of the LinkFolder
      private String linkFolderFilePath, linkFolderFileName, pausedLinksFilePath, linkNamesFilePath;

    //Contents of the LinkFolder File (allows us to remove & add links & rewrite quickly)
      private String[] linesOfLinkFolderFile;

    //List/Array of links/rows to Remove (dynamically allocated)
      private ArrayList<String> linkRowsToRemove;


    //Updated/New contents of the LinkFolder File
    //  Rewrite LinkFolderFile with these contents when the user clicks the green "Save" button
      private ArrayList<String> updatedLinesLinkFolderFile;

    //Array of ArrayList<String>
      private ArrayList<ArrayList<String>> undoLinesLinkFolderFileArray;

    //Track the number/index of a row the user has currently selected
      private short rowSelectedToOpen = -1;

    //Flags
      private boolean linksEditableFlag = false, userFocusedOnLink = false, fullExit = false;

    //[VBox]
      private VBox functionalityButtonBox, finalAlignment;

    //[Buttons]
      private Button setLinksAsEditableButton, saveButton;

    //[HashMap(s)]
      private HashMap<String, String> updatedPausedLinksMap;
        private HashMap<String, String> linkNamesMap;
          private HashMap<String, String> updatedLinksMap;


    //[Settings Object]
      private Settings settingsObject;

  //-----------------------------------------------------------------------------------------


  //[Constructor]
  //-------------------------------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public LinkFolder(Stage primaryStage, MainPage mainPageObject, Settings settingsObject){

        //[DEBUG!!]
          System.out.println("LinkFolder Constructor Called");


        //Set the primaryStage is for displaying any other pages or scenes specific to this object
          primeStage = primaryStage;

        //Create a new ArrayList<ArrayList<String>>
          undoLinesLinkFolderFileArray = new ArrayList<ArrayList<String>>();
          updatedLinesLinkFolderFile = new ArrayList<>();

        //Assign Objects
          this.mainPageObject = mainPageObject;
          this.settingsObject = settingsObject;


        //Define the FilePath to the PausedLinks File
          pausedLinksFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\PausedLinks.txt", System.getProperty("user.name"));


        //Create the HashMaps
          updatedPausedLinksMap = new HashMap<>();
            linkNamesMap = new HashMap<>();
              updatedLinksMap = new HashMap<>();


        //[Create the LinkFolder Scene]
        //  Labels, Buttons, TextBox(s), etc.

        //[Labels]
        //=======================================================================

          //[Main Title] - The LinkFolder's name
            mainTitle = new Label("<LinkFolder Name>");
              mainTitle.getStyleClass().add("welcomeHeader1");

          //[Changes Alert Label]
            changesAlertLabel = new Label("");
              changesAlertLabel.getStyleClass().add("changesAlertLabel");

          //[Editable Link(s) Status Label]
            editableStatusLabel = new Label("Off");
              editableStatusLabel.getStyleClass().add("editableStatusLabelOff");

          //Display the Link(s) name/tag
            linkNameLabel = new Label("");
              linkNameLabel.getStyleClass().add("linkNameLabel");
                linkNameLabel.setStyle( String.format("-fx-text-fill: %s;", settingsObject.GetLinkNameColor()) );

          //Set visibility to false (default)
            linkNameLabel.setVisible(false);

        //=======================================================================


        //[TextArea(s)]
        //====================================================================================================

          //TextArea/Input for Renaming LinkFolders, Adding, Removing, & Editing Links, Etc.
            renameLinkFolderTxt = new TextArea("");
              renameLinkFolderTxt.getStyleClass().add("renameLinkFolderInput");

          //TextArea/Input for Adding a Link to the user's LinkFolder
            addLinkToLinkFolderTxt = new TextArea("Add Link Here");
              addLinkToLinkFolderTxt.getStyleClass().add("linkFolderNameInput");

          //TextArea/Input for Naming a Link
            nameLinkTxt = new TextArea("Link Name Here");
              nameLinkTxt.getStyleClass().add("linkFolderNameInput");

          //TextArea/Input for deciding days of week to execute the link (only relevant if a shortcut is made)
            daysOfWeekToExecuteLinkTxt = new TextArea("Days of Week To Execute Link");
              daysOfWeekToExecuteLinkTxt.getStyleClass().add("linkFolderNameInput");

        //====================================================================================================


        //[Buttons]
        //========================================================================

          //Activate The Rename LinkFolder Input Box
            Button renameLinkFolderButton = new Button("Rename LinkFolder");
              renameLinkFolderButton.getStyleClass().add("regularButton1");

          //Activate The Insert Link Input Box
            Button addLinkToFolderButton = new Button("Add Link to Folder");
              addLinkToFolderButton.getStyleClass().add("regularButton1");

          //Create a Shortcut for the LinkFolder on the User's desktop
            Button createShortcutButton = new Button("Desktop Shortcut to Open all Available Links");
              createShortcutButton.getStyleClass().add("regularButton1");

          //Name or Rename a Link
            Button nameLinkButton = new Button("Name a Selected Link");
              nameLinkButton.getStyleClass().add("regularButton1");

          //Open the Link that has been selected
            Button openLinkButton = new Button("Open the Selected Link");
              openLinkButton.getStyleClass().add("regularButton1");

          //Set all Link's in the LinkFolder as editable
            setLinksAsEditableButton = new Button("Set Links As Editable");
              setLinksAsEditableButton.getStyleClass().add("regularButton1");

          //Pause the Selected Row
            Button pauseLinkButton = new Button("Pause Selected Row");
              pauseLinkButton.getStyleClass().add("regularButton1");

          //Remove all of the links that have been marked (radio buttons pressed)
            Button removeLinksButton = new Button("Remove All Marked Links");
              removeLinksButton.getStyleClass().add("regularButton1");

          //Exit the Scene (go Back to MainMenu/Page)
            Button goBackButton = new Button("Exit");
              goBackButton.getStyleClass().add("exitButton3");

          //Undo Changes
            Button undoButton = new Button("Undo");
              undoButton.getStyleClass().add("regularButton0");

          //Save Changes
            saveButton = new Button("Save");
              saveButton.getStyleClass().add("continueButton0");

          //Submit new LinkFolder Name
            Button submitLinkFolderNameButton = new Button("Submit");
              submitLinkFolderNameButton.getStyleClass().add("secondarySaveButton");

          //Submit a Link
            Button submitLinkButton = new Button("Submit");
              submitLinkButton.getStyleClass().add("secondarySaveButton");

          //Submit a Link's Name
            Button submitLinkNameButton = new Button("Submit");
              submitLinkNameButton.getStyleClass().add("secondarySaveButton");

        //========================================================================


        //Table or "Spreadsheet" to display the Links & their information to the user
        //=========================================================================================

          //Method for creating a new Spreadsheet
            CreateNewSpreadSheet();

        //=========================================================================================


        //[Action-Event Handling for Buttons, TextAreas, etc.]
        //=====================================================================

          //Rename a LinkFolder Button Pressed (Brings up Data Input Fields)
            renameLinkFolderButton.setOnAction(e -> {

              //[Return check]
              //  Do NOT let a user Rename a file when there are changes to be saved
                if(changesAlertLabel.getText().equals("*Changes to be Saved")){ TemporaryChangeAlert("Cannot Rename LinkFolder when there are Changes Staged", 2); return; }

              //Remove items from inputFieldBox & Return if they already exist within the HBox
                if(inputFieldBox.getChildren().contains(renameLinkFolderInputBox)){ inputFieldBox.getChildren().remove(0); return; }


              //Remove any existing items from the HBox: inputFieldBox
                else if(inputFieldBox.getChildren().size() > 0){ inputFieldBox.getChildren().remove(0); }

              //Add the new HBox  (do this regardless of empty status)
                inputFieldBox.getChildren().add(renameLinkFolderInputBox);

              //Set focus to the TextArea containing the Rename Folder
                TextArea renameTextArea = (TextArea)((HBox)inputFieldBox.getChildren().get(0)).getChildren().get(0);
                  renameTextArea.requestFocus();
                    renameTextArea.selectAll();

            });


          //[Name or Rename a Link]
            nameLinkButton.setOnAction(e -> {

              //[Return Check]:  User does NOT have a row selected, inform them
                if(rowSelectedToOpen < 0){ TemporaryChangeAlert("Cannot Name a Link when none have been Selected", 2); return; }


              //Collect the link @ rowSelectedToOpen [Used as a Key for the HashMap]
                String linkToName = String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]);


              //Place the HBox containing the  TextField  &  Submit  Button
              //  Also place the Link's  current name into the text area (default or pre-existing name)
                if(inputFieldBox.getChildren().size() == 0){

                  //Add the Input collection to the field box
                    inputFieldBox.getChildren().add(nameLinkInputBox);


                  //Check if the Link already exists within the hashmap (use the  selected row's link  as the key)
                  //  HashMap:  linkNamesMap
                    if(linkNamesMap.containsKey(linkToName)){ nameLinkTxt.setText(linkNamesMap.get(linkToName)); }

                  //Else, Place the currently selected Link's Default name into the text area
                    else{ nameLinkTxt.setText("Link" + rowSelectedToOpen); }


                  //Request Focus to the TextArea and Select All text within
                    nameLinkTxt.requestFocus(); nameLinkTxt.selectAll();

                }

              //Else, remove the inputFieldBox(s) items
                else{ inputFieldBox.getChildren().remove(0); }

            });


          //[Submit Link Name (or Rename)]
            submitLinkNameButton.setOnAction(e -> {

              //Gather the LinkName
                String linkName = nameLinkTxt.getText();


              //[Return Check]
              //  Link Name TextArea is empty
                if(rowSelectedToOpen == -1){ TemporaryChangeAlert("Please Select a Link to Name", 2); return; }


              //[User Clears the linknames text]
              //  Delete their hashmap entry (if it exists), empty inputLinkNameBox & return
                if(linkName.isEmpty()){

                  //Remove the name from the HashMap & updated LinkMap (if it exists)
                    linkNamesMap.remove(String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]).split("\t")[0]);


                  //Remove the Entry from the  .txt file
                    if( Files.exists( Path.of(linkNamesFilePath) ) ){

                      //[Try]
                        try{

                          //Collect all lines of the file
                            String[] linesOfLinkNamesFile = Files.readAllLines(Path.of(linkNamesFilePath)).toArray(new String[0]);;

                          //ArrayList containing the updated File contents
                            ArrayList<String> updatedLinesOfLinkNamesFile = new ArrayList<>();


                          //Parse and collect every line of the file, modify when necessary
                            for(String parsedLine : linesOfLinkNamesFile){

                              //Link Exists within file, remove it (do this via skipping)
                                if(parsedLine.split("\t")[0].equals(String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]).split("\t")[0])){ continue; }

                              //Else, collect the line
                                else{ updatedLinesOfLinkNamesFile.add(parsedLine); }

                            }


                          //Rewrite the updated contents to the file
                            Files.writeString(Path.of(linkNamesFilePath), String.join("\n", updatedLinesOfLinkNamesFile.toArray(new String[0])));

                        }

                      //Catch File IO Errors
                        catch(Exception fileIOError){ System.out.println("IO Error: " + fileIOError); }

                    }


                  //Close the Input Field
                    inputFieldBox.getChildren().remove(0);

                  //Update the LinkName & Inform the user of the success
                    LinkNameUpdate(); TemporaryChangeAlert("Link Name Removed", 2);


                  //Do NOT continue
                    return;

                }


              //Collect the link @ rowSelectedToOpen
                String linkToName = String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]);

              //[DEBUG!!!]
                System.out.println("Link We Want to Name: " + linkToName);


              //File already exists, parse its data & modify or add an entry as necessary
                if( Files.exists( Path.of(linkNamesFilePath) ) ){

                  //[Try]
                    try{

                      //Collect all lines of the file
                        String[] linesOfLinkNamesFile = Files.readAllLines(Path.of(linkNamesFilePath)).toArray(new String[0]);;

                      //ArrayList containing the updated File contents
                        ArrayList<String> updatedLinesLinkNamesFile = new ArrayList<>();

                      //Flag to check whether the LinkName exists within the file or not (used for appending new entries)
                        boolean linkNameExistsFlag = false;


                      //Parse and collect every line of the file, modify when necessary
                        for(String parsedLine : linesOfLinkNamesFile){

                          //If an entry for the link we are naming (renaming in this case) exists catch the line & modify it's data here
                            if(parsedLine.split("\t")[0].equals(linkToName)){

                              //Add the modified entry to the updatedLinesLinkNamesFile
                                updatedLinesLinkNamesFile.add( String.join("\t", linkToName, linkName) );

                              //Update the flag if the link we are naming is found!
                                linkNameExistsFlag = true;

                            }

                          //Else, collect the line as is
                            else{ updatedLinesLinkNamesFile.add(parsedLine); }

                        }

                      //If the entry does not already exist for the LinkName, add/create it here
                        if(!linkNameExistsFlag){ updatedLinesLinkNamesFile.add( String.join("\t", linkToName, linkName) ); }


                      //Rewrite the updated contents to the file
                        Files.writeString(Path.of(linkNamesFilePath), String.join("\n", updatedLinesLinkNamesFile.toArray(new String[0])));

                    }

                  //Catch File IO Errors
                    catch(Exception fileIOError){ System.out.println("IO Error: " + fileIOError); }

                }

              //Create  data\LinkNames\<LinkFolderName>-LinkNames.txt  if it DNE yet write our first entry
                else{

                  //[Try]
                  //  Write the Link & it's name to the File
                    try{ Files.writeString(Path.of(linkNamesFilePath), String.join("\t", linkToName, linkName)); }

                  //Catch Errors
                    catch(Exception fileException){ System.out.println("File Write Errors: " + fileException); }

                }

              //Modify the Link's entry in the HashMap  (creates a new entry if it DNE, else modifies an existing one)
                linkNamesMap.put(linkToName, linkName);

              //Update the Link Name Label
                linkNameLabel.setText(linkName);

              //Clear the input field box
                inputFieldBox.getChildren().remove(0);

              //Call the method to Update the LinkName Label
                LinkNameUpdate();

            });


          //[Submit LinkFolder Rename]
            submitLinkFolderNameButton.setOnAction(e -> {

              //Return if the TextBox is empty or the Name Matches the Existing one or another Existing LinkFolder
                if(    renameLinkFolderTxt.getText().equals(linkFolderFileName) 
                    || renameLinkFolderTxt.getText().isEmpty()
                    || Files.exists(Path.of(String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), renameLinkFolderTxt.getText())))
                ){ TemporaryChangeAlert("Rename Box Empty or Unchanged OR a LinkFolder with the name already exists", 2); return; }


              //Else, continue to save all of the current file's data to an Array of Strings, update the first line of the .txt parsed to the new name & save to a file with the new name

              //Update the lines of the LinkFolder Strings[]
                linesOfLinkFolderFile[0] = renameLinkFolderTxt.getText();


              //Save the data we have parsed to a .txt file under the newly entered LinkFolder's name
                try{ 

                  //Create a LinkFolder File with the updated naming & the same data
                    Files.writeString(Path.of( String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linesOfLinkFolderFile[0]) ), String.join("\n", linesOfLinkFolderFile)); 

                  //Delete the old LinkFolder File @ linkFolderFilePath
                    Files.delete(Path.of(linkFolderFilePath));


                  //Save the old name of the LinkFolderFile (check for Desktop Shortcut later)
                    String oldLinkFolderFileName = mainTitle.getText();

                  //Capture the Old LinkNames File Path
                    String oldLinkNamesFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\%s-LinkNames.txt", System.getProperty("user.name"), oldLinkFolderFileName);
  
                  //Capture the New LinkNames File Path
                    String newLinkNamesFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\%s-LinkNames.txt", System.getProperty("user.name"), renameLinkFolderTxt.getText());


                  //Update  'LinkNames.txt'  with the new naming  (if it exist per this particular LinkFolder)
                    if( Files.exists( Path.of(oldLinkNamesFilePath) ) ){

                      //Collect all lines of text from the old file
                        String[] linesOfLinkNamesFile = Files.readAllLines(Path.of(oldLinkNamesFilePath)).toArray(new String[0]);

                      //Rewrite a New file with the updated naming
                        Files.writeString( Path.of(newLinkNamesFilePath), String.join("\n", linesOfLinkNamesFile)); 

                      //Delete the Old File (since we are done)
                        Files.delete(Path.of(oldLinkNamesFilePath));

                    }


                  //Save the new name of the LinkFolder File
                    linkFolderFileName = linesOfLinkFolderFile[0];

                  //Empty old data
                    linesOfLinkFolderFile = null;

                  //Empty All previous/existing data before opening the new LinkFolder
                    linkFolderSpreadSheet.getItems().clear();
                    linkFolderSpreadSheet.refresh();


                  //Update the File Path to the New LinkFolder's file
                    linkFolderFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linkFolderFileName);


                  //Update the Label informing the user
                    if(changesAlertLabel.getText().equals("*Changes to be Saved")){ changesAlertLabel.setText(""); }

                  //Remove the item from the input box
                    inputFieldBox.getChildren().clear();


                  //Then call the method OpenLinkFolder() with the new LinkFolder's path
                    OpenLinkFolder( linkFolderFilePath );


                  //String containing the path to the user's desktop
                    String userDesktopPathString = String.format("C:\\Users\\%s\\OneDrive\\Desktop\\", System.getProperty("user.name"));


                  //If  [PausedLinks.txt]  exists, parse all of the lines & edit those with the old linkFolder name to the new naming
                    if(Files.exists(Path.of(pausedLinksFilePath))){

                      //[Try]
                        try{

                          //Collect all lines of data from the  PausedLinks  file
                						String[] pausedLinksLines = Files.readAllLines(Path.of(pausedLinksFilePath)).toArray(new String[0]);

                          //ArrayList containing the modified data
                            ArrayList<String> modifiedPausedLinksLines = new ArrayList<>();


                          //Parse over all the lines of PausedLinks
                            for(String parsedLine : pausedLinksLines){

                              //[Link Needing Renaming Found]
                                if(parsedLine.split("\t")[2].equals(oldLinkFolderFileName)){

                                  //Build the String with the updated naming
                                    String updatedString = String.format(parsedLine.split("\t")[0] + "\t" + parsedLine.split("\t")[1] + "\t" + linkFolderFileName);

                                  //Add the new string to the modified Links File
                                    modifiedPausedLinksLines.add(updatedString);

                                }

                              //Else, collect the line as is
                                else{ modifiedPausedLinksLines.add(parsedLine); }

                            }

                          //Rewrite the data to the .txt file
                            Files.writeString(Path.of(pausedLinksFilePath), String.join("\n", modifiedPausedLinksLines.toArray(new String[0])));

                        }

                      //[Catch]
                        catch(Exception fileIOError){ System.out.println("Paused Links Renaming Error: " + fileIOError); }
                    }


                  //If the LinkFolder has a Desktop Shortcut, create a new one with the new naming & delete the old
                    if( Files.exists(Path.of(userDesktopPathString + oldLinkFolderFileName + ".lnk")) ){

                      //Delete the old Shortcut & Create a new via:  CreateShortcut.exe
                        Files.delete(Path.of(userDesktopPathString + oldLinkFolderFileName + ".lnk"));

                      //Create a new Shortcut

                      //[PRE-RELEASE RUN]
                        String consoleLessCommand = new String( new ProcessBuilder("..\\executables\\CreateShortcut.exe", String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linkFolderFileName)).start().getInputStream().readAllBytes() );


                      //Inform the user olorf the updated name (any staged changes will be lost)
                        TemporaryChangeAlert("LinkFolder & it's Desktop Shortcut Successfully Renamed", 2);

                    }

                  //Else, there is no Shortcut, proceed with regular update notification
                    else{ TemporaryChangeAlert("LinkFolder Successfully Renamed", 2); }

                }

              //Catch Exceptions
                catch(Exception e1){ System.out.println("FILE IO Error when Renaming LinkFolder: " + e1); }

            });


          //Add a Link to the LinkFolder Button pressed (load the:  addLinkToFolderInputBox)
            addLinkToFolderButton.setOnAction(e -> {

              //Remove items from inputFieldBox & Return if they already exist within the HBox
                if(inputFieldBox.getChildren().contains(addLinkToFolderInputBox)){ inputFieldBox.getChildren().remove(0); return; }

              //Remove any existing items from the HBox: inputFieldBox
                else if(inputFieldBox.getChildren().size() > 0){ inputFieldBox.getChildren().remove(0); }

              //Add the new HBox  (do this regardless of empty status)
                inputFieldBox.getChildren().add(addLinkToFolderInputBox);

              //Request the user's focus to the textArea 

              //Get the HBox you just added
                HBox addLinkHBox = (HBox)inputFieldBox.getChildren().get(inputFieldBox.getChildren().size() - 1);

              //Get the TextArea inside that HBox
                TextArea addLinkTextArea = (TextArea)addLinkHBox.getChildren().get(0);

              //Focus the TextArea & Select all the Text
                addLinkTextArea.requestFocus();
                  addLinkTextArea.selectAll();

            });


          //[Key Handling]
            addLinkToLinkFolderTxt.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[ENTER]
              //  Block the Key, Switch focus to the Submit Button if the user tries & the name isn't empty
                if(keyPressed.getCode() == KeyCode.ENTER){ keyPressed.consume(); if( !(addLinkToLinkFolderTxt.getText().isEmpty()) ){ submitLinkButton.requestFocus(); } }

              //[TAB]
              //  Move the user's focus to the daysOfWeekToExecuteLinkTxt
                else if(keyPressed.getCode() == KeyCode.TAB){

                  //Ignore the TAB key
                    keyPressed.consume();

                  //Request the user's focus to the text area
                    daysOfWeekToExecuteLinkTxt.requestFocus();

                  //If not empty, select all text
                    if(daysOfWeekToExecuteLinkTxt.getText().length() > 0){ daysOfWeekToExecuteLinkTxt.selectAll(); }

                }

              //Else, do nothing

            });

          //Clear any default text: Add Link Here
            addLinkToLinkFolderTxt.setOnMouseClicked(e -> { if(addLinkToLinkFolderTxt.getText().equals("Add Link Here")){ addLinkToLinkFolderTxt.setText(""); } });


          //[Key Handling]
            daysOfWeekToExecuteLinkTxt.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[ENTER]
              //  Block the Key, Switch focus to the Submit Button if the user tries & the name isn't empty
                if(keyPressed.getCode() == KeyCode.ENTER){ keyPressed.consume(); if( !(daysOfWeekToExecuteLinkTxt.getText().isEmpty()) ){ submitLinkButton.requestFocus(); } }

              //[TAB]
              //  Move the user's focus to the daysOfWeekToExecuteLinkTxt
                else if(keyPressed.getCode() == KeyCode.TAB){ keyPressed.consume(); addLinkToLinkFolderTxt.requestFocus(); }

              //Else, do nothing

            });

          //[Space Key Blocking]: Handle spaces AFTER they have been typed (trying to do it as they were being presssed was being wonky for some reason)
              daysOfWeekToExecuteLinkTxt.addEventFilter(KeyEvent.KEY_TYPED, keyPressed -> {

                //Catch the Space Key via it's code
                //Consume the Space, replace with a "/" and reposition the caret behind the new char "/"
                  if(keyPressed.getCharacter().equals(" ")){ keyPressed.consume(); daysOfWeekToExecuteLinkTxt.setText(daysOfWeekToExecuteLinkTxt.getText() + "/"); daysOfWeekToExecuteLinkTxt.positionCaret(daysOfWeekToExecuteLinkTxt.getText().length()); }
              });

          //Clear any default text: Days of Week to Execute Link
            daysOfWeekToExecuteLinkTxt.setOnMouseClicked(e -> { if(daysOfWeekToExecuteLinkTxt.getText().equals("Days of Week To Execute Link")){ daysOfWeekToExecuteLinkTxt.setText(""); } });


          //Insert a Link Submission Button Pressed (user is trying to save a Link they have entered into the TextBoxes)
            submitLinkButton.setOnAction(e0 -> {

              //[10 Link Max Limit]
              //  May remove this later once we introduce 'Pages'
                if(NumberNonEmptyRows() >= 10){ TemporaryChangeAlert("Maximum Amount of Links met (10)", 2); return; }


//[TO DO!!]
//  Add a handler to catch mistakes in the user's date format, if any exist ('formatting' being:  Mon/Tue/etc. ), if there are errors, we will use "Everyday"
//    Add a handler to make sure weblinks (https) & machine path(s) (C:\)  follow correct syntax/exist!
//    Parse  Link  &  Days of Week txt & ensure correct syntax is being used!!


              //Check if a Link has been Entered, this can be either a Web Link ("http || https") OR a link to a Local App (".exe || .lnk")
              //  Return if the Link inserted is NOT valid
                if(addLinkToLinkFolderTxt.getText().isEmpty() /* || !(DaysOfWeekSyntaxCheck(addLinkToLinkFolderTxt.getText()))*/ ){ return; }


              //Create the updated lines of the LinkFolder file (if it has not been created already)
                if(updatedLinesLinkFolderFile.isEmpty()){ PopulateUpdatedLines(); }


              //If there are no previous changes staged, save the original file  a part of [Undo] History
                if(undoLinesLinkFolderFileArray.isEmpty()){ undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) ); }

              //Else, saved the last 'updatedLines' as this is the last version we can revert back to before adding the new link
                else{ undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) ); }


              //['Everyday' Fill/Return Check]
                if( daysOfWeekToExecuteLinkTxt.getText().equals("Days of Week To Execute Link") || daysOfWeekToExecuteLinkTxt.getText().isEmpty() ){

                  //Update  updatedLinesLinkFolderFile  <ArrayList String[]>  to contain/stage the new link to be saved
                    updatedLinesLinkFolderFile.add( String.join("\t", addLinkToLinkFolderTxt.getText(), "Everyday") );

                  //Add the new Link to the TableView/LinkFolderSpreadsheet
                    linkFolderSpreadSheet.getItems().add(new String[]{addLinkToLinkFolderTxt.getText(), "Everyday", "false"});

                  //Clear the Enter Link TextArea
                    addLinkToLinkFolderTxt.clear();

                  //Clear the Enter Link TextArea
                    addLinkToLinkFolderTxt.clear();
                      daysOfWeekToExecuteLinkTxt.clear();


//[IMPLEMENT A USER SETTINGS CHECK HERE]
//  Give the user a choice between either
//    - keeping the window for adding new links open or 
//    - close the window everytime a link is submitted

                  //Set the user's focus back to the addLinkToLinkFolderTxt
                    //addLinkToLinkFolderTxt.requestFocus();

                  //Close the Window/Remove from  inputFieldBox
                    inputFieldBox.getChildren().remove(0);


                  //Differences found, set the changes to be saved
                    if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }
                    
                  //Else, no differences found, all contents have been returned to their original form
                    else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }


                  //Do not continue
                    return;

                }

              //Else, add what the user has added (do a Day(s) of Week Syntax check here!)

              //Update  updatedLinesLinkFolderFile  <ArrayList String[]>  to contain/stage the new link to be saved
                updatedLinesLinkFolderFile.add( String.join("\t", addLinkToLinkFolderTxt.getText(), daysOfWeekToExecuteLinkTxt.getText()) );

              //Add the new Link to the TableView/LinkFolderSpreadsheet
                linkFolderSpreadSheet.getItems().add(new String[]{addLinkToLinkFolderTxt.getText(), daysOfWeekToExecuteLinkTxt.getText(), "false"});

              //Clear the Enter Link TextArea
                addLinkToLinkFolderTxt.clear();
                  daysOfWeekToExecuteLinkTxt.clear();


//[IMPLEMENT A USER SETTINGS CHECK HERE]
//  Give the user a choice between either
//    - keeping the window for adding new links open or 
//    - close the window everytime a link is submitted

              //Set the user's focus back to the addLinkToLinkFolderTxt
                //addLinkToLinkFolderTxt.requestFocus();

              //Close the Window/Remove from  inputFieldBox
                inputFieldBox.getChildren().remove(0);


              //Differences found, set the changes to be saved
                if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }
                
              //Else, no differences found, all contents have been returned to their original form
                else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

            });


          //[Entered Key Blocking]: Renaming a LinkFolder
          //  Blocking:  Return/Enter  key/selecting [Submit] for the user
            renameLinkFolderTxt.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //Do NOT let the user enter '/n'/ENTER into the TextArea
              //  Switch focus to the Submit Button if the user tries & the name isn't empty
                if(keyPressed.getCode() == KeyCode.ENTER || keyPressed.getCode() == KeyCode.TAB){ keyPressed.consume(); if( !(renameLinkFolderTxt.getText().isEmpty()) ){ submitLinkFolderNameButton.requestFocus(); } }

              //Else, do nothing

            });


          //[Key Handling]
            nameLinkTxt.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[ENTER]
              //  Block the Key, Switch focus to the Submit Button if the user tries & the name isn't empty
                if(keyPressed.getCode() == KeyCode.ENTER || keyPressed.getCode() == KeyCode.TAB){ keyPressed.consume(); submitLinkNameButton.requestFocus(); }

            });


          //Open the Link Selected (Should work regardless of date given? {current state})
            openLinkButton.setOnAction(e -> {

              //[Return Check]
                if(rowSelectedToOpen == -1 || linksEditableFlag || linkFolderSpreadSheet.getItems().size() <= 0){ return; }

              //Else, call upon the method for opening the given Link
                CallWindowlessRun( String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]), "N" );

            });


          //Button to allow the user to make all of the links in the LinkFolder editable
            setLinksAsEditableButton.setOnAction(e -> {

              //Do a flag check, if flag is ON make all  [Links NOT Editable]
                if(linksEditableFlag){

                  //Update the On/Off Label to OFF
                    editableStatusLabel.setText("Off");
                      //Set the styling of the text to green via the CSS Class
                        editableStatusLabel.getStyleClass().add("editableStatusLabelOff");
                        editableStatusLabel.getStyleClass().remove("editableStatusLabelOn");

                  //Access the linkFolderSpreadSheet and find LinkTextArea(s) via the class applied
                    for(Node parsedNode : linkFolderSpreadSheet.lookupAll(".linkTextBox")){

                      //Identify TextArea(s)
                        if(parsedNode instanceof TextArea linkTextBox){

                          //Update the Styling & set the TextArea as  Non-Selectable
                            linkTextBox.setStyle("-fx-background-color: transparent;" + "-fx-control-inner-background: transparent;" + "-fx-text-inner-color: black;");
                              linkTextBox.setEditable(false); linkTextBox.setMouseTransparent(true); linkTextBox.setFocusTraversable(false);

                        }

                    }


                  //Update the flag (Links are NOW Editable)
                    linksEditableFlag = false; 

                  //Do a return!!
                    return; 
                }


              //Else, Flag is OFF make all  [Links EDITABLE]

              //Update the On/Off Label to ON
                editableStatusLabel.setText("On");
                  //Set the styling of the text to green via the CSS Class
                    editableStatusLabel.getStyleClass().add("editableStatusLabelOn");
                    editableStatusLabel.getStyleClass().remove("editableStatusLabelOff");

              //Access the linkFolderSpreadSheet and find LinkTextArea(s) via the class applied
                for(Node parsedNode : linkFolderSpreadSheet.lookupAll(".linkTextBox")) {

                  //Identify TextArea(s)
                    if(parsedNode instanceof TextArea linkTextBox){

                      //Update the Styling & set the TextArea as  Non-Selectable
                        linkTextBox.setStyle("-fx-background-color: transparent;" + "-fx-control-inner-background: transparent;" + "-fx-text-inner-color: black;");
                          linkTextBox.setEditable(true); linkTextBox.setMouseTransparent(false); linkTextBox.setFocusTraversable(true);

                    }

                }

              //Update the flag (Links are NOW Editable)
                linksEditableFlag = true; 

            });


          //Button to Create a Shortcut on the user's Desktop for the LinkFolder (this shortcut opens all Links in the folder for the day)
            createShortcutButton.setOnAction(e -> {

              //Start a process with the executable to Create the Shortcut (IF the shortcut file DNE already)
                try{

                  //Create the Command & capture output

                  //[PRE-RELEASE RUN]
                    String consoleLessCommand = new String( new ProcessBuilder("..\\executables\\CreateShortcut.exe", String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), mainTitle.getText())).start().getInputStream().readAllBytes() );


                  //If there are changes to be saved update the changesAlertLabel
                  //  Handle a changes alert label too (using a ternary operator for that)
                    TemporaryChangeAlert("Desktop Shortcut Successfully Created", 2);

                  //Check the output of the command
                    System.out.println(consoleLessCommand);

                }

              //Catch any errors with the process attempt
                catch(Exception error0){ System.out.println("Error trying to Create a Shortcut: " + error0); }

            });

          //Pause the Selected Link
            pauseLinkButton.setOnAction(e -> {

              //Proceed with the method if these conditions are met
                if((inputFieldBox.getChildrenUnmodifiable().size() == 0) && (ButtonInFocus())){ PauseTheSelectedRow(); }

            });

          //Remove all Checkmarked links
            removeLinksButton.setOnAction(e -> {

              //Remove any existing items from the HBox: inputFieldBox
                if(inputFieldBox.getChildren().size() > 0){ inputFieldBox.getChildren().remove(0); }


              //Save the rowSelectedToOpen (we will adjust this later)
                short oldRowSelectedToOpenValue = rowSelectedToOpen;
                  rowSelectedToOpen = -1;

              //Count of LinkFolder's/Rows marked
                short markedRowCount = 0;

              //Parse the tableView and collect all of the rows/strings that have been marked for removal
              //  Count the number of linkFolders marked as we go too
                for(Object[] parsedRow : linkFolderSpreadSheet.getItems()){

                  //Check if the row is marked for removal
                  //  if the Row is marked for removal save the Link (best/most accurate way to identify the row in the .txt too)
                    if(parsedRow[2] == "true"){ markedRowCount++; }

                }

              //If we count none, return (no LinkFolder's have been marked)
                if(markedRowCount == 0){ return; }


              //Rows/Strings to remove from the TableView & LinkFolder File ()
                if(linkRowsToRemove == null && updatedLinesLinkFolderFile == null){ linkRowsToRemove = new ArrayList<>(); updatedLinesLinkFolderFile = new ArrayList<>(); }

              //Double check for linkRowsToRemove
                else if(linkRowsToRemove == null ){ linkRowsToRemove = new ArrayList<>(); }


              //Collect all of the row Objects we want to remove
                ArrayList<Object[]> rowsToRemoveList = new ArrayList<>();


              //Parse the tableView and collect all of the rows/strings that have been marked for removal
              //  Count the number of linkFolders marked as we go too
                for(Object[] parsedRow : linkFolderSpreadSheet.getItems()){

                  //Check if the row is marked for removal
                  //  if the Row is marked for removal save the Link (best/most accurate way to identify the row in the .txt too)
                    if(parsedRow[2] == "true"){ linkRowsToRemove.add((String)parsedRow[0]); rowsToRemoveList.add(parsedRow); }

                }


              //Remove the Links/Rows from the TableView
              //  Backwards traverse to avoid index issues after removing rows (if we do at all)
                for(short i = (short)(linkFolderSpreadSheet.getItems().size()-1); i > -1; i--){

                  //Remove the Marked Link
                    if(linkRowsToRemove.contains(linkFolderSpreadSheet.getItems().get(i)[0])){ linkFolderSpreadSheet.getItems().remove(i); linkFolderSpreadSheet.refresh(); }

                }


              //Do the following if [updatedLinesLinkFolderFile] is empty 
                if(updatedLinesLinkFolderFile.isEmpty()){

                  //Save the contents of the File EXCLUDING the Lines containing the links we want to remove
                    for(short i = 0; i < linesOfLinkFolderFile.length; i++){

                      //Save the Line if it is not a marked link/line/row to remove
                        if(!linkRowsToRemove.contains(linesOfLinkFolderFile[i].split("\t")[0])){ updatedLinesLinkFolderFile.add((String)linesOfLinkFolderFile[i]); }

                      //Else, do nothing
                    }


                  //Add  [linesOfLinkFolderFile]  to the  undoLinesLinkFolderFileArray  
                    undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) );

                }

              //Else, remove the links to remove from 'updatedLinesLinkFolderFile'  (i.e. previous changes staged but unchanged)
                else{

                  //Add updatedLinesLinkFolder (BEFORE WE UPDATE IT) to undoLinesLinkFolderFile 
                    undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) );

                  //Parse all items in updatedLinesLinkFolderFile
                  //  (DO THIS IN REVERSE TO AVOID LENGTH & INDEX ISSUES)
                    for(short i = (short)(updatedLinesLinkFolderFile.size()-1); i > -1; i--){

                      //Remove the Row IF necessary
                        if(linkRowsToRemove.contains(updatedLinesLinkFolderFile.get(i).split("\t")[0])){ updatedLinesLinkFolderFile.remove(i); System.out.println("Removing a Link from updatedLines"); }
                    }

                }


              //Clear the rows we are to remove (in case the user uses the [Undo] button at all )
                linkRowsToRemove.clear();


              //Adjust the rowSelectedToOpen (if it exceeds the new length)
                if(oldRowSelectedToOpenValue > linkFolderSpreadSheet.getItems().size()-1){ rowSelectedToOpen = (short)((linkFolderSpreadSheet.getItems().size())-1); }

              //Else, set the rowSelectedBackToOpen back to what it was
                else{ rowSelectedToOpen = oldRowSelectedToOpenValue; System.out.println("Else, Setting the RowSelected Back to What it was"); }

              //Update the LinkName after the indexing adjustment
                LinkNameUpdate();


              //[NOTE!!]
              //  Fixed up some bugs here, but I could have introduced some new ones so keep an eye on this area for now

              //LinkFolderSpreadSheet is empty, set rowSelectedToOpen to -1  & clear & refresh the spreadsheet
                if(linkFolderSpreadSheet.getItems().size() == 0){ linkFolderSpreadSheet = null; CreateNewSpreadSheet(); finalAlignment.getChildren().set(4, linkFolderSpreadSheet); linkFolderSpreadSheet.refresh(); }

              //Allow JavaFX to process the updated TableView
              //  Significantly Helped by: OpenAI ChatGPT (GPT-6), accessed November 9, 2026.
                if(linkFolderSpreadSheet.getItems().size() != 0){
                
                  Platform.runLater(() -> {

                    //Apply the CSS & layout (since we refreshed the page)
                      linkFolderSpreadSheet.applyCss();
                        linkFolderSpreadSheet.layout();

                    //Highlight rows AFTER layout & CSS implementation
                      HighlightSpreadSheetRow();

                  });

                }


              //Differences found, set the changes to be saved
                if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }
                
              //Else, no differences found, all contents have been returned to their original form
                else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

            });


          //Save changes to the .txt file
            saveButton.setOnAction(e -> {

              //[Return Check]: If there are no changes to be saved
              //  May have to add another check for  updatedLinesLinkFolderFile  either being NULL or EMPTY
                if(changesAlertLabel.getText().isEmpty()){ return; }


              //Clear the Changes Alert Label (since we passed the return check)
                changesAlertLabel.setText("");


              //Secondary Stage Check (edge case)
                if(secondaryStage != null){

                  //Close the Secondary Stage (if it is opened)
                    if(secondaryStage.isShowing() && secondaryStage.getScene() != null){ secondaryStage.close(); }

                }


              //Write the contents of the secondArray to the LinkFolder's .TXT file (this will be the same for every)
              //  The Second array will contain the updated content of the LinkFolder
                try{

                  //Catch Errors/empty rows & remove them
                  //  Parse all of the [updatedLinesLinkFolderFile]  from index 1 onward (0th contains the LinkFolder's Name)
                    for(short i=1; i < updatedLinesLinkFolderFile.size(); i++){

                      //Remove the Row IF it's data does not meet the minimum length requirement
                        if(updatedLinesLinkFolderFile.get(i).length() <= 9){

                          //Inform the user why their Row was deleted/removed
                            TemporaryChangeAlert("Removed a Non-Compliant Row (Length of [Link] & [Day(s)] Text <= 9)", 2);

                          //Remove the Non-Compliant Row
                            updatedLinesLinkFolderFile.remove(i); 

                        }

                      }

                  //[Do a Check of the final item]  (check for size 2 bc of 0th line containing the LinkFolder's title)
                    if(updatedLinesLinkFolderFile.size() == 2 && updatedLinesLinkFolderFile.get(1).length() <= 9){ updatedLinesLinkFolderFile.remove(1); }


                  //Check if the:  'LinkNames.txt' exist for this file (if so, we will continue to update any modified links [this way a user does not have to rename])
                  //  Remove old links from  'LinkNames.txt' that no longer exist/have been modified
                    if( Files.exists( Path.of(linkNamesFilePath) ) ){

                      //[Try]
                        try{

                          //Collect all the Link Names of the File
                            String[] linesOfLinkNamesFile = Files.readAllLines(Path.of(linkNamesFilePath)).toArray(new String[0]);

                          //ArrayList used to write updated contents to the 'LinkNames.txt'
                            ArrayList<String> updatedLinesOfLinkNamesFile = new ArrayList<>();


                          //Parse the 'LinkNames.txt' File 
                          //  Collect lines & update those that have changed, remove those that no longer exist
                            for(String parsedLine : linesOfLinkNamesFile){

                              //Check if the parsed line is an edited link, if so create an updated entry
                              //  Must also exist within the hashmap, which we will also have to update
                                if(    (updatedLinksMap.containsKey(parsedLine.split("\t")[0]))
                                    && (linkNamesMap.containsKey(parsedLine.split("\t")[0]))
                                ){

                                  //Create the updated entry
                                    updatedLinesOfLinkNamesFile.add( String.join("\t", updatedLinksMap.get(parsedLine.split("\t")[0]), linkNamesMap.get(parsedLine.split("\t")[0]) ) );

                                  //Create a new HashMap reference
                                    linkNamesMap.put(updatedLinksMap.get(parsedLine.split("\t")[0]), linkNamesMap.get(parsedLine.split("\t")[0]));

                                  //Remove the old reference from the hashmap (do not do so if the link is unmodified from it's original, strange edge case issue if not)
                                    if(!updatedLinksMap.get(parsedLine.split("\t")[0]).equals(parsedLine.split("\t")[0])){ linkNamesMap.remove(parsedLine.split("\t")[0]); }

                                }

                              //Collect the link if it exists within the updatedLinesOfLinkFolder file currently
                                else if(LinkExistsInUpdatedLines(parsedLine.split("\t")[0])){ updatedLinesOfLinkNamesFile.add(parsedLine); }

                              //Else, do not collect the line (link has since been removed & no longer exists)

                            }

                          //Write the updated contents to the  'LinkNames.txt'
                            Files.writeString(Path.of(linkNamesFilePath), String.join("\n", updatedLinesOfLinkNamesFile.toArray(new String[0])));

                        }

                      //Catch Errors
                        catch(Exception linkNameFileError){ System.out.println("\nLink Name File Error" ); linkNameFileError.printStackTrace(); }

                    }


                  //Write the New File data to the LinkFolder we currently have open
                    Files.writeString(Path.of(linkFolderFilePath), String.join("\n", updatedLinesLinkFolderFile.toArray(new String[0])));

                  //Update read of the LinkFolder file's contents
                    linesOfLinkFolderFile = updatedLinesLinkFolderFile.toArray(new String[0]);


                  //Clear the contents of the undoLinesLinkFolderFileArray (if they exist)
                    undoLinesLinkFolderFileArray.clear();


//[TO DO!!]
//  Stress test the program  WITHOUT  the Code below (keep commented out while testing)
//
//[UPDATE: 12/3/26]
//  Tested it a bit & no issues so far, keep an eye on the save button just in case, but I should be good to remove 

//[Unecessary?]
/*
  
                //Clear & RePopulate the linkFolderSpreadSheet
                    linkFolderSpreadSheet.getItems().clear(); PopulateLinkFolderSpreadSheet();

                  //Allow JavaFX to process the updated TableView
                  //  Helped by: OpenAI ChatGPT (GPT-6), accessed November 9, 2026.
                    Platform.runLater(() -> {

                      //Apply the CSS & layout (since we refreshed the page)
                        linkFolderSpreadSheet.applyCss();
                          linkFolderSpreadSheet.layout();

                      //Highlight rows AFTER layout & CSS implementation
                        HighlightSpreadSheetRow();

                    });

                  //Refresh the SpreadSheet (sometimes creates a phantom selection)
                    linkFolderSpreadSheet.refresh();

//*/


                  //Clear the TextBox for adding a new link
                    addLinkToLinkFolderTxt.clear();


                  //Remove any existing items from the HBox: inputFieldBox
                    if(inputFieldBox.getChildren().size() > 0){ inputFieldBox.getChildren().remove(0); }

                  //Update Link Editability status
                    editableStatusLabel.setText("Off");
                      editableStatusLabel.getStyleClass().remove("editableStatusLabelOn");
                      editableStatusLabel.getStyleClass().add("editableStatusLabelOff");

                  //Turn off flag too
                    linksEditableFlag = false;


                  //PausedLinks.txt  exists, do our audit to remove any non-existent links
                    if(Files.exists(Path.of(pausedLinksFilePath))){

                      //Holds the Lines of the PausedLinksFile
                        String[] linesOfPausedLinksFile;

                      //ArrayList used for updating the contents of  PausedLinks.txt
                        ArrayList<String> updatedPausedLinks;


                      //There are Paused Links to be Edited
                        if(!updatedPausedLinksMap.isEmpty()){


                          //[Try]:  Update Edited Paused Links within   PausedLinks.txt  IF they are paused
                            try{

                              //All of the PausedLink(s) lines of Text
                                linesOfPausedLinksFile = Files.readAllLines(Path.of(pausedLinksFilePath)).toArray(new String[0]);

                              //ArrayList containing the updated data
                                updatedPausedLinks = new ArrayList<>();


                              //Parse the linesOfPausedLinksFile
                                for(String parsedLine : linesOfPausedLinksFile){

                                  //Link Parsed is part of the LinkFolder & it's link contains the 
                                    if(   (parsedLine.split("\t")[2].equals(mainTitle.getText()))
                                      &&  (updatedPausedLinksMap.containsKey(parsedLine.split("\t")[0]))
                                    ){

                                      //String containing the updated information
                                        String updatedString = String.join("\t", updatedPausedLinksMap.get(parsedLine.split("\t")[0]), parsedLine.split("\t")[1], parsedLine.split("\t")[2]);

                                      //Add the String to the updatedPausedLinks 
                                        updatedPausedLinks.add(updatedString);

                                    }

                                  //Else, collect the line as is
                                    else{ updatedPausedLinks.add(parsedLine); }

                                }


                              //Rewrite  PausedLinks.txt  with the updated data
                                Files.writeString(Path.of(pausedLinksFilePath), String.join("\n", updatedPausedLinks.toArray(new String[0])));

                              //Clear the HashMap (fresh start)
                                updatedPausedLinksMap.clear();

                            }

                          //[Catch]
                            catch(Exception errorException){ System.out.println("PausedLinks IO Error when Updating Links to their Update versions: \n\t" + errorException); }

                        }


                      //[Try]:  Remove DeadLinks from  PausedLinks.txt
                        try{

                          //[Collect Links that no longer exist in  PausedLinks.txt]
                          //-----------------------------------------------------------------------------------------------------------------------------------------

                            //All of the PausedLink(s) lines of Text
                              linesOfPausedLinksFile = Files.readAllLines(Path.of(pausedLinksFilePath)).toArray(new String[0]);

                            //ArrayList containing all of the  nonExistentLinks
                              ArrayList<String> nonExistentLinks = new ArrayList<>();


                            //Parse the linesOfPausedLinksFile (we want to see if these links exist)
                              for(String parsedLine : linesOfPausedLinksFile){

                                //Flag to track whether or not the link is found (resets for every new:  parsedLine)
                                  boolean pausedLinkFound = false;


                                //Skip 'parsedLine' if it does NOT relate/contain the nametage to our current linkfolder
                                  if(!(parsedLine.split("\t")[2].equals(mainTitle.getText()))){ continue; }

                                //Parse all of the rows/links of   linkFolderSpreadSheet
                                  for(short i=0; i < NumberNonEmptyRows(); i++){

                                    //If the Link & LinkName matches, set flag to true & break since it exists & there is nothing to collect  parsedLine.split("\t")[2].equals(mainTitle.getText())
                                      if(  (parsedLine.split("\t")[2].equals(mainTitle.getText()))
                                        && (parsedLine.split("\t")[0].equals(linkFolderSpreadSheet.getItems().get(i)[0]))
                                      ){

                                        //Update Flag
                                          pausedLinkFound = true;

                                        //Link Found, end search
                                          break;

                                      }

                                    //Else, set to false
                                      else{ pausedLinkFound = false; }

                                  }

                                //If the PausedLink was never found, add it to our ArrayList of Links to be removed from PausedLinks.txt
                                //  (do this since it is dead/DNE in the SpreadSheet anymore)
                                  if(!pausedLinkFound){ nonExistentLinks.add(parsedLine); }

                              }


                          //[Remove any  Non-Existent Links  from  PausedLinks.txt]
                          //-----------------------------------------------------------------------------------------------------------------------------------------

                            //Updated contents of  PausedLinks.txt  (we will be writing contents)
                              updatedPausedLinks = new ArrayList<>();


                            //Parse all lines of:  PausedLinks.txt  also parse all  nonExistentLinks  to see if there is a match, if there is do NOT collect the link
                            //  if there is not a match collect the line as such
                              for(String parsedLine : linesOfPausedLinksFile){

                                //Flag for determining whether we will collect,  parsedLine  or not
                                  boolean collectParsedLine = true; 


                                //Parse all of the nonExistent links
                                  for(String nonExistentLink : nonExistentLinks){

                                    //Link marked for removal, do NOT collect
                                      if(parsedLine.equals(nonExistentLink)){ collectParsedLine = false; break; }

                                  }

                                //Collect the parsedLine based on the flag
                                  if(collectParsedLine){ updatedPausedLinks.add(parsedLine); }

                              }


                            //Rewrite PausedLinks.txt with the updated information
                              Files.writeString(Path.of(pausedLinksFilePath), String.join("\n", updatedPausedLinks.toArray(new String[0])));

                        }

                      //[Catch]
                        catch(Exception pausedLinksIOError){ System.out.println("Paused Links Non-Existent link Removal Error: " + pausedLinksIOError); }

                    }

                  //[DEBUG!!]
                    System.out.println("\nCONTENTS SAVED"); 

//[TO DO!!]
//  Possibly do a settings check here?

                  //Set row selected to open back to -1
                    //rowSelectedToOpen = -1;


                  //Re-highlight the row selected
                    HighlightSpreadSheetRow();

                  //Update the Link Name
                    LinkNameUpdate();


                  //Clear the updatedLinksMap
                    updatedLinksMap.clear();

                }

              //Catch Errors
                catch(Exception error){ System.out.println("Error Saving File Contents: " + error); }

            });


          //Undo any action taken
            undoButton.setOnAction(e -> {

              //Return case for no data to undo
                if(undoLinesLinkFolderFileArray.isEmpty()){ return; }

              //Remove any existing items from the HBox: inputFieldBox
                if(inputFieldBox.getChildren().size() > 0){ inputFieldBox.getChildren().remove(0); }


              //Undo all of the user's changes via clearing out any current data and loading up what has been previously saved
              //  Use the undoLinesLinkFolderFile we have created (incremental: [Undo] button)
                if(updatedLinesLinkFolderFile.isEmpty()){ linesOfLinkFolderFile = undoLinesLinkFolderFileArray.get(undoLinesLinkFolderFileArray.size()-1).toArray(new String[0]);  }

              //Else, update the updatedLinesOfLinkFolderFile
                else{ updatedLinesLinkFolderFile = undoLinesLinkFolderFileArray.get(undoLinesLinkFolderFileArray.size()-1); }


              //Remove the last undo from the ArrayList<ArrayList<String>> for undoing changes staged for saving
                undoLinesLinkFolderFileArray.remove(undoLinesLinkFolderFileArray.size()-1); 


              //Refresh the SpreadSheet (prevents phantom selections, but also creates highlighting issues [for paused rows at least])
                linkFolderSpreadSheet.refresh();

              //Clear the LinkFolderSpreadSheet & repopulate the rows with previous data
              //  (Refer to: OpenLinkFolder on how we do this)
                linkFolderSpreadSheet.getItems().clear();


              //Repopulate the Rows
                PopulateLinkFolderSpreadSheet();


              //Allow JavaFX to process the updated TableView
              //  Helped by: OpenAI ChatGPT (GPT-6), accessed November 9, 2026.
                Platform.runLater(() -> {

                  //Apply the CSS & layout (since we refreshed the page)
                    linkFolderSpreadSheet.applyCss();
                      linkFolderSpreadSheet.layout();

                  //Highlight rows AFTER layout & CSS implementation
                    HighlightSpreadSheetRow();

                });

              //Update Link Editability status
                editableStatusLabel.setText("Off");
                  editableStatusLabel.getStyleClass().remove("editableStatusLabelOn");
                  editableStatusLabel.getStyleClass().add("editableStatusLabelOff");

              //Turn off flag too
                linksEditableFlag = false;


              //Update the Notification/Flag (if there are changesStaged)
                if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

              //Else, the user has returned the text back to the original
                else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

            });


          //[Exit the LinkFolder]: Take us back to Manage & Edit LinkFolder(s)
            goBackButton.setOnAction(e -> {

              //Deallocate Objects
              //  (this may be unecessary but I'm keeping it anyways since it isn't hurting anything per se)
                linkFolderSpreadSheet = null;
                linkFolderScene = null;
                unsavedChangesScene = null;
                mainTitle = null;
                editableStatusLabel = null;
                renameLinkFolderTxt = null;
                linkFolderFilePath = null;
                linkFolderFileName = null;
                pausedLinksFilePath = null;
                linkNamesFilePath = null;
                addLinkToLinkFolderTxt = null;
                daysOfWeekToExecuteLinkTxt = null;
                setLinksAsEditableButton = null;
                saveButton = null;
                inputFieldBox = null;
                renameLinkFolderInputBox = null;
                addLinkToFolderInputBox = null;
                linesOfLinkFolderFile = null;
                linkRowsToRemove = null;
                updatedLinesLinkFolderFile = null;
                undoLinesLinkFolderFileArray = null;
                updatedPausedLinksMap = null;
                updatedLinksMap = null;
                linkNamesMap = null;
                bottomButtonAlign = null;
                functionalityButtonBox = null;
                finalAlignment = null;
                nameLinkTxt = null;
                nameLinkInputBox = null;
                linkNameLabel = null;
                this.primeStage = null;


              //Call MainPage Object to perform tasks
                this.mainPageObject.LoadManageEditLinkFolder();
                this.mainPageObject.SetSpreadSheet();
                this.mainPageObject.LoadMainPage();

              //Delete the LinkFolder via the mainPageObject's reference
                this.mainPageObject.DeleteLinkFolder();

            });

          //Don't allow the user to accidentally go back (may change this later)
            goBackButton.focusedProperty().addListener((observedState, wasFocused, isFocused) -> {

              //Set the Global flag if the textArea is focused
                if(isFocused && rowSelectedToOpen != -1){ linkFolderScene.getRoot().requestFocus(); }

            });

        //=====================================================================


        //Align the Items with HBox(s) & VBox(s)
        //=========================================================================================================================================================================

          //VBox for the editable Button & it's Label
            VBox editableLinkButtonBox = new VBox(5, setLinksAsEditableButton, editableStatusLabel);
              //Set the Styling
                editableLinkButtonBox.setAlignment(Pos.CENTER);
                editableLinkButtonBox.setStyle("-fx-padding: 20px 0px 0px 0px;");


          //Horizontal Alignments for Functionality
            HBox align0 = new HBox(5, openLinkButton, renameLinkFolderButton, createShortcutButton, nameLinkButton);
              align0.getStyleClass().add("buttonAlign");
            HBox align1 = new HBox(5, addLinkToFolderButton, editableLinkButtonBox, pauseLinkButton, removeLinksButton);
              align1.getStyleClass().add("buttonAlign");

          //HBox to Align the Functionality Buttons (Go Above the TableView)
            functionalityButtonBox = new VBox(5, align0,  align1);


          //[Alignment Boxes for Functionality taking inputs: rename LinkFolder, adding Links, etc.]
          //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

            //Alignment HBox for Renaming the LinkFolder
              renameLinkFolderInputBox = new HBox(10, renameLinkFolderTxt, submitLinkFolderNameButton);

            //Alignment HBox for Adding a Link (Takes 2 Inputs: Link & Days to Execute {This field can be left blank})
              addLinkToFolderInputBox = new HBox(10, addLinkToLinkFolderTxt, daysOfWeekToExecuteLinkTxt, submitLinkButton);

            //Alignment HBox for Naming (or renaming) a Link
              nameLinkInputBox = new HBox(10, nameLinkTxt, submitLinkNameButton);

          //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++


          //HBOX for Aligning the Bottom buttons
            bottomButtonAlign = new HBox(10, saveButton, undoButton);
              bottomButtonAlign.getStyleClass().add("buttonAlign");

          //HBOX for adding input fields (i.e. Renaming a LinkFolder, Adding a Link, etc.)
            inputFieldBox = new HBox(10);
              inputFieldBox.getStyleClass().add("buttonAlign");
                inputFieldBox.getStyleClass().add("inputFieldBox");

        //=========================================================================================================================================================================


        //Define & set the scene
        //==============================================================================================================================

          //[VBox for ordering all of the Scene Items/Objects]
            finalAlignment = new VBox(20, mainTitle, linkNameLabel, changesAlertLabel, functionalityButtonBox, linkFolderSpreadSheet, inputFieldBox, bottomButtonAlign, goBackButton);
              //Align the vbox elements to be in the center
                finalAlignment.setAlignment(Pos.CENTER);
                
          //Set Scene & it's dimensions
            linkFolderScene = new Scene(finalAlignment, 1024, 768);
              linkFolderScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
                linkFolderScene.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );

        //==============================================================================================================================


        //[Action-Event Handling for the Scene]
        //  Can listen for keys entered by the user (any item, button, textArea, etc. being selected doesn't disrupt the key listener)
        //    Will also listen for the user's mousewheel & adjust the user's selection within the Spreadsheet accordingly
        //==============================================================================================================================

          //[General Key-Listener for the entire scene]
            linkFolderScene.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

              //[Ctrl + S]: Save
                if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.S){
          
                  //Activate the button to save changes
                    saveButton.fire();

                  //Ignore the input
                    keyPressed.consume();

                }

              //[Ctrl + A]: Add a new link to the LinkFolder
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.A && inputFieldBox.getChildrenUnmodifiable().size() == 0 && !userFocusedOnLink){

                  //[10 Link Max Limit]
                  //[Return Case]
                    if(NumberNonEmptyRows() >= 10){ TemporaryChangeAlert("Maximum Amount of Links met (10)", 2); return; }

                  //Else, allow user to add a link
                    else{ addLinkToFolderButton.fire(); }

                }

              //[Ctrl + Enter] || [Ctrl + O]: Open Link
                else if(  keyPressed.isControlDown()
                    && (keyPressed.getCode() == KeyCode.ENTER || keyPressed.getCode() == KeyCode.O)
                    && rowSelectedToOpen != -1 && inputFieldBox.getChildrenUnmodifiable().size() == 0 && !ButtonInFocus()
                ){

                  //[Return Check]
                    if(rowSelectedToOpen == -1 || linksEditableFlag){ return; }

                  //Else, call upon the method for opening the given Link
                    CallWindowlessRun( String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]), "N" );

                }


              //[Ctrl + P]: Pause the Link
                else if( keyPressed.isControlDown()
                    && (keyPressed.getCode() == KeyCode.ENTER || keyPressed.getCode() == KeyCode.P)
                    && (inputFieldBox.getChildrenUnmodifiable().size() == 0) && (!ButtonInFocus())
                ){ PauseTheSelectedRow(); }


              //[Ctrl + Q]: Close the Entire Program
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){

                  //Close the Primary Stage
                    primeStage.close();

                  //Return case
                    if(secondaryStage == null){ return; }

                  //Close the Secondary Stage if it is opened & displaying Scene
                    else if(secondaryStage.isShowing() && secondaryStage.getScene() != null){ secondaryStage.close(); }

                }

              //[Ctrl + M]: Mark the Selected row for Deletion
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.M && rowSelectedToOpen != -1){

                  //Track the rows parsed
                    short rowIndex = 0;

                  //Parse all of the Rows to update all unselected rows back to default
                    for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

                      //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
                        if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  

                          //Identify the row we want to mark for Deletion
                            if(rowIndex < linkFolderSpreadSheet.getItems().size() && rowIndex == rowSelectedToOpen){

                              //Ignore empty rows and rows that don't match
                                if(parsedTableRow.isEmpty()){ continue; }


                              //Access the TableCell in the desired row and column
                                TableCell<?, ?> removalCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(2);

                              //Access the TextArea inside the TableCell
                                RadioButton removalRadioButton = (RadioButton)removalCell.getGraphic();


                              //String containing the row's button data
                                linkFolderSpreadSheet.getItems().get(rowIndex)[2] = linkFolderSpreadSheet.getItems().get(rowIndex)[2].equals("false") ? "true" : "false";

                              //Turn on the button's graphic based on it's updated/new value
                                removalRadioButton.setSelected(linkFolderSpreadSheet.getItems().get(rowIndex)[2].equals("true") ? true : false);

                            }

                          //Increment the counter
                            rowIndex++; 
                        }

                    }

                  //Highlight all rows again
                    HighlightSpreadSheetRow();

                }

              //[Ctrl + X]: Delete the Marked Rows
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.X){ removeLinksButton.fire(); }

              //[Ctrl + N]: Name/Rename a Link
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.N){ nameLinkButton.fire(); }

              //[Ctrl + Z]: Undo Button
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Z){ undoButton.fire(); }

              //[Ctrl + R]: Refresh the LinkFolderSpreadSheet
                else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.R){

                  //Track the rows parsed
                    short rowIndex = 0;


                  //Parse all of the Rows to update all unselected rows back to default
                    for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

                    //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
                      if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  

                        //String containing the row's button data
                          linkFolderSpreadSheet.getItems().get(rowIndex)[2] = "false";

                        //Increment the counter
                          if(rowIndex+1 < linkFolderSpreadSheet.getItems().size()){ rowIndex++; }

                      }

                    }

                  //Refresh the visual of the SpreadSheet back to default (removes all highlighting)
                    linkFolderSpreadSheet.refresh();

                  //Set the row Selected to open back to -1 (none selected)
                    rowSelectedToOpen = -1;

                  //Update the LinkName
                    LinkNameUpdate();

                }


              //[ESCAPE]: Exit
                else if(keyPressed.getCode() == KeyCode.ESCAPE){ 

                  //Remove any items from the inputFieldBox (if there are any) [Do this anytime it runs]
                    if(inputFieldBox.getChildrenUnmodifiable().size() != 0){ inputFieldBox.getChildren().remove(0); return; }


                  //Focus back to button if a row is selected but no buttons are
                    if(rowSelectedToOpen != -1 && !userFocusedOnLink && !linksEditableFlag && !ButtonInFocus()){

                      //Set focus back to buttons
                        ((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(0)).requestFocus();

                      //Return
                        return;

                    }

                  //A user has a row selected (unselect all rows & set focus back to buttons)
                    else if(rowSelectedToOpen != -1 && !userFocusedOnLink && !linksEditableFlag && ButtonInFocus()){

                      //Set the row select back to -1
                        rowSelectedToOpen = -1;

                      //Re-Highlight the SpreadSheet
                        HighlightSpreadSheetRow();

                      //Return
                        return;

                    }


                  //Catch the user trying to leave if htey have changes to be saved
                    if(!userFocusedOnLink && !linksEditableFlag && rowSelectedToOpen == -1 && changesAlertLabel.getText().equals("*Changes to be Saved")){ 

                        
                      //Show the Scene (Takes over the Key-Handling from the Primary Stage Scene)
                        secondaryStage.show();

                      //Stop here
                        return; 

                    }


                  //If the user is not focused on a link, exit the LinkFolder
                    if(!userFocusedOnLink && !linksEditableFlag && rowSelectedToOpen == -1){ goBackButton.fire(); }

                  //Remove the user's focus from any text area
                    else if(userFocusedOnLink && linksEditableFlag){ userFocusedOnLink = false; setLinksAsEditableButton.fire(); linkFolderScene.getRoot().requestFocus(); }

                  //Turn off set Links As Editable
                    else if(linksEditableFlag){ setLinksAsEditableButton.fire(); }

                  //Else, set rowSelected to -1?
                    else{ rowSelectedToOpen = -1; HighlightSpreadSheetRow(); }

                }


              //[Up Arrow Key]
                if(keyPressed.getCode() == KeyCode.UP && !userFocusedOnLink){

                  //If the Second Row of  [functionalityButtonBox]  is highlighted skip Decrementing the rowSelection
                    if(   (((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(0)).isFocused())
                      ||  (((Button)(((VBox)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(1))).getChildren().get(0)).isFocused())
                      ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(2)).isFocused())
                      ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(3)).isFocused())
                    ){ return; }

                  //Else, traverse up the spreadsheet
                    else{

                      //Unfocus buttons if any in focus
                        if(ButtonInFocus()){ linkFolderScene.getRoot().requestFocus(); }

                      //Call upon our method
                        TraverseUpSpreadSheet();

                    }

                }

              //[Down Arrow Key]
                else if(keyPressed.getCode() == KeyCode.DOWN && !userFocusedOnLink){

                  //If the First Row of  [functionalityButtonBox]  is highlighted skip Incrementing the rowSelection
                    if(   (((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(0)).isFocused())
                      ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(1)).isFocused())
                      ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(2)).isFocused())
                      ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(3)).isFocused())
                    ){ return; }

                  //Else, traverse down the spreadsheet
                    else{ TraverseDownSpreadSheet(); }

                }


              //[Enter Key]: Edit Link Text
                else if(!keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.ENTER && rowSelectedToOpen != -1 && inputFieldBox.getChildrenUnmodifiable().size() == 0 && !ButtonInFocus()){

                  //Set Links as editable (if they are not already)
                    setLinksAsEditableButton.fire();

                  //Then set the user's focus to the link of the row they have selected
                    TableRow<?> row = linkFolderSpreadSheet.lookupAll(".table-row-cell").stream().map(n -> (TableRow<?>) n).filter(r -> r.getIndex() == rowSelectedToOpen).findFirst().orElse(null);

                  //Gather the textArea (we will set the user's cursor into)
                    TextArea linkTextArea = (TextArea)((TableCell<?, ?>)row.getChildrenUnmodifiable().get(0)).getGraphic();

                  //Request the user's cursor to the textarea of the link
                    linkTextArea.requestFocus();
                      linkTextArea.selectAll();

                }


              //[TAB]
                else if(keyPressed.getCode() == KeyCode.TAB && inputFieldBox.getChildren().size() == 0){ 

                  //Allow a user to shift-tab back to the button before it (since the event handling below is different for the same button being in focus)
                    if( ((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(3)).isFocused() && keyPressed.isShiftDown() ){ return; }

                  //If a certain button is in focus, move the user's focus to the bottom row
                    else if( ((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(3)).isFocused() ){ keyPressed.consume(); ((Button)bottomButtonAlign.getChildren().get(0)).requestFocus(); return; }

                  //Return Check
                    else if(((Button)bottomButtonAlign.getChildren().get(0)).isFocused()){ return; }


                  //[Return Case]
                    else if(rowSelectedToOpen == -1 || ButtonInFocus()){ return; }


                  //Move the user's focus to the day(s) textArea in the same row
                    keyPressed.consume();

                  //Track the rows parsed
                    short rowIndex = 0;

                  //Parse all of the Rows to update all unselected rows back to default
                    for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

                      //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
                        if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  


                          //Identify the row we want to mark for Deletion
                            if(rowIndex < linkFolderSpreadSheet.getItems().size() && rowIndex == rowSelectedToOpen){

                              //Access the TableCell(s) in the desired row and column
                                TableCell<?, ?> linksCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(0);
                                  TableCell<?, ?> daysCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

                              //Access the TextArea(s) of the TableCell
                                TextArea linksTextArea = (TextArea)linksCell.getGraphic();
                                  TextArea daysTextArea = (TextArea)daysCell.getGraphic();


                              //Focus Depending on which text are has the focus
                                if(linksTextArea.isFocused() && linksEditableFlag){ setLinksAsEditableButton.fire(); daysTextArea.requestFocus(); }

                              //Else, change focus back to the linkTextArea
                                else if(!linksEditableFlag){ setLinksAsEditableButton.fire(); linksTextArea.requestFocus(); }

                              //Else, just focus on the text
                                else{ linksTextArea.requestFocus(); }


                              //Break/Return
                                break;

                            }

                          //Increment the counter
                            rowIndex++; 
                        }

                    }


                  //End here
                    return;

                }

              //Else, do nothing

            });


          //Mouse-Scrollwheel handling
            linkFolderScene.addEventFilter(ScrollEvent.SCROLL, e -> {

              //Get the y position of the scroll wheel (since it moves in & up n down motion along the y axis)
                double mouseWheelScrollValue =  e.getDeltaY();


              //[Scrolling UP]
                if(mouseWheelScrollValue > 0 && !userFocusedOnLink){ TraverseUpSpreadSheet(); }

              //[Scrolling DOWN]
                else if(mouseWheelScrollValue < 0 && !userFocusedOnLink){ TraverseDownSpreadSheet(); }

            });

        //==============================================================================================================================


        //[Event Handling - PrimeStage]
        //==============================================================================================================================

          //Stage Closing Event
            primeStage.addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, event -> {

              //Set the flag to true
                fullExit = true;

              //Secondary Stage Check (edge case)
                if(secondaryStage != null){

                  //Close the Secondary Stage (if it is opened)
                    if(secondaryStage.isShowing()){ secondaryStage.close(); primeStage.close(); return; }

                  //Else, display the secondary stage when the suser tries to leave
                  //  Prevent the main window from closing
                    else if(changesAlertLabel.getText().equals("*Changes to be Saved") && primeStage.getScene() == linkFolderScene){ event.consume(); secondaryStage.show(); }

                }

            });

        //==============================================================================================================================


        //Create a second window to check the user if they try to leave when there are  "*Changes to be Saved"
          secondaryStage = new Stage();


        //[Label(s)]
        //-----------------------------------------------------------------------
          Label mainText = new Label("There are Changes Stages to be Saved");
            mainText.getStyleClass().add("welcomeHeader0");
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
          VBox secondaryFinalAlignment = new VBox(10, mainText, secondaryText, secondaryButtonBox);
            secondaryFinalAlignment.setAlignment(Pos.CENTER);

        //Define the Scene
          unsavedChangesScene = new Scene(secondaryFinalAlignment, 400, 300);
            unsavedChangesScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
              unsavedChangesScene.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


        //[Action-Event Handling]:  
        //---------------------------------------------------------------------------

          //[Save Handling]
            secondarySaveButton.setOnAction(e -> {

              //Fire the Save button
                saveButton.fire();

              //Close the Secondary Stage
                secondaryStage.close();

              //Close the Prime Stage (if the user has initiated a full exit Program Window's [X] Button)
                if(fullExit){ primeStage.close(); return; }

              //Activate the gobackButton
                goBackButton.fire();


              //[DEBUG!!]
                System.out.println("Saving");

            });

          //[Exit Handling]
            secondaryExitButton.setOnAction(e -> {

              //Full Exit Enabled (Close the entire program)
                if(fullExit){ secondaryStage.close(); primeStage.close(); return; }

              //Fire the Save button
                goBackButton.fire();

              //Close the Secondary Stage
                secondaryStage.close();

              //Set the Stage to null once done
                secondaryStage = null;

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
            secondaryStage.setTitle("Unsaved Changes");

      }

  //-------------------------------------------------------------------------------------------------------


  //[Methods]
  //---------------------------------------------------------------------------------------------------------------------------

    //Open the LinkFolder via the given 'LinkFolder' file path
    //  This is the main function for loading the view/scene of a certain LinkFolder
      public void OpenLinkFolder(String linkFolderFilePath){

        //Gather the LinkFolder & the save the filePath (for use later)
          File linkFolderFile = new File(linkFolderFilePath);
          this.linkFolderFilePath = linkFolderFilePath;


        //Try & Catch errors
          try{

            //Access the LinkFolder Data and Load it into the Scene(s) Fields 
            //==============================================================================================================

              //Access the .TXT file containing the Data of the LinkFolder
                linesOfLinkFolderFile = Files.readAllLines(Path.of(linkFolderFilePath)).toArray(new String[0]);

              //Save the name of the LinkFolder File
                linkFolderFileName = linesOfLinkFolderFile[0];

              //Update the Main Title to that of the LinkFolder
                mainTitle.setText(linkFolderFileName);

              //Update the text of the Rename Input Box too!
                renameLinkFolderTxt.setText(linkFolderFileName);

              //Populate the rows of the LinkFolderSpreadSheet
                PopulateLinkFolderSpreadSheet();


              //Define the Path to the LinkNames file (we want to load it's data to a hashmap)
                linkNamesFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\%s-LinkNames.txt", System.getProperty("user.name"), linkFolderFileName);

              //Instantiate the Hashmap for tracking a Link names
                linkNamesMap = new HashMap<>();


              //Load Any link names (if the file exists for this specific LinkFolder)
                if( Files.exists( Path.of(linkNamesFilePath) )){

                  //[DEBUG!!]
                    System.out.println("File Exists: " + linkFolderFileName + "-LinkNames.txt");

                  //Gather the lines of the file
                    String[] linesOfLinkNamesFile = Files.readAllLines(Path.of(linkNamesFilePath)).toArray(new String[0]);


                  //Parse the lines of the File & create HashMap Entries for any existing one
                    for(String parsedLine : linesOfLinkNamesFile){

                      //Break up the Parsed Line and create the entry
                        linkNamesMap.put(parsedLine.split("\t")[0], parsedLine.split("\t")[1]);

                    }

                  //[DEBUG!!]
                  //  See the size of the map
                    System.out.println("\nLinkNames HashMap Size: " + linkNamesMap.size());

                }

              //Else, we will create the .txt file & write entries to it as we go

            //==============================================================================================================

            //Display the scene to the user
              primeStage.setScene(linkFolderScene);


//[TO DO!!]
//  When a user presses the Maximize window button set the user's settings for 'Fullscreen' to  true  (do this under and action-event handler elsewhere)
//    Add the action event handler to primaryStage (or primeStage)'s  Maximize window button to write the new value to the user's setting
//			Have the inverse of this (i.e. a handler for the minimize window button, which will set the user's setting for FullScreen back to:  false)
//
//	Make sure the  setMaximized is NOT already set to true also! (this would cause it to NOT be fullScreen)
//		Only maximize the stage if:  settingsObject.getFullScreenValue()  returns:  true!!
//
//	Do this for all of the  [IMPLEMENT SETTINGS CHECK ...]  with:   primeStage.setMaximized(true)  below it


//[IMPLEMENT A USER SETTINGS CHECK HERE]

            //Check if the user's has the fullscreen flag activated, if so set the maximized window
              //primeStage.setMaximized(true);

            //Highlight Rows
              HighlightSpreadSheetRow();


            //Set the links as editable based on the user preferences
              if(settingsObject.GetLinksEditableValue()){ setLinksAsEditableButton.fire(); }

          } 

        //Catch File IO errors
          catch(IOException ioError){ System.out.println("ERROR READING FROM .TXT FILE, CANNOT PROCEED"); }

      }


    //Open/Process a Link or LinkFolder via:  WindowlessRun.exe
      private void CallWindowlessRun(String givenLink, String givenFlag){

        //Open the Link the user has double Clicked
          try{

            //Start a Console-less Process to run WindowlessRun.exe with the args:  <Link Here>  N  
            //  N meaning Execute Link as is

            //[PRE-RELEASE RUN]
              String consoleLessCommand = new String( new ProcessBuilder("..\\executables\\WindowlessRun.exe", givenLink, givenFlag).start().getInputStream().readAllBytes() );


            //Notify the user of an invalid Link
              if(consoleLessCommand.equals("Link Error")){ TemporaryChangeAlert("Invalid Link", 2); }

            //else, Check the output of the command
              else{ System.out.println(consoleLessCommand); }

          }

        //Catch any errors with the process attempt
          catch(Exception error0){ System.out.println("Error trying to open a link: " + error0); }

      }


    //Populate the updatedLinkFolderFile with linesOfLinkFolder
      private void PopulateUpdatedLines(){

        //Return check
          if(linesOfLinkFolderFile == null || linesOfLinkFolderFile.length < 0){ return; }

        //Save the current file's contents
          for(short i = 0; i < linesOfLinkFolderFile.length; i++){ updatedLinesLinkFolderFile.add((String)linesOfLinkFolderFile[i]); }

      }


    //Method to populate the rows of the LinkFolderSpreadsheet/Table View with the data we have saved
      private void PopulateLinkFolderSpreadSheet(){

        //Return if linesOfLinkFolderFile is null
          if(linesOfLinkFolderFile == null){ return; }


        //If the updatedLinesofLinkFolderFile is NOT empty, repopulate using such (this will execute when an undo event happens)
          if(!updatedLinesLinkFolderFile.isEmpty()){

             //Parse all of the other lines of data/saved links and add them to the TableView Object
              for(short i=1; i < updatedLinesLinkFolderFile.size(); i++){

                //Section off the Line Parsed for it's data, using  /t  to delimit between field
                  String lineParsed = updatedLinesLinkFolderFile.toArray(new String[0])[i];


                //Add the delimited data to the TableView in a new column
                  try{

                    //Delimit the String's data
                      String[] delimitedStringData = lineParsed.split("\t");


                    //Create a new Column with the relevant information
                    // [3rd data point is "false" as RadioButton to remove the link defaults to false/empty]
                      linkFolderSpreadSheet.getItems().add(new String[]{delimitedStringData[0], delimitedStringData[1], "false"});

                  }

                //Catch Any Errors with accessing the Array
                  catch(Exception arrayError){ System.out.println("ERROR! Corrupted Data in the LinkFolder's WebLink"); }

              }

          }

        //Else, use the linesOfLinkFolderFile to repopulate
          else{

            //Parse all of the other lines of data/saved links and add them to the TableView Object
              for(short i=1; i < linesOfLinkFolderFile.length; i++){

                //Section off the Line Parsed for it's data, using  /t  to delimit between field
                  String lineParsed = linesOfLinkFolderFile[i];


                //Add the delimited data to the TableView in a new column
                  try{

                    //Delimit the String's data
                      String[] delimitedStringData = lineParsed.split("\t");


                    //Create a new Column with the relevant information
                    // [3rd data point is "false" as RadioButton to remove the link defaults to false/empty]
                      linkFolderSpreadSheet.getItems().add(new String[]{delimitedStringData[0], delimitedStringData[1], "false"});

                  }

                //Catch Any Errors with accessing the Array
                  catch(Exception arrayError){ System.out.println("ERROR! Corrupted Data in the LinkFolder's WebLink"); }

              }

          }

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


    //Method to Highlight the given row's LinkFolderSpreadSheet
      private void HighlightSpreadSheetRow(){

        //Call the LinkName Label Update method
          LinkNameUpdate();

        //Count the row iterations to highlight the correct one
          short rowCount = 0;


        //Parse all of the Rows to update all unselected rows back to default coloring
          for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

            //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
              if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){ 

                //Row Data as an Object
                  Object[] rowData = (Object[])parsedTableRow.getItem();

                //Instead of return 'continue' onto the next instance
                  if(rowData == null || rowData[2] == null){ continue; }


                //Access the TableCell in the desired row and column
                  TableCell<?, ?> daysTableCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

                //Access the TextArea inside the TableCell
                  TextArea daysTextArea = (TextArea)daysTableCell.getGraphic();


                //Highlight this row if "true", set back to default coloring/transparent if set to "false"
                  if( ((String)rowData[2]).equals("true") && rowCount != rowSelectedToOpen ){

                    //Set the Styling of the row
                      parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;");
                        parsedTableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: #ffcccc;");

                    //Change the TextArea's text color
                      daysTextArea.setStyle("-fx-control-inner-background: #ffcccc;");
                  }

                //Else if, set PAUSED Row to it's specified highlight color
                  else if( ((String)rowData[2]).equals("false") && (rowCount != rowSelectedToOpen) && (((String)rowData[1]).equals("PAUSE"))){

                    //Set the Styling of the row
                      parsedTableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetPausedRowHighlightColor()));
                        parsedTableRow.getChildrenUnmodifiable().get(1).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetPausedRowHighlightColor()));

                    //Change the TextArea's text color
                      daysTextArea.setStyle(String.format("-fx-control-inner-background: %s;", settingsObject.GetPausedRowHighlightColor()));
                  }

                //Else if, set back to Transparent (Link Neither PAUSED nor Marked for Deletion)
                  else if( ((String)rowData[2]).equals("false") && rowCount != rowSelectedToOpen){

                    //Set the Styling of the row
                      parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: transparent;");
                        parsedTableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: transparent;"); 

                    //Change the TextArea's text color
                      daysTextArea.setStyle("");
                  }

                //Else if the row selected matches the index, highlight accordingly
                  else if(rowCount == rowSelectedToOpen){

                    //Set the Styling of the row
                      parsedTableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor()));
                        parsedTableRow.getChildrenUnmodifiable().get(1).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor()));

                    //Change the TextArea's text color
                      daysTextArea.setStyle(String.format("-fx-control-inner-background: %s;", settingsObject.GetSelectedRowHighlightColor()));
                  } 

              }

            //Increment the # of rows parsed
              rowCount++;

          }

      }


	  //Get the focus status of the Functionality Buttons (Manage & Edit LinkFolders Page)
      private boolean ButtonInFocus(){

        //Return the status if a button any of the Buttons are Focused
          return (
                (((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(0)).isFocused())
            ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(1)).isFocused())
            ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(2)).isFocused())
            ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(0)).getChildren().get(3)).isFocused())
            ||  (((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(0)).isFocused())
            ||  (((Button)(((VBox)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(1))).getChildren().get(0)).isFocused())
            ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(2)).isFocused())
            ||	(((Button)((HBox) functionalityButtonBox.getChildren().get(1)).getChildren().get(3)).isFocused())
            ||  ((Button)(bottomButtonAlign.getChildren().get(0))).isFocused()
            ||	((Button)(bottomButtonAlign.getChildren().get(1))).isFocused()
          );

      }


    //[10 Link Max Limit]
    //Return the # of non-empty rows
      private short NumberNonEmptyRows(){

        //Variable to track the count of iterations
          short rowCount = 0;


        //Parse all of the Rows to update all unselected rows back to default coloring
          for(Object[] rowData : linkFolderSpreadSheet.getItems()){

            //Non-empty row
              if(rowData != null){ rowCount++; }

          }

        //Return
          return rowCount;
      }


    //Method to pause the Selected Row/Link
      private void PauseTheSelectedRow(){

        //[Return Check]
          if(rowSelectedToOpen == -1 || linksEditableFlag){ TemporaryChangeAlert("No Link Selected to Pause", 2); return; }


        //Track the rows parsed
          short rowIndex = 0;

        //Parse the SpreadSheet and edit the Day(s) of Week to execute to  PAUSE
          for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){


            //Finding valid tablerownode
              if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  


                //[Found Link we want to PAUSE or UNPAUSE's row]
                  if(rowIndex == rowSelectedToOpen){

                    //Access the TableCell(s) in the desired row and column
                      TableCell<?, ?> linksCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(0);
                        TableCell<?, ?> daysCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

                    //Access the Day(s) of Week TextArea
                      TextArea linksTextArea = (TextArea)linksCell.getGraphic();
                        TextArea daysTextArea = (TextArea)daysCell.getGraphic();

                    //Gather the current Text (before we modify it)
                      String originalLinksText = linksTextArea.getText();
                        String originalDaysText = daysTextArea.getText();

                    //Rows/Strings to remove from the TableView & LinkFolder File ()
                      if(updatedLinesLinkFolderFile == null){ updatedLinesLinkFolderFile = new ArrayList<>(); }


                    //Use a flag to detrmine if we ever found the link we're looking for (if we cannot find it, just fill with 'Everyday')
                      boolean linkFound = false;


                    //[UNPAUSE a PAUSED Link]
                      if(daysTextArea.getText().equals("PAUSE")){

                        //Paused Link(s) File Exists
                          if(Files.exists(Path.of(pausedLinksFilePath))){


                            //[Try]
                              try{

                                //Gather the lines of the file
                                  String[] linesOfPausedFile = Files.readAllLines(Path.of(pausedLinksFilePath)).toArray(new String[0]);


                                //Parse over the .txt file's lines and find the one corresponding to the Link we want to unpause do this via matching the Links
                                //    parsedLine.split('/t')[0]  ==  Link     parsedLine.split('/t')[1]  ==  Day(s) of Week/Execution
                                  for(String parsedLine : linesOfPausedFile){


                                    //Matching Link Found
                                      if(parsedLine.split("\t")[0].equals(originalLinksText) && parsedLine.split("\t")[2].equals(mainTitle.getText())){

                                        //Update the Day's TextArea
                                          daysTextArea.setText(parsedLine.split("\t")[1]);

                                        //Set the linkFound value to true
                                          linkFound = true;

                                        //Stop after the link has been UNPAUSED
                                          break;

                                      }

                                  }


                                //Link Was never found (corrupt data), set to 'Everyday'
                                  if(!linkFound){ daysTextArea.setText("Everyday"); }


                                //Stage the data to be saved
                                  linkFolderSpreadSheet.getItems().get(rowIndex)[1] = daysTextArea.getText();


                                //Populate the updated lines of the LinkFolderFile
                                  if(updatedLinesLinkFolderFile.isEmpty()){ updatedLinesLinkFolderFile = new ArrayList<>( Arrays.asList(linesOfLinkFolderFile) ); undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) ); }

                                //Else, Add updatedLinesLinkFolder (BEFORE WE UPDATE IT) to undoLinesLinkFolderFile 
                                  else{ undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) ); }


                                //Update the Corresponding row of the updated data
                                  updatedLinesLinkFolderFile.set( (rowIndex+1), String.join("\t", (String)linkFolderSpreadSheet.getItems().get(rowIndex)[0], daysTextArea.getText()) );


                                //Update the Notification/Flag (if there are changesStaged)
                                  if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                                //Else, the user has returned the text back to the original
                                  else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

                              }

                            //Catch Errors
                              catch(Exception fileReadError){ System.out.println("File IO Error [Paused Links]: " + fileReadError); }

                          }


                        //End the For-loop
                          break;

                      }


                    //[PAUSE A Link]

                    //Pause the TextArea
                      daysTextArea.setText("PAUSE");

                    //Access the row's text & add what the user has added to it's  data field (since this is not done for us)
                      linkFolderSpreadSheet.getItems().get(rowIndex)[1] = daysTextArea.getText();


                    //Populate the updated lines of the LinkFolderFile
                      if(updatedLinesLinkFolderFile.isEmpty()){ updatedLinesLinkFolderFile = new ArrayList<>( Arrays.asList(linesOfLinkFolderFile) ); undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) ); }

                    //Else, Add updatedLinesLinkFolder (BEFORE WE UPDATE IT) to undoLinesLinkFolderFile 
                      else{ undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) ); }


                    //Update the Corresponding row of the updated data
                      updatedLinesLinkFolderFile.set( (rowIndex+1), String.join("\t", (String)linkFolderSpreadSheet.getItems().get(rowIndex)[0], daysTextArea.getText()) );


                    //Update the Notification/Flag (if there are changesStaged)
                      if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                    //Else, the user has returned the text back to the original
                      else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }


                    //If the file exists, find the line of data corresponding to the link we are pausing, if it exists, modify it, if not create it (Append to the .txt file)
                      if(Files.exists(Path.of(pausedLinksFilePath))){


                        //[Try]
                          try{

                            //Lines of the file
                              String[] linesOfPausedFile = Files.readAllLines(Path.of(pausedLinksFilePath)).toArray(new String[0]);


                            //Gather the lines of the file (for rewriting/updating the file)
                              ArrayList<String> updatedLinesOfPausedFile = new ArrayList<>();

                            //Set the link found back to false
                              linkFound = false;


                            //Parse over the file's content and look for a Link matching the one we would like to unpause
                              for(String parsedLine : linesOfPausedFile){


                                //[Link we want to PAUSE already exists, update with new data]
                                  if(parsedLine.split("\t")[0].equals(originalLinksText) && parsedLine.split("\t")[2].equals(mainTitle.getText())){

                                    //Create the updated version of the parsed line
                                      updatedLinesOfPausedFile.add(originalLinksText + "\t" + originalDaysText + "\t" + mainTitle.getText());

                                    //Link has been found
                                      linkFound = true;

                                  }

                                //Else, Gather the line of the paused file as is
                                  else{ updatedLinesOfPausedFile.add(parsedLine); }

                              }


                            //If no Link is ever found, append the new links data via:  originalLink  &  originalDay
                              if(!linkFound){ updatedLinesOfPausedFile.add(originalLinksText + "\t" + originalDaysText + "\t" + mainTitle.getText()); }


                            //Rewrite the file's contents with the 'updatedLinesOfPausedFile'   (Do this everytime regardless)
                              Files.writeString(Path.of(pausedLinksFilePath), String.join("\n", updatedLinesOfPausedFile.toArray(new String[0])));

                          }

                        //[Catch]
                          catch(Exception pausedLinksFileError){ System.out.println("Paused Links File Error: " + pausedLinksFileError); }

                      }

                    //Else, the file DNE, create it and make an entry for the link
                      else{

                        //[Try]
                          try{

                            //Create the File
                              File newPausedLinksFile = new File( pausedLinksFilePath );
                                newPausedLinksFile.createNewFile();

                            //Write the name of the LinkFolder into the New LinkFolder File
                            //	This will be the first line of the .txt
                              Files.writeString(Path.of(pausedLinksFilePath), originalLinksText + "\t" + originalDaysText + "\t" + mainTitle.getText());

                          }

                        //[Catch]
                          catch(Exception pausedLinksFileError){ System.out.println("Paused Links File Creation Error: " + pausedLinksFileError); }

                      }

                    //Break/end
                      break;

                  }

                //Increment the counter
                  rowIndex++; 
              }

          }

      }


	  //Method to deallocate all of the LinkFolder(s) data
      public void ClearLinkFolder(){

        //Set the secondaryStage to null (if NOT showing)
          if(!secondaryStage.isShowing()){ secondaryStage = null; }

        //Clear up other items (methods called before this one rely on these Objects)
          changesAlertLabel = null;
          primeStage = null;
          this.mainPageObject = null;
          this.settingsObject = null;

        //Call Garbage Collector
          System.gc();

      }


    //Update the Link Name Label according to the Row Selected
      private void LinkNameUpdate(){

        //[Return case]
          if(rowSelectedToOpen == -1 || (!updatedLinesLinkFolderFile.isEmpty() && rowSelectedToOpen >= updatedLinesLinkFolderFile.size()-1)){ linkNameLabel.setText(""); linkNameLabel.setVisible(false); return; }


        //Gather the Link to Name
          String linkToName = String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]);


        //[Special Case]
        //  Set name of a newly created link (that we have not saved yet)
          if(linesOfLinkFolderFile.length != updatedLinesLinkFolderFile.size() && linkNamesMap.containsKey(linkToName)){ linkNameLabel.setVisible(true); linkNameLabel.setText(linkNamesMap.get(linkToName)); return; }

        //[Second Return case]
          if(rowSelectedToOpen == -1 || linesOfLinkFolderFile.length == rowSelectedToOpen+1){ linkNameLabel.setText(""); linkNameLabel.setVisible(false); return; }


        //Gather the Link of the Row Selected && Original Link Name
          String linkToNameOriginal = "";

          //Only gather if the condition is met
            if(rowSelectedToOpen+1 < linesOfLinkFolderFile.length){ linkToNameOriginal = linesOfLinkFolderFile[rowSelectedToOpen+1].split("\t")[0]; }


        //Else if, Row Selected & Name Exists for original index set to original name 
          if(rowSelectedToOpen != -1 && linkNamesMap.containsKey(linkToNameOriginal) && !linkNamesMap.containsKey(linkToName)){ linkNameLabel.setText(linkNamesMap.get(linkToNameOriginal)); linkNameLabel.setVisible(true); return; }

        //[No row Selected]
          else if(rowSelectedToOpen == -1 || (!linkNamesMap.containsKey(linkToName) && !linkNamesMap.containsKey(linkToNameOriginal))){ linkNameLabel.setText(""); linkNameLabel.setVisible(false); return; }


        //Set the LinkName Label as viewable
          linkNameLabel.setVisible(true);

        //Set the Link Name
          linkNameLabel.setText(linkNamesMap.get(linkToName));

      }


    //Quick method to check if the link exists within the  updatedLinesLinkFolderFile
      private boolean LinkExistsInUpdatedLines(String givenLink){

        //Parse over the Updated Lines (starting @ index 1, use return when we have a match to break the loop)
          for(short i=1; i < updatedLinesLinkFolderFile.size(); i++){

            //Match found
              if( (updatedLinesLinkFolderFile.get(i).split("\t")[0]).equals(givenLink) ){ return true; }

          }

        //No match found, return false
          return false;

      }


    //Method that will check every  Link  &  Days of Week to Execute  for every row
    //  This method will return FALSE if the updatedLinesLinkFolderFile does  NOT match the  linesOfLinkFolderFile in ANY way
      private boolean StagedChangesDiffCheck(){
      
        //[Note]: While this method is nice, it does suffer from a runtime of:  O(n)  which doesn't seem the most efficient given how it's called everytime a char is changed/updated


        //[Return Check]
        //  Size between two differs, return true (meaning a difference exist)
          if(updatedLinesLinkFolderFile.size() != linesOfLinkFolderFile.length){ return true; }


        //Parse over the  updatedLinesLinkFolderFile  & compare each row's  [Days of Week To Execute]  with their same index within  linesOfLinkFolderFile
        //  START AT INDEX  1!!!
          for(short i=1; i < updatedLinesLinkFolderFile.size(); i++){

            //[DEBUG!!]
            //  Print the value parsed
              //System.out.println("\nUpdated Link Parsed In Check: " + updatedLinesLinkFolderFile.get(i));
              //System.out.println("Original Link Parsed In Check: " + linesOfLinkFolderFile[i]);


            //Check between:  [updatedLinesLinkFolderFile]  &  [linesOfLinkFolderFile]
              if( !(linesOfLinkFolderFile[i].equals(updatedLinesLinkFolderFile.get(i))) ){ return true; }

          }


        //Else, no difference found, return false
          return false;

      }


    //Method to define a new LinkFolderSpreadsheet
      private void CreateNewSpreadSheet(){

        //Define the TableView/SpreadSheet
          linkFolderSpreadSheet = new TableView<>();

        //Define the Columns of the TableView
        //   Row: (String, String, String)
          TableColumn<Object[], String> tableColumn0 = new TableColumn<>("Link(s)");
          TableColumn<Object[], String> tableColumn1 = new TableColumn<>("Day(s) of Week");
          TableColumn<Object[], RadioButton> tableColumn2 = new TableColumn<>("Remove");

        //Define the content of the Columns


        //[Links Column]
          tableColumn0.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[0]));

        //[Links Column]: TextArea/Box 
          tableColumn0.setCellFactory(col -> new TableCell<Object[], String>() {

            //TextBox for the Link's Text Area
              TextArea linkTextBox = new TextArea();


            //Action-event handling & Set CSS
              {

                //Hard set the styling (allows us to turn on & off TextArea(s))
                  linkTextBox.setStyle("-fx-background-color: transparent;" + "-fx-control-inner-background: transparent;" + "-fx-text-inner-color: black;");

                //Focus listener for the textarea
                  linkTextBox.focusedProperty().addListener((observedState, wasFocused, isFocused) -> {

                    //Set the Global flag if the textArea is focused
                      if(!isFocused){ userFocusedOnLink = false; linkTextBox.positionCaret(0); }

                    //Else, set the global flag
                      else if(isFocused){ userFocusedOnLink = true; }

                  });

                //Key Handling for Link's TextArea for Staging new Changes to be Saved
                  linkTextBox.setOnKeyReleased(keyPressed -> {

                    //Key-Blocking/Stage-Blocking
                      if(    (keyPressed.getCode() == KeyCode.LEFT) || (keyPressed.getCode() == KeyCode.RIGHT)
                          || (keyPressed.getCode() == KeyCode.UP) || (keyPressed.getCode() == KeyCode.DOWN)
                          || (keyPressed.getCode() == KeyCode.SHIFT) || (keyPressed.getCode() == KeyCode.CONTROL)
                          || (keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.A) || (keyPressed.getCode() == KeyCode.TAB)
                          || (keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.C)
                          || (keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Z)
                      ){ return; }

                    //Set the user's focus to the [Save button if there are changes to be staged
                      else if(keyPressed.getCode() == KeyCode.ENTER && changesAlertLabel.getText().equals("*Changes to be Saved") && !linksEditableFlag){ saveButton.requestFocus(); return; }

                    //Else, block the user from staging changes (a latter check to process above branch)
                      else if(keyPressed.getCode() == KeyCode.ENTER){ return; }

                    //[Escape] exit focus
                      else if(keyPressed.getCode() == KeyCode.ESCAPE){ keyPressed.consume(); linkFolderSpreadSheet.requestFocus(); return; }


//[NEW!!]
                    //Stage changes check
                      StageLinkTextChanges(linkTextBox, getIndex());

                  });

                //Set CSS styling
                  getStyleClass().add("linkTextBox");

                //Set ClassName/Object for the TextArea/Box
                  linkTextBox.getStyleClass().add("linkTextBox");


                //Hard Set styling for TextBox/Area
                  linkTextBox.setWrapText(false);
                  linkTextBox.setPrefHeight(5);
                  linkTextBox.setMinHeight(5);
                  linkTextBox.setMaxHeight(Double.MAX_VALUE);


                //Set the Link TextArea as NON editable by default
                  linkTextBox.setEditable(false);
                  linkTextBox.setMouseTransparent(true);
                  linkTextBox.setFocusTraversable(false);


//[NEW!!]
                //[Context Menu ~ Right-Click]
                //=======================================================================================================

                  //Create a new contextMenu Object
                    ContextMenu contextMenu = new ContextMenu();


                  //Create a new contextMenu Object
                    MenuItem selectAllText = new MenuItem("Select All");
                    MenuItem copyText = new MenuItem("Copy");
                    MenuItem pasteText = new MenuItem("Paste");
                    MenuItem deleteText = new MenuItem("Cut");


                  //[Event Handling]
                  //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                    //[Copy]
                      copyText.setOnAction(event -> { linkTextBox.copy(); });

                    //[Paste]
                      pasteText.setOnAction(event -> {

                        //Paste text into the area
                          linkTextBox.paste();

                        //Stage changes
                          StageLinkTextChanges(linkTextBox, getIndex());


                        //Update text if changes have been saved to be changed
                          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                        //Else, the user has returned the text back to the original
                          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

                      });


                    //[Select All]
                      selectAllText.setOnAction(event -> { linkTextBox.selectAll(); });

                    //[Cut]
                      deleteText.setOnAction(event -> {

                        //Replace/Delete all selected text
                          linkTextBox.replaceSelection("");

                        //Stage changes
                          StageLinkTextChanges(linkTextBox, getIndex());


                        //Update text if changes have been saved to be changed
                          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                        //Else, the user has returned the text back to the original
                          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

                      });

                  //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


                  //Create a new contextMenu Object
                    contextMenu.getItems().addAll( deleteText, copyText, pasteText, selectAllText );

                  //Add the updated context menu to the:  Link's  TextArea  of the  TableView
                    linkTextBox.setContextMenu(contextMenu);

                //=======================================================================================================

              }


            //Update the Item
              @Override
                protected void updateItem(String item, boolean empty) {    

                  //Constructor
                    super.updateItem(item, empty);


                  //Set graphic
                    if(empty){ setGraphic(null); } 

                  //Set graphic
                    else{ linkTextBox.setText(item); setGraphic(linkTextBox); }

                }

          });
            //Set the CSS of the Column
              tableColumn0.getStyleClass().add("linksColumn");


        //[Days Column]: Data
          tableColumn1.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[1]));

        //[Days Column]: TextArea/Box 
          tableColumn1.setCellFactory(col -> new TableCell<Object[], String>() {

            //TextBox for the day's of Week Text Area
              TextArea daysTextBox = new TextArea();


            //Action-event handling & Set CSS
              {

                //Set the flag to true if the user is editing
                  daysTextBox.focusedProperty().addListener((observedState, wasFocused, isFocused) -> {

                    //Set the Global flag if the textArea is focused
                      if(!isFocused){ userFocusedOnLink = false; daysTextBox.positionCaret(0); }

                    //Else, set the global flag
                      else if(isFocused){ userFocusedOnLink = true; }

                  });

                //Key Blocking: Spaces replaced with  '/'  as this seperates Day(s) of week to execute
                //  User has entered a space, consume to ignore event/key
                  daysTextBox.addEventFilter(KeyEvent.KEY_TYPED, keyEntered -> {

                    //[Space]
                      if(keyEntered.getCharacter().equals(" ")){ keyEntered.consume(); daysTextBox.setText(daysTextBox.getText() + "/"); daysTextBox.positionCaret(daysTextBox.getText().length()); return; }

                  });

                //Key Blocking: Spaces replaced with  '/'  as this seperates Day(s) of week to execute
                //  User has entered a space, consume to ignore event/key
                  daysTextBox.setOnKeyReleased(keyPressed -> {

                    //Key-Blocking/Stage-Blocking
                    //  [Shift]  [Ctrl]  [Left]  [Right]
                      if(    (keyPressed.getCode() == KeyCode.LEFT) || (keyPressed.getCode() == KeyCode.RIGHT)
                          || (keyPressed.getCode() == KeyCode.UP) || (keyPressed.getCode() == KeyCode.DOWN)
                          || (keyPressed.getCode() == KeyCode.SHIFT) || (keyPressed.getCode() == KeyCode.CONTROL)
                          || (keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.A) || (keyPressed.getCode() == KeyCode.TAB)
                          || (keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.C)
                      ){ return; }

                    //[Second Key-Blocking handler] (prevents changes being staged)
                      else if(keyPressed.getCode() == KeyCode.SPACE){ keyPressed.consume(); return; }


                    //[Escape] exit focus
                      if(keyPressed.getCode() == KeyCode.ESCAPE){ keyPressed.consume(); linkFolderSpreadSheet.requestFocus(); return; }

                    //Else, Stage changes to be saved
                      StageDaysTextChanges(daysTextBox, getIndex());

                  });


                //Set CSS styling
                  getStyleClass().add("daysTextBox");


                //Hard Set styling for TextBox/Area
                  daysTextBox.setWrapText(false);
                  daysTextBox.setPrefHeight(5);
                  daysTextBox.setMinHeight(0);
                  daysTextBox.setMaxHeight(Double.MAX_VALUE);
                  daysTextBox.setFocusTraversable(false);


//[NEW!!]
                //[Context Menu ~ Right-Click]
                //=======================================================================================================

                  //Create a new contextMenu Object
                    ContextMenu contextMenu = new ContextMenu();

                  //Create a new contextMenu Object
                    MenuItem selectAllText = new MenuItem("Select All");
                    MenuItem copyText = new MenuItem("Copy");
                    MenuItem pasteText = new MenuItem("Paste");
                    MenuItem deleteText = new MenuItem("Cut");


                  //[Event Handling]
                  //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                    //[Copy]
                      copyText.setOnAction(event -> { daysTextBox.copy(); });

                    //[Paste]
                      pasteText.setOnAction(event -> {

                        //Paste text into the area
                          daysTextBox.paste();

                        //Stage changes
                          StageDaysTextChanges(daysTextBox, getIndex());


                        //Update text if changes have been saved to be changed
                          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                        //Else, the user has returned the text back to the original
                          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

                      });


                    //[Select All]
                      selectAllText.setOnAction(event -> { daysTextBox.selectAll(); });

                    //[Cut]
                      deleteText.setOnAction(event -> {

                        //Replace/Delete all selected text
                          daysTextBox.replaceSelection("");

                        //Stage changes
                          StageDaysTextChanges(daysTextBox, getIndex());


                        //Update text if changes have been saved to be changed
                          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

                        //Else, the user has returned the text back to the original
                          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

                      });

                  //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


                  //Create a new contextMenu Object
                    contextMenu.getItems().addAll( deleteText, copyText, pasteText, selectAllText );

                  //Add the updated context menu to the:  Link's  TextArea  of the  TableView
                    daysTextBox.setContextMenu(contextMenu);

                //=======================================================================================================

              }


            //Update the Item
            @Override
              protected void updateItem(String item, boolean empty) {    

                //Constructor
                  super.updateItem(item, empty);

                //Set graphic
                  if(empty){ setGraphic(null); } 

                //Set graphic
                  else{ daysTextBox.setText(item); setGraphic(daysTextBox); }

              }

          });
            //Set the CSS of the Column
              tableColumn1.getStyleClass().add("daysColumn");


        //[Remove Column]
        //  Remove the Link Via a RadioButton (the link & it's information will be save in case the user would like to)
          tableColumn2.setCellFactory(col -> new TableCell<Object[], RadioButton>() {


            //Define a RadioButton so we can apply Action-Event Handling
              RadioButton removalRadioButton = new RadioButton();

            //Set CSS & Action-Event Handling for the RadioButton
              { 

                //Apply CSS
                  getStyleClass().add("buttonAlign"); 

                //Action-Event Handling
                  removalRadioButton.setOnAction(e -> {

                    //Ternary Operation to switch values between True * false
                    //  All Rows Default to "false" when the page loads
                      linkFolderSpreadSheet.getItems().get(getIndex())[2] = linkFolderSpreadSheet.getItems().get(getIndex())[2].equals("false") ? "true" : "false";


                    //String containing the row's button data
                      String rowRadioButtonData = (String)linkFolderSpreadSheet.getItems().get(getIndex())[2];


                    //Parse all of the Rows to update all unselected rows back to default
                      for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

                        //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
                          if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  

                            //Access the TableCell in the desired row and column
                              TableCell<?, ?> daysTableCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

                            //Access the TextArea inside the TableCell
                              TextArea daysTextArea = (TextArea)daysTableCell.getGraphic();

                            //Highlight this row if "true", set back to default coloring/transparent if set to "false"
                              if(rowRadioButtonData.equals("true") && parsedTableRow.getIndex() == getIndex()){

                                //Set the Background color of the columns (different from the TextArea within it)
                                  parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;");
                                    parsedTableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: #ffcccc;");

                                //Change the TextArea's text color
                                  daysTextArea.setStyle("-fx-control-inner-background: #ffcccc;");

                              }

                            //Else, set back to Transparent
                              else if(rowRadioButtonData.equals("false") && parsedTableRow.getIndex() == getIndex()){

                                //Remove the styling we added (defaults back to the CSS class we applied originially)
                                  daysTextArea.setStyle("");

                                //ReHighlight the Rows
                                  HighlightSpreadSheetRow();

                              }

                          }

                      }

                  });

                //Do not allow to be focus traversable
                  removalRadioButton.setFocusTraversable(false);

              }


            //Update the Radio Button when it is clicked functionality
              protected void updateItem(RadioButton item, boolean empty){ super.updateItem(item, empty); setGraphic(empty ? null : removalRadioButton); }

          });;
            //Set the CSS of the Column0
              tableColumn2.getStyleClass().add("removeLinkColumn");


        //Add the Columns to the SpreadSheet
          linkFolderSpreadSheet.getColumns().addAll( List.of(tableColumn0, tableColumn1, tableColumn2) );


        //Define an Action-Event Handler for the selection of a row
        //	Double-clicking a Link's Row/Name will open/start the  Link
          linkFolderSpreadSheet.setRowFactory(e -> {

            //Define the TableRow 
              TableRow<Object[]> tableRow = new TableRow<>();

            //[Mouse Click Handling]
              tableRow.setOnMouseClicked(e0 -> {


                //[Only Highlight for Non empty rows]
                  if(tableRow.isEmpty()){ return; }


                //Save the row # that the user has selected
                  rowSelectedToOpen = (short)tableRow.getIndex();

                //Call method for updating the Link Name Label with the Selected Link/Row
                  LinkNameUpdate();


//[IMPLEMENT A USER SETTINGS CHECK HERE]
                //Selecting a Row as if to Open or Duplicate will set the Removal button to FALSE if it is actived/set for removal
                //	Make this an optional setting if it causes issues or just doesn't feel right to the user
                //------------------------------------------------------------------------------------------------------------------------------------

                  //Access the Row's Second Column/TableCell containing the Removal RadioButton
                    TableCell<?, ?> rowsTableCell = (TableCell<?, ?>)tableRow.getChildrenUnmodifiable().get(2);

                  //Gather the RadioButton
                    RadioButton rowRadioButton = (RadioButton)rowsTableCell.getGraphic();

                  //Continue if the row's RadioButton is not null
                    if(rowRadioButton != null){ 

                      //Set the Selection back to false/off
                        rowRadioButton.setSelected(false); 

                      //Collect the Object for the Column containing the RadioButtons 'String Flag'
                        Object[] rowData = tableRow.getItem();

                      //If the RowData is NOT null, set the String Data false
                        rowData[2] = "false";

                    }

                //------------------------------------------------------------------------------------------------------------------------------------

                //Count rows parsed
                  short rowCount = 0;


                //Parse all of the Rows to update all unselected rows back to default coloring
                  for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

                    //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
                      if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){ 

                        //Row Data as an Object
                          Object[] rowData = (Object[])parsedTableRow.getItem();


                        //Instead or return 'continue' onto the next instance
                          if(rowData == null || rowData[1] == null){ continue; }

                        //Access the TableCell in the desired row and column
                          TableCell<?, ?> daysTableCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

                        //Access the TextArea inside the TableCell
                          TextArea daysTextArea = (TextArea)daysTableCell.getGraphic();


                        //Highlight this row if "true", set back to default coloring/transparent if set to "false"
                          if( ((String)rowData[2]).equals("true") ){

                            //Set the Background color of the columns (different from the TextArea within it)
                              parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;");
                                parsedTableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: #ffcccc;");

                            //Change the TextArea's text color
                              daysTextArea.setStyle("-fx-control-inner-background: #ffcccc;");

                          }

                        //Else if, set back to Transparent
                          else if( ((String)rowData[2]).equals("false") && (rowCount != rowSelectedToOpen) && (((String)rowData[1]).equals("PAUSE"))){

                            //Set the Styling of the row
                              parsedTableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetPausedRowHighlightColor()));
                                parsedTableRow.getChildrenUnmodifiable().get(1).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetPausedRowHighlightColor()));

                            //Change the TextArea's text color
                              daysTextArea.setStyle(String.format("-fx-control-inner-background: %s;", settingsObject.GetPausedRowHighlightColor()));
                          }

                        //Else, set back to Transparent
                          else if( ((String)rowData[2]).equals("false") ){

                            //Set the Background color of the columns (different from the textArea(s) within them)
                              parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("");
                                parsedTableRow.getChildrenUnmodifiable().get(1).setStyle("");

                            //Remove the styling we added (defaults back to the CSS class we applied originially)
                              daysTextArea.setStyle("");

                            //One more check
                              if(parsedTableRow.getIndex() == tableRow.getIndex()){ daysTextArea.setStyle(String.format("-fx-control-inner-background: %s;", settingsObject.GetSelectedRowHighlightColor())); }

                          }


                        //Increment the RowCount
                          rowCount++;

                      }

                  }


                //Set the Highlight/Background color only when this Row is selected 
                  tableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor()));
                    tableRow.getChildrenUnmodifiable().get(1).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor()));


                //If a double-click is detected, Open the Selected Link
                  if(e0.getClickCount() == 2 && !tableRow.isEmpty()){ 

                    //[DEBUG!!]
                      System.out.println("Double Clicking on a Link!\n");

                    //Do NOT open the link if the flag (editable Links is ON, since we are editing Links NOT opening them)
                      if(linksEditableFlag){ return; }

                    //Call upon method for opening a given Link
                      CallWindowlessRun( String.valueOf(linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]), "N" );

                  }	

              });


            //Return/Apply the TableRow we have defined
              return tableRow;

          });


        //Set the CSS Class for the SpreadSheet & The Resize Policy
          linkFolderSpreadSheet.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
          linkFolderSpreadSheet.getStyleClass().add("linkSpreadSheet");

        //Get rid of default Row selection color
          linkFolderSpreadSheet.setSelectionModel(null);

      }


    //Method for handling the operation of traversing UP using the keyboard or mouse-scrollwheel
      private void TraverseUpSpreadSheet(){

        //Increment the selected row
          if(rowSelectedToOpen > 0){ rowSelectedToOpen--; }

        //Else if, the row has not been set yet, default to 0
          else if(rowSelectedToOpen == -1){ rowSelectedToOpen = 0; }

        //Else, set back to 0 (there is overflow)
          else{ rowSelectedToOpen = (short)(linkFolderSpreadSheet.getItems().size()-1); }


        //Call the method for highlighting the row accordingly
          HighlightSpreadSheetRow();

      }

    //Method for handling the operation of traversing DOWN using the keyboard or mouse-scrollwheel
      private void TraverseDownSpreadSheet(){

        //Increment the selected row
          if(rowSelectedToOpen+1 < (short)linkFolderSpreadSheet.getItems().size()){ rowSelectedToOpen++; }

        //Else, set back to 0 (there is overflow)
          else{ rowSelectedToOpen = 0; }


        //Call the method for highlighting the row accordingly
          HighlightSpreadSheetRow();

      }


//[NEW!!]

    //Method for handling the operation of traversing DOWN using the keyboard or mouse-scrollwheel
      private void StageLinkTextChanges(TextArea linkTextBox, int textAreaIndex){


        //Rows/Strings to remove from the TableView & LinkFolder File ()
          if(updatedLinesLinkFolderFile == null){ updatedLinesLinkFolderFile = new ArrayList<>(); }


        //Access the row's text & add what the user has added to it's  data field (since this is not done for us)
          linkFolderSpreadSheet.getItems().get(textAreaIndex)[0] = linkTextBox.getText();

        //Populate the updated lines of the LinkFolderFile
          if(updatedLinesLinkFolderFile.isEmpty()){ updatedLinesLinkFolderFile = new ArrayList<>( Arrays.asList(linesOfLinkFolderFile) ); undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) ); }

        //Else, Add updatedLinesLinkFolder (BEFORE WE UPDATE IT) to undoLinesLinkFolderFile 
          else{ undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) ); }


        //Update the Corresponding row with the updated data
          updatedLinesLinkFolderFile.set( (textAreaIndex+1), String.join("\t", linkTextBox.getText(), (String)linkFolderSpreadSheet.getItems().get(textAreaIndex)[1]) );


        //Only proceed if the following is true
          if(linesOfLinkFolderFile[textAreaIndex+1] != null){

            //Add the Link to the HashMap of updatedLinkFolderLines (ONLY if the Days is PAUSED)
              if(   !(updatedPausedLinksMap.containsKey(linesOfLinkFolderFile[textAreaIndex+1]))
                &&  (linkFolderSpreadSheet.getItems().get(textAreaIndex)[1].equals("PAUSE"))
              ){

                //Add the New Entry to the Hashmap
                  updatedPausedLinksMap.put(linesOfLinkFolderFile[textAreaIndex+1].split("\t")[0], linkTextBox.getText());

                //[DEBUG!!]
                  System.out.println("Paused Link Being edited!");

              }

            //Else If, the Link already exists, update with the new data/edited string
              else if((updatedPausedLinksMap.containsKey(linesOfLinkFolderFile[textAreaIndex+1]))
                &&  (linkFolderSpreadSheet.getItems().get(textAreaIndex)[1].equals("PAUSE"))
              ){

                //Add the New Entry to the Hashmap
                  updatedPausedLinksMap.replace(linesOfLinkFolderFile[textAreaIndex+1].split("\t")[0], linkTextBox.getText());

              }

          }


        //Add the link's entry to the HashMap  (updatedLinksMap), this way we can change/update
        //  This will run everytime since an already existing entry will just have it's entry modified instead of creatinga  new one
          if( !linesOfLinkFolderFile[textAreaIndex+1].split("\t")[0].equals(linkTextBox.getText()) ){ updatedLinksMap.put(linesOfLinkFolderFile[textAreaIndex+1].split("\t")[0], linkTextBox.getText()); System.out.println("Links Do Not Match, ADDING!!!"); }

        //Else, the link matched it's original state, remove from the map
          else{ updatedLinksMap.remove(linesOfLinkFolderFile[textAreaIndex+1].split("\t")[0]); }


        //Update the Label to state that:  *there are changes to be saved
          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

        //Else, remove the Changes to be Saved Status (since there are no updated links?)
        //  Clear the undoLinesLinkFolderFile?
          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }


        //Make sure the linkName is accurate (if one exists)
          LinkNameUpdate();

      }


    //Method for handling the operation of traversing DOWN using the keyboard or mouse-scrollwheel
      private void StageDaysTextChanges(TextArea daysTextBox, int textAreaIndex){


        //Rows/Strings to remove from the TableView & LinkFolder File ()
          if(updatedLinesLinkFolderFile == null){ updatedLinesLinkFolderFile = new ArrayList<>(); }


        //Access the row's text & add what the user has added to it's  data field (since this is not done for us)
          linkFolderSpreadSheet.getItems().get(textAreaIndex)[1] = daysTextBox.getText();

        //Populate the updated lines of the LinkFolderFile
          if(updatedLinesLinkFolderFile.isEmpty()){ updatedLinesLinkFolderFile = new ArrayList<>( Arrays.asList(linesOfLinkFolderFile) ); undoLinesLinkFolderFileArray.add( new ArrayList<>(Arrays.asList(linesOfLinkFolderFile)) ); }

        //Else, Add updatedLinesLinkFolder (BEFORE WE UPDATE IT) to undoLinesLinkFolderFile 
          else{ undoLinesLinkFolderFileArray.add( new ArrayList<>(updatedLinesLinkFolderFile) ); }


        //Update the day(s) textBox data (if it is empty)
          if(daysTextBox.getText().isEmpty()){ updatedLinesLinkFolderFile.set( (textAreaIndex+1), String.join("\t", (String)linkFolderSpreadSheet.getItems().get(textAreaIndex)[0], "Everyday") ); }

        //Else Update the Corresponding row of the updated data
          else{ updatedLinesLinkFolderFile.set( (textAreaIndex+1), String.join("\t", (String)linkFolderSpreadSheet.getItems().get(textAreaIndex)[0], daysTextBox.getText()) ); }


        //[DEBUG!!]
        //  Print the last version before changes
          //System.out.println("PREVIOUS Row Data: " + undoLinesLinkFolderFileArray.get(0).get(getIndex()+1));

        //Update the Notification/Flag (if there are changesStaged)
          if(StagedChangesDiffCheck()){ changesAlertLabel.setText("*Changes to be Saved"); }

        //Else, the user has returned the text back to the original
          else{ changesAlertLabel.setText(""); undoLinesLinkFolderFileArray.clear(); }

      }


//[TO DO!!]
//  Finish up this method when you get the chance this is a BIG part of executing the days of week

    //Check the Syntax & return false if failure
      private boolean DaysOfWeekSyntaxCheck(String daysOfWeekText){

        /*[RULES]:

          - NO SPACES
          
          - DAYS SEPARATED BY  '/'  or  '-'   <-- two separate paths of handling

          - 

        //*/


        //Description here..
          //Code here..


        //Else, return false (non-compliance)
          return false;
      }

  //---------------------------------------------------------------------------------------------------------------------------

}