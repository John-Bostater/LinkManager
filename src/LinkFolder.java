/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:

  Object representing both the page for & a single: "LinkFolder"

  Here users can add links, remove them, or schedule times/days that certain links will open when opening All links within a folder

  "LinkFolder(s)"  are just .JSON files containing links that are indexed: 0-n   as well as scheduled days of the week for links to run (should they have it)

  A user can rename LinkFolders


[IMPORTANT]:

  Either create a button that allows a user to save their changes or automatically save the user's changes everytime they make a change to a field
  

[Data Entry Fields]: 
  - LinkFolder Name

  - Links

  - Time/Days of the week we perform Execution for a specific Link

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
//-------------------------------------


//[Object that loads the LinkFolder Page/Scene as well as data & manager]
public class LinkFolder{

  //[Elements]
  //-------------------------------------------------

    //Stage for displaying relevant Scene(s)
      Stage primeStage; 
  //-------------------------------------------------


  //[Constructor]
  //-------------------------------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public LinkFolder(Stage primaryStage){

        //Set the primaryStage is for displaying any other pages or scenes specific to this object
          primeStage = primaryStage;


        //[Create the LinkFolder Scene]
        //  Labels, Buttons, TextBox(s), etc.
          //Code here..


        //[Main Title] - The LinkFolder's name
          Label mainTitle = new Label("<LinkFolder Name>");


        //[Action-Event Handling for Buttons, text boxes, etc.]


        //Align the Items with HBox(s) & VBox(s)
          //Code here...


      }


  //-------------------------------------------------------------------------------------------------------


  //[Functions]
  //-----------------------------------------------------------------------------

    //Open the LinkFolder via the given 'LinkFolder' file path
    //  This is the main function for loading the view/scene of a certain LinkFolder
      public static void OpenLinkFolder(String linkFolderFilePath){


        //[DEBUG!!]
          System.out.println("LinkFolder we want to Access!!  " + linkFolderFilePath);

        //Gather the LinkFolder
          File linkFolderFile = new File(linkFolderFilePath);


        //If the LinkFolder file we want to open is empty, leave all of the Text Fields empty
          if(linkFolderFile.length() == 0 && linkFolderFile.exists()){ 

            //Call the primary stage to display the scene we created in the constructor
              System.out.println("File IS empty");
          }

        //Else, use the function/method Populate Fields to populate all of the text fields with the loaded data
          else{

            //[DEBUG!!]
              System.out.println("File is NOT empty");


            //Load the JSON file data from the Executable "LinkFolderJsonParser.exe"

            //[DEBUG!!]
              //System.out.println(linkFolderJSON.get("name").asText());

          }

      }


    //Populate the fields with the given, loaded, or update with new LinkFolder field Information
      private static void PopulateFields(String linkFolderFilePath){

        //Description here..
          //Code here...

      }      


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