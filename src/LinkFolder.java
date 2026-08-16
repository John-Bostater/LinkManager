/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:

  Object representing both the page for & a single: "LinkFolder"

  Here users can add links, remove them, or schedule times/days that certain links will open when opening All links within a folder

  "LinkFolder(s)"  are just .JSON files containing links that are indexed: 0-n   as well as scheduled days of the week for links to run (should they have it)

  A user can rename LinkFolders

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

  //[Constructor]
  //-------------------------------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public LinkFolder(Stage primaryStage){

        //primaryStage is for displaying any other pages or scenes specific to this object
        //
        //linkFolderFilePath is the file path of the 'LinkFolder'/.JSON file the user will save their data too & reference


        //[Create the LinkFolder Scene]
        //  Labels, Buttons, TextBox(s), etc.
          //Code here..


        //[Populate Fields with information from the 'linkFolderFilePath']
          //Code here...

      }


  //-------------------------------------------------------------------------------------------------------


  //[Functions]
  //-----------------------------------------------------------------------------

    //"Open" the link folder via the given link
      public static void OpenLinkFolder(String linkFolderFilePath){


      }




    //Populate the fields with the given, loaded, or update with new LinkFolder field Information
      private static void PopulateFields(String linkFolderFilePath){

        //Description here..
          //Code here...

      }      


    //[Name/Rename the LinkFolder]
    //  User can also do this using: f5 on the selected folder?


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