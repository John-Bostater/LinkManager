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
import javafx.scene.control.*;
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
  //-------------------------------------------------

    //Stage for displaying relevant Scene(s)
      Stage primeStage; 

    //LinkFolder Scene
      Scene linkFolderScene;

    //Labels
      Label mainTitle, linkNameLabel, urlNameLabel, dayNameLabel, removeLinkLabel;

    //TableView/SpreadSheet
      TableView<String[]> tableView;

  //-------------------------------------------------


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


        //[TextBox(s)]
        //============================================================

          //Description here...
            //Code here...

        //============================================================


        //[Buttons]
        //============================================================

          //Description here...
            //Code here...

          //Undo Changes
            Button undoButton = new Button("Undo");

          //Save Changes
            Button saveButton = new Button("Save");

        //============================================================


        //Table or "Spreadsheet" to display the Links & their information to the user
        //============================================================

          //Define the TableView/SpreadSheet
            tableView = new TableView<>();

        //============================================================


        //[Action-Event Handling for Buttons, text boxes, etc.]
        //============================================================

          //Description here...
            //Code here...

        //============================================================


        //Align the Items with HBox(s) & VBox(s)
        //============================================================

          //HBox to align the TableView/Spreadsheet
            //Code here..

          //HBOX for Aligning the Bottom buttons
            HBox bottomButtonAlign = new HBox(20, undoButton, saveButton);

        //============================================================


        //Define & set the scene
        //============================================================

          //[VBox for ordering all of the Scene Items/Objects]
            VBox finalAlignment = new VBox(20, mainTitle, bottomButtonAlign);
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

              //Parse all of the other lines of data/saved links and add them to the table
                //Code here...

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