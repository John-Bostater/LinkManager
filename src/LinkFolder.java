/*
[Author]: John Bostater

[Creation Date]: 7/6/26

[Description]:

  Object representing both the page for & a single: "LinkFolder"

  Here users can add links, remove them, or schedule times/days that certain links will open when opening All links within a folder

  "LinkFolder(s)"  are just .JSON files containing links that are indexed: 0-n   as well as scheuled days of the week for links to run (should they have it)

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
      public LinkFolder(Stage primaryStage, String linkFolderFilePath){

        //primaryStage is for displaying the Scene created for displaying the LinkFolder(s) contents

        //[Create the LinkFolder Scene]
        //  Labels, Buttons, TextBox(s), etc.
          //Code here..


        //[Populate Fields with information from the 'linkFolderFilePath']
          //Code here...

        System.out.println("Hello, World!");

      }


  //-------------------------------------------------------------------------------------------------------


  //[Functions]
  //-----------------------------------------------------------------------------

    //Populate the fields with the given, loaded, or new LinkFolder's Information
      private static void PopulateFields(){

        //Description here..
          //Code here...

      }      


    //[Add a Link to the LinkFolder]


    //[Remove a Link from the LinkFolder]


    //[Set a Time Schedule / Day(s) for a link to activate]


    //[Open All Links]


    //[Open Select Links]


    //[Open One Link]


  //-----------------------------------------------------------------------------


}