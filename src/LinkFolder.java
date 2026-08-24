/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:

  Object representing both the page for & a single: "LinkFolder"

  Here users can add links, remove them, or schedule times/days that certain links will open when opening All links within a folder

  "LinkFolder(s)"  are just .TXT files containing links that are indexed: 0-n   as well as scheduled days of the week for links to run (should they have it)

  A user can rename LinkFolders


[IMPORTANT]:

  Either create a button that allows a user to save their changes or automatically save the user's changes everytime they make a change to a field
  

[Data Entry Fields]: 
  - LinkFolder Name

  - Links

  - Time/Days of the week we perform Execution for a specific Link

  - If the user would like to have a link run everytime a user opens all links at once or to have certain ones execute on certain days of the week


[Example of .TXT]

Line 0: LinkFolderName
Line 1: https://linkhere.com  A N

...

Line n: https://linthere.com  S M/W



<https://Link>  A|S DaysOfWeek

^ These are seperated by /t   (tab delimeters)

*/


//[Libraries]
//-------------------------------------
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

//File I/O
import java.io.*;	
import java.util.*;
import java.nio.file.Path;
import java.nio.file.Files;
//-------------------------------------


//[Object that loads the LinkFolder Page/Scene as well as data & manager]
public class LinkFolder{

  //[Elements]
  //-----------------------------------------------------------------------------------------

    //Stage for displaying relevant Scene(s)
      Stage primeStage; 

    //LinkFolder Scene
      Scene linkFolderScene;

    //Labels
      Label mainTitle, linkNameLabel, urlNameLabel, dayNameLabel, removeLinkLabel;

    //TableView/SpreadSheet
      TableView<Object[]> linkFolderSpreadSheet;

    //TextAreas
      TextArea renameLinkFolder, addLinkToLinkFolder, daysOfWeekToExecuteLink;

    //Input Field HBox(s)
      HBox renameLinkFolderInputBox, addLinkInputBox;

  //-----------------------------------------------------------------------------------------


  //[Constructor]
  //-------------------------------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public LinkFolder(Stage primaryStage){

        //Set the primaryStage is for displaying any other pages or scenes specific to this object
          primeStage = primaryStage;


        //[Create the LinkFolder Scene]
        //  Labels, Buttons, TextBox(s), etc.
   

        //[Labels]
        //============================================================

          //[Main Title] - The LinkFolder's name
             mainTitle = new Label("<LinkFolder Name>");
              mainTitle.getStyleClass().add("welcomeHeader");

          //[Organizational / Descriptive Items]
          //   The Link Name is optional, we will place a Default name in place (Link1 - LinkN)
             linkNameLabel = new Label("Link Name");
              //Set the CSS

             urlNameLabel = new Label("URL");
              //CSS HERE

             dayNameLabel = new Label("Days");
              //CSS HERE

             removeLinkLabel = new Label("Remove");
              //CSS HERE

        //============================================================


        //[TextArea(s)]
        //====================================================================================================

          //TextArea/Input for Renaming LinkFolders, Adding, Removing, & Editing Links, Etc.
             renameLinkFolder = new TextArea("Rename Folder");

          //TextArea/Input for Adding a Link to the user's LinkFolder
             addLinkToLinkFolder = new TextArea("Add Link Here");

          //TextArea/Input for deciding days of week to execute the link (only relevant if a shortcut is made)
             daysOfWeekToExecuteLink = new TextArea("Days of Week To Execute Link");
        //====================================================================================================


        //[Buttons]
        //======================================================================

          //Activate The Rename LinkFolder Input Box
            Button renameLinkFolderButton = new Button("Rename LinkFolder");

          //Activate The Insert Link Input Box
            Button addLinkButton = new Button("Add Link to Folder");

          //Remove all of the links that have been marked (radio buttons pressed)
            Button removeLinksButton = new Button("Remove All Marked Links");

          //Exit the Scene (go Back to MainMenu/Page)
            Button exitSceneButton = new Button("Exit");

          //Undo Changes
            Button undoButton = new Button("Undo");

