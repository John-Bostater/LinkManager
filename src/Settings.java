/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Settings Page/Object for allowing a user to edit certain program behaviors as they see fit


[IDEAS FOR SETTINGS]

 - Implement a settings  where the user can choose to NOT have back-up LinkFolders clear themselves when the program ends. 

 - Implement a settings page where the user can choose to NOT have back-up LinkFolders clear themselves when the program ends. 

 - Open the settings page as a secondary window (use another Stage for it)

 - Have public methods for  getting/returning  a user's specific setting(s) value:  i.e. return  [true/false] for  'Fullscreen', etc.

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
  //-------------------------------

    //[Stage]
      private Stage settingsStage;

    //[Scene]
      private Scene settingsScene;

  //-------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Settings(){

        //[DEBUG!!]
          System.out.println("Constructing Settings Object");


//[LEFT OFF HERE!!]

        //Construct the Scene here & Assign it


        //[Labels]
        //-----------------------------------------------------------------------
          Label mainText = new Label("Settings");
            mainText.getStyleClass().add("welcomeHeader0");
        //-----------------------------------------------------------------------


        //[Buttons]
        //----------------------------------------

        //----------------------------------------


        //[Alignments]
        //----------------------------------------

        //----------------------------------------


        //Assign the Scene
          //Code here...

      }

  //---------------------------------------------------------------------------------


  //[Methods]
  //-----------------------------------------------------------------

    //Method to Display the Window for the Settings Page
      public void DisplaySettingsWindow(){ settingsStage.show(); }

  //-----------------------------------------------------------------

}