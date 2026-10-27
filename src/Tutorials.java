/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Object that will display a new Scene with whatever Tutorial has been loaded OR the 'Main Tutorial(s) Page' where the user has access to all of them by name
		This Object will display videos for when the user double-click(s) upon a tutorials name or one is loaded via:  Main(String args[])

*/


//[Libraries]
//---------------------------------------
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
import javafx.scene.Node;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.stage.WindowEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;

//File I/O
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardCopyOption;
//---------------------------------------


public class Tutorials{

  //[Elements]
  //---------------------------------

    //[Stage]
      private Stage tutorialsStage;

    //[Scene]
      private Scene tutorialsScene;

  //---------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Tutorials(){

        //[DEBUG!!]
          System.out.println("Constructing Tutorials Object");


//[LEFT OFF HERE!!]

        //Construct the Scene here & Assign it
        

        //[Buttons]
        //----------------------------------------

        //----------------------------------------


        //[MediaPlayer]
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
  //----------------------------------------------------------------------------------

    //Method to Display the Window for the Tutorials Page
      public void DisplayTutorialsWindow(){ tutorialsStage.show(); }

  //----------------------------------------------------------------------------------

}