          //Save Changes
            Button saveButton = new Button("Save");

        //======================================================================


        //Table or "Spreadsheet" to display the Links & their information to the user
        //=========================================================================================

          //Define the TableView/SpreadSheet
            linkFolderSpreadSheet = new TableView<>();

          //Define the Columns of the TableView
          //   Row: (String, String, String)
            TableColumn<Object[], String> tableColumn0 = new TableColumn<>("Link(s)");
            TableColumn<Object[], String> tableColumn1 = new TableColumn<>("Day(s) of Week");
          //[OLD!!]
            //TableColumn<Object[], String> tableColumn2 = new TableColumn<>("Remove");
          //[NEW!!]
            TableColumn<Object[], RadioButton> tableColumn2 = new TableColumn<>("Remove");

          //Inform the columns on what String(s) to source

          //[Links Column]
            tableColumn0.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[0]));
              //Set the CSS of the Column
                tableColumn0.getStyleClass().add("linksColumn");

          //[Days Column]
            tableColumn1.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[1]));
              //Set the CSS of the Column
                tableColumn1.getStyleClass().add("daysColumn");

          //[OLD!!]
            //tableColumn2.setCellValueFactory(data -> new SimpleObjectProperty<>((RadioButton) data.getValue()[2]));


          //[Remove Column]
          //  Remove the Link Via a RadioButton (the link & it's information will be save in case the user would like to)
            tableColumn2.setCellFactory(col -> new TableCell<Object[], RadioButton>() {

              //Set the Alignment of the RadioButton/Remove button within it's column cell
                { getStyleClass().add("buttonAlign"); }

              //Update the Radio Button when it is clicked functionality
                protected void updateItem(RadioButton item, boolean empty){ super.updateItem(item, empty); setGraphic(empty ? null : new RadioButton()); }

            });;
              //Set the CSS of the Column
                tableColumn2.getStyleClass().add("removeLinkColumn");


          //Add the Columns to the SpreadSheet
            linkFolderSpreadSheet.getColumns().addAll( List.of(tableColumn0, tableColumn1, tableColumn2) );

          //Set the CSS Class for the SpreadSheet & The Resize Policy
            linkFolderSpreadSheet.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
            linkFolderSpreadSheet.getStyleClass().add("linkSpreadSheet");

        //=========================================================================================


        //[Action-Event Handling for Buttons, TextAreas, etc.]
        //============================================================

          //Description here...
            //Code here...

        //============================================================


        //Align the Items with HBox(s) & VBox(s)
        //===============================================================================================================

          //HBox to Align the Functionality Buttons (Go Above the TableView)
            HBox functionalityButtonBox = new HBox(10, renameLinkFolderButton, addLinkButton, removeLinksButton);
              //Set the CSS
                functionalityButtonBox.getStyleClass().add("buttonAlign");


          //[Alignment Boxes for Functionality taking inputs: rename LinkFolder, adding Links, etc.]
          //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

            //Alignment HBox for Renaming the LinkFolder
              renameLinkFolderInputBox = new HBox(10, renameLinkFolder);

            //Alignment HBox for Adding a Link (Takes 2 Inputs: Link & Days to Execute {This field can be left blank})
              addLinkInputBox = new HBox(10, addLinkToLinkFolder, daysOfWeekToExecuteLink);

          //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++


          //HBOX for Aligning the Bottom buttons
            HBox bottomButtonAlign = new HBox(20, undoButton, saveButton);
              //Set the CSS
                bottomButtonAlign.getStyleClass().add("buttonAlign");

          //HBOX for adding input fields (i.e. Renaming a LinkFolder, Adding a Link, etc.)
            HBox inputFieldBox = new HBox(new Label("TEST!!"));

        //===============================================================================================================


        //Define & set the scene
        //============================================================

          //[VBox for ordering all of the Scene Items/Objects]
            VBox finalAlignment = new VBox(20, mainTitle, functionalityButtonBox, linkFolderSpreadSheet, inputFieldBox, bottomButtonAlign);
              //Align the vbox elements to be in the center
                finalAlignment.setAlignment(Pos.CENTER);
                
          //Set Scene & it's dimensions
            linkFolderScene = new Scene(finalAlignment, 1024, 768);
            linkFolderScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );

        //============================================================


        /*[Example of Setting the Alignment & Scene]

          //[VBox for ordering buttons, text, etc.]
              VBox buttonBox = new VBox(20, mainHeaderLbl, createLinkFolderBtn, manageLinkFoldersBtn, moreInfoBtn, settingsBtn, goBack);
                //Align the vbox elements to be in the center
                buttonBox.setAlignment(Pos.CENTER);
                
              //Set Scene & it's dimensions
              Scene mainPage = new Scene(buttonBox, 1024, 768);
              mainPage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
            //============================================================================


          //Set the Scene & display it
            primeStage.setScene(mainPage);
            primeStage.show();

        //*/

      }

  //-------------------------------------------------------------------------------------------------------


  //[Functions]
  //-----------------------------------------------------------------------------

    //Open the LinkFolder via the given 'LinkFolder' file path
    //  This is the main function for loading the view/scene of a certain LinkFolder
      public void OpenLinkFolder(String linkFolderFilePath){

        //Gather the LinkFolder
          File linkFolderFile = new File(linkFolderFilePath);


        //Try & Catch errors
          try{

            //Access the LinkFolder Data and Load it into the Scene(s) Fields 
            //==============================================================================================================

              //Access the .TXT file containing the Data of the LinkFolder
                String[] linesOfLinkFolderFile = Files.readAllLines(Path.of(linkFolderFilePath)).toArray(new String[0]);

              //Update the Main Title to that of the LinkFolder
                mainTitle.setText(linesOfLinkFolderFile[0]);

              //Parse all of the other lines of data/saved links and add them to the TableView Object
                for(short i=1; i < linesOfLinkFolderFile.length; i++){

                  //Section off the Line Parsed for it's data, using  /t  to delimit between field
                    String lineParsed = linesOfLinkFolderFile[i];


                  //Add the delimited data to the TableView in a new column
                    try{

                      //Delimit the String's data
                        String[] delimitedStringData = lineParsed.split("\t");

                      //Create a new Column with the relevant information
                        linkFolderSpreadSheet.getItems().add(new String[]{delimitedStringData[0], delimitedStringData[1], delimitedStringData[2]});

                      //[DEBUG!!]
                        //System.out.println("Line Parsed: " + lineParsed);
                        System.out.println("Delimited Str Data: " + delimitedStringData[0]);
                        System.out.println("Delimited Str Data: " + delimitedStringData[1]);
                        System.out.println("Delimited Str Data: " + delimitedStringData[2]);

                    }

                  //Catch Any Errors with accessing the Array
                    catch(Exception arrayError){ System.out.println("ERROR! Corrupted Data in the LinkFolder's WebLink"); }

                }

            //==============================================================================================================

            //Display the scene to the user
              primeStage.setScene(linkFolderScene);
              primeStage.show();

          } catch(IOException ioError){ System.out.println("ERROR READING FROM .TXT FILE, CANNOT PROCEED"); }

      }


    //Implement all of the below functions into the Action-Event Handlers (we dont need )

   
    //[Name/Rename the LinkFolder]
    //  User can also do this using: f2 on the selected folder?


    //[Add a Link to the LinkFolder]
    //  Have a GUI TextBox next to a "submit" button where the user will insert/copy past/type their links
    //  Check the validity of the links the user has added. For every listed link have either a checkbox next to the link to be marked for deletion
    //    (should the user want to)
      //Code here..


    //[Remove a Link from the LinkFolder]
      //Code here..


    //[Set a Time Schedule / Day(s) for a link to activate]
      //Code here..


    //[Create a Desktop Shortcut for the LinkFolder]
    //  This will make the 
      //Code here..


    //[Open All Links]
      //Code here..


    //[Open Select Links]
      //Code here..


    //[Open One Link]
      //Code here..


  //-----------------------------------------------------------------------------


}