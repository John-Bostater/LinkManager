/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Object that will display a new Scene with whatever Tutorial has been loaded OR the 'Main Tutorial(s) Page' where the user has access to all of them by name
		This Object will display videos for when the user double-click(s) upon a tutorials name or one is loaded via:  Main(String args[])


[Statement]:
  A notable usage of AI occurred with creating boiler plate code for the MediaPlayer, MediaView, Throbber, & Slider Progress Bar (as well as their Event-handling)
  This code was provided once as a reference then adapted & organized to my specifications for quick referencing & debugging.
    [OpenAI ChatGPT (GPT-6), October 2026.]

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
  //--------------------------------------------------------

    //[Stage]
      private Stage tutorialsStage;

    //[Scenes]
      private Scene tutorialsScene, howToUseScene, keyShortcutScene;

  //--------------------------------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Tutorials(){

        //[Stage]
          tutorialsStage = new Stage();
            tutorialsStage.setTitle("Tutorial Videos");


        //Construct the Tutorials Scene(s) below this line
        //=================================================================================================================

          //[How to Use Scene]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

            //[Label]
              Label howToUseLabel = new Label("How to Use LinkManager");
                howToUseLabel.getStyleClass().add("welcomeHeader0");

            //[Video]
              Media howToUseVideo = new Media(new File("..\\tutorials\\Test.mp4").toURI().toString());

            //[MediaPlayer & Media View]
              MediaPlayer howToMediaPlayer = new MediaPlayer(howToUseVideo);
              MediaView howToMediaView = new MediaView(howToMediaPlayer);
                howToMediaView.setFitWidth(640); howToMediaView.setFitHeight(360); howToMediaView.setPreserveRatio(true);

            //[Button]
              Button playButton = new Button("➤");
                playButton.getStyleClass().add("playVideoButton");

            //[Video Slider]
              Slider videoSlider = new Slider();
                videoSlider.getStyleClass().add("videoSlider");

            //[Progress Bar/Throbber]
              ProgressIndicator progressBar = new ProgressIndicator();
                progressBar.setMaxSize(40, 40);


            //Video Play Option Alignment
              HBox videoAlignment = new HBox(5, playButton, videoSlider);
                videoAlignment.getStyleClass().add("buttonAlign");


            //Final Alignment
              VBox useSceneLayout = new VBox(5, howToUseLabel, howToMediaView, videoAlignment, progressBar);
                useSceneLayout.getStyleClass().add("buttonAlign");

            //Assign the Scene
              howToUseScene = new Scene(useSceneLayout, 1024, 600);
                howToUseScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );


            //[Event Handling]
            //##################################################################################################################

              //Play or Pause the videos
                playButton.setOnAction(e -> {

                  //If the status of the video is playing, pause it & the button when the user presses the button again
                    if(howToMediaPlayer.getStatus() != MediaPlayer.Status.PLAYING){ howToMediaPlayer.play(); playButton.setText("II"); return; }

                  //Else, pause the media player & update the Play Button
                    howToMediaPlayer.pause(); playButton.setText("➤"); 

                });

              //Restart the video
                howToMediaPlayer.setOnEndOfMedia(() -> { howToMediaPlayer.seek(javafx.util.Duration.ZERO); howToMediaPlayer.pause(); playButton.setText("➤"); });

              //[Set Limits for the VideoSlider]
                howToMediaPlayer.setOnReady(() -> { videoSlider.setMin(0); videoSlider.setMax(howToMediaPlayer.getTotalDuration().toMillis()); });

              //[Update the According to Sliders Value]
                videoSlider.setOnMouseReleased(event -> { howToMediaPlayer.seek( javafx.util.Duration.millis(videoSlider.getValue()) ); playButton.setText("➤"); });

              //Video Slider Value Listener
                videoSlider.valueProperty().addListener((obs, oldValue, newValue) -> {

                  //If the Value is Changing, update it
                    if(videoSlider.isValueChanging()){ howToMediaPlayer.seek( javafx.util.Duration.millis(newValue.doubleValue()) ); }


                  //Slide Percentage
                    double slidePercentage = (newValue.doubleValue() - videoSlider.getMin()) / (videoSlider.getMax() - videoSlider.getMin()) * 100;

                  //Dynamically Color/Adapt the SlideBar according to the percentage
                    videoSlider.lookup(".track").setStyle(
                      "-fx-background-color: linear-gradient(to right, " +
                      "#2196F3 0%, #2196F3 " + slidePercentage + "%, " +
                      "#808080 " + slidePercentage + "%, #808080 100%);"
                    );

                });


              //How To Listener for the Video Slider
                howToMediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> { if(!videoSlider.isValueChanging()){ videoSlider.setValue(newTime.toMillis()); } });

              //Have a throbber while we wait for the video to load
                howToMediaPlayer.statusProperty().addListener((obs, oldStatus, newStatus) -> {
 
                  //Video Ready, remove the throbber
                    if(newStatus == MediaPlayer.Status.READY){ progressBar.setVisible(false); } 

                  //Video NOT ready, display the throbber
                    else if(newStatus == MediaPlayer.Status.STALLED || newStatus == MediaPlayer.Status.UNKNOWN){ progressBar.setVisible(true); }

                });

            //##################################################################################################################

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            


          //[Keyboard Shortcut Scene]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            


          //[Cool Feature Scene]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

        //=================================================================================================================


        //Construct the Tutorials Scene (MainPage) below this line
        //=================================================================================================================
        
          //[Labels]
          //-----------------------------------------------------------------------

            //[Main Title Text]
              Label mainText = new Label("Tutorials");
                mainText.getStyleClass().add("welcomeHeader");

          //-----------------------------------------------------------------------


          //[Buttons]
          //---------------------------------------------------------------------------------------------------

            //Clicking upon Buttons will load the new Scene with the video
            //  the new scene loaded should have a wide screen look (i.e. width > height)
              //Code here for creating buttons

            //What is LinkFolder and how to use it
              Button howToUseButton = new Button("Complete Tutorial");
                howToUseButton.getStyleClass().add("regularButton");

            //Keyboard Shortcuts
              Button keyboardShortcutButton = new Button("Keyboard Shortcuts");
                keyboardShortcutButton.getStyleClass().add("regularButton");

            //Cool Feature of LinkManager
            //  How one LinkFolder can make another's desktop shortcut execute/LinkFolders being interlinked
              Button coolFeatureButton = new Button("Cool Feature of LinkManager");
                coolFeatureButton.getStyleClass().add("regularButton");

          //---------------------------------------------------------------------------------------------------


          //[Action-Event Handling]
          //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

            //[How to Use LinkManager]
              howToUseButton.setOnAction(e -> {

                //[Load the Scene & show]
                  tutorialsStage.setScene(howToUseScene);
                  tutorialsStage.show();
                  tutorialsStage.centerOnScreen(); 

              });


            //[Stage Handling]
              tutorialsStage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

                //[Ctrl + Q]: Leave the Page
                  if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){ tutorialsStage.close(); }

                //[Escape]: Leave the Page  (if nothing is already opened)
                  else if(keyPressed.getCode() == KeyCode.ESCAPE){

                    //If the scene is NOT displaying the main one, display it
                      if(tutorialsStage.getScene() != tutorialsScene)
                        { tutorialsStage.setScene(tutorialsScene); tutorialsStage.show(); tutorialsStage.centerOnScreen(); return; }

                    //Else, just close the Stage
                      tutorialsStage.close();

                  }

              });

          //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------


          //[Alignments]
          //---------------------------------------------------------------------------------------------------------

            //Main/Final Vertical Alignment
              VBox finalAlignment = new VBox(10, mainText, howToUseButton, keyboardShortcutButton, coolFeatureButton);
                finalAlignment.getStyleClass().add("buttonAlign");

          //---------------------------------------------------------------------------------------------------------


          //Assign the Scene & set it's CSS
            tutorialsScene = new Scene(finalAlignment, 800, 800);
              tutorialsScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );

          //Set the Scene in the Stage (Default Scene)
            tutorialsStage.setScene(tutorialsScene);

        //=================================================================================================================

      }

  //---------------------------------------------------------------------------------


  //[Methods]
  //--------------------------------------------------------------------------------------------------------------------------------------------

    //Method to Display the Window for the Tutorials Page
      public void DisplayTutorialsWindow(){ tutorialsStage.setScene(tutorialsScene); tutorialsStage.show(); tutorialsStage.centerOnScreen(); }

    //Method to close the Window for the Tutorials Page (does nothing if nothing is being shown)
      public void CloseTutorialsWindow(){ if(tutorialsStage.isShowing()){ tutorialsStage.close(); } }

  //--------------------------------------------------------------------------------------------------------------------------------------------

}