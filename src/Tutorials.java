/*
[Author]: John Bostater

[Creation Date]: 9/21/26


[Description]:
	Object that will display a new Scene with whatever Tutorial has been loaded OR the 'Main Tutorial(s) Page' where the user has access to all of them by name
		This Object will display videos for when the user double-click(s) upon a tutorials name or one is loaded via:  Main(String args[])


[Statement]:
  A notable usage of AI occurred with creating boiler plate code for the MediaPlayer, MediaView, Throbber, & Slider Progress Bar (as well as their Event-handling)
  This code was provided once as a reference then edited, adapted, & organized to my specifications for quick referencing & debugging.
    [OpenAI ChatGPT (GPT-6), October 2026.]


[TO DO]:

 - Shoot tutorial videos! (part by part)

  {PARTS}

    ~ What is LinkManager (TLDR tutorial)

    ~ How to create a new LinkFolder

    ~ Managing a LinkFolder (adding links to websites, desktop & other app shortcuts {i.e. copying & pasting via 'Copy as Path' on .exe(s) & .lnk(s)}, stuff like that)


  {Video Idea/Editing}

    ~ Each Part will start with a black title screen that has fade in text saying what section it is, the black will then fade away relativelt quickly as the tutorial begins

 - HAVE A DROPDOWN MENU OF TIMESTAMPS / TITLES of the video(s) various sub-sections: 'What is LinkManager' 'What is a LinkFolder' 'Creating a new linkfolder', etc.
    when a user select a video the video will skip to the beginning of said tutorial.

 - Create a button that will allow user's to refresh videos (if they become super laggy/choppy somehow)

*/


//[Packages]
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
      private Stage primaryStage, tutorialsStage;

    //[Scenes]
      private Scene tutorialsScene, howToUseScene, keyShortcutScene;

    //[MediaPlayers]
      private MediaPlayer howToMediaPlayer, shortCutMediaPlayer;

    //[Buttons]
      private Button howToPlayButton, shortCutPlayButton;

    //[Reference to the MainPage Object]
      private MainPage mainPageObject;

    //[Settings Object]
      private Settings settingsObject;

  //--------------------------------------------------------


  //[Constructor]
  //---------------------------------------------------------------------------------

    //Create the Scene & Action-Event Handlers for buttons, textfield inputs, etc.
      public Tutorials(Stage primaryStage, MainPage mainPageObject, Settings settingsObject){

        //[DEBUG!!]
          System.out.println("\nTutorials Constructor Called");


        //[Object Assignment]
          this.mainPageObject = mainPageObject;
            this.settingsObject = settingsObject;


        //[Stage Assignments]
          tutorialsStage = new Stage();
            tutorialsStage.setTitle("Tutorial Videos");
          this.primaryStage = primaryStage;


        //Construct the Tutorials Scene(s) below this line
        //=================================================================================================================

          //[How to Use Scene]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

            //[Label(s)]
            //--------------------------------------------------------------------

              //Main Text
                Label howToUseLabel = new Label("How to Use LinkManager");
                  howToUseLabel.getStyleClass().add("welcomeHeader2");

              //Sub Text
                Label howToUseNoteLabel = new Label("*To follow along with the Tutorial");
                  howToUseNoteLabel.getStyleClass().add("smallNoteLabel");

            //--------------------------------------------------------------------


            //[Video]
              Media howToUseVideo = new Media(new File("..\\tutorials\\Test.mp4").toURI().toString());

            //[MediaPlayer & Media View]
              howToMediaPlayer = new MediaPlayer(howToUseVideo);
                MediaView howToMediaView = new MediaView(howToMediaPlayer);
                  howToMediaView.setFitWidth(800); howToMediaView.setFitHeight(450); howToMediaView.setPreserveRatio(true);


            //[Button(s)]
            //--------------------------------------------------------------------
 
              //Play Video
                howToPlayButton = new Button("➤");
                  howToPlayButton.getStyleClass().add("playVideoButton");

              //Mute Video
                Button muteVideoButton = new Button("Mute");
                  muteVideoButton.getStyleClass().add("muteVideoButton");

              //Reopen the MainPage (allows user to follow along with tutorial(s))
                Button openMainPage = new Button("Open MainPage");
                  openMainPage.getStyleClass().add("regularButton2");

              //Go Back to the Tutorials Page
                Button goBackButton0 = new Button("Exit");
                  goBackButton0.getStyleClass().add("exitButton2");

            //--------------------------------------------------------------------


            //[Video Slider]
              Slider videoSlider = new Slider();
                videoSlider.getStyleClass().add("videoSlider");

            //[Progress Bar/Throbber]
              ProgressIndicator progressBar = new ProgressIndicator();
                progressBar.setMaxSize(40, 40);


            //Video Play Option Alignment
              HBox videoAlignment = new HBox(5, progressBar, videoSlider, muteVideoButton);
                videoAlignment.getStyleClass().add("buttonAlign");


            //Horizontally align the buttons
              HBox horizontalButtonAlign = new HBox(10, openMainPage, goBackButton0);
                horizontalButtonAlign.getStyleClass().add("buttonAlign");


            //Second to Final Alignment
              VBox useSceneLayout = new VBox(5, howToUseLabel, howToMediaView, videoAlignment, horizontalButtonAlign, howToUseNoteLabel);
                useSceneLayout.getStyleClass().add("buttonAlign");

            //Assign the Scene
              howToUseScene = new Scene(useSceneLayout, 1024, 650);
                howToUseScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
                  howToUseScene.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


            //[Event Handling]
            //##################################################################################################################

              //Play or Pause the videos
                howToPlayButton.setOnAction(e -> {

                  //If the status of the video is playing, pause it & the button when the user presses the button again
                    if(howToMediaPlayer.getStatus() != MediaPlayer.Status.PLAYING){ howToMediaPlayer.play(); howToPlayButton.setText("II"); return; }

                  //Else, pause the media player & update the Play Button
                    howToMediaPlayer.pause(); howToPlayButton.setText("➤"); 

                });

              //[Mute Audio]
                muteVideoButton.setOnAction(e -> {

                  //[Mute Audio]
                    if(!howToMediaPlayer.isMute()){ howToMediaPlayer.setMute(true); muteVideoButton.setText("Unmute"); return; }

                  //[Unmute Audio]
                    else{ howToMediaPlayer.setMute(false); muteVideoButton.setText("Mute"); }

                });

              //Restart the video
                howToMediaPlayer.setOnEndOfMedia(() -> { howToMediaPlayer.seek(javafx.util.Duration.ZERO); howToMediaPlayer.pause(); howToPlayButton.setText("➤"); });

              //[Set Limits for the VideoSlider]
                howToMediaPlayer.setOnReady(() -> { videoSlider.setMin(0); videoSlider.setMax(howToMediaPlayer.getTotalDuration().toMillis()); });

              //[Update the According to Sliders Value]
                videoSlider.setOnMouseReleased(event -> { howToMediaPlayer.seek( javafx.util.Duration.millis(videoSlider.getValue()) ); howToPlayButton.setText("➤"); });

              //Video Slider Value Listener
                videoSlider.valueProperty().addListener((obs, oldValue, newValue) -> {

                  //If the Value is Changing, update it
                    if(videoSlider.isValueChanging()){

                      //Pause the video if it is playing, update playbutton text
                        if(howToMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING){ howToMediaPlayer.pause(); howToPlayButton.setText("II"); }

                      //Seek with the new value
                        howToMediaPlayer.seek( javafx.util.Duration.millis(newValue.doubleValue()) );

                    }

                  //Slide Percentage
                    double slidePercentage = (newValue.doubleValue() - videoSlider.getMin()) / (videoSlider.getMax() - videoSlider.getMin()) * 100;

                  //Dynamically Color/Adapt the SlideBar according to the percentage
                    videoSlider.lookup(".track").setStyle(
                      "-fx-background-color: linear-gradient(to right, " +
                      "#2196F3 0%, #2196F3 " + slidePercentage + "%, " +
                      "#808080 " + slidePercentage + "%, #808080 100%);"
                    );

                });


              //[Load MainPage]
                openMainPage.setOnAction(e -> { primaryStage.show(); });

              //How To Listener for the Video Slider
                howToMediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> { if(!videoSlider.isValueChanging()){ videoSlider.setValue(newTime.toMillis()); } });

              //Have a throbber while we wait for the video to load
                howToMediaPlayer.statusProperty().addListener((obs, oldStatus, newStatus) -> {
 
                  //Video Ready, 'remove' the throbber
                    if(newStatus == MediaPlayer.Status.READY && newStatus != MediaPlayer.Status.STALLED){ videoAlignment.getChildren().set(0, howToPlayButton); } 

                });


              //[Go Back]
                goBackButton0.setOnAction(e -> {

                  //Close the Tutorials Stage
                    tutorialsStage.setScene(tutorialsScene);

                  //If the Video Is playing Pause it
                    PausePlayingVideos();

                  //Center the Window back on the Screen
                    tutorialsStage.centerOnScreen();

                });

            //##################################################################################################################

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            


          //[Keyboard Shortcut Scene]
          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

            //[Label(s)]
            //--------------------------------------------------------------------

              //Main Text
                Label shortCutLabel = new Label("Keyboard Shortcuts");
                  shortCutLabel.getStyleClass().add("welcomeHeader2");

              //Sub Text
                Label shortCutNoteLabel = new Label("*To follow along with the Tutorial");
                  shortCutNoteLabel.getStyleClass().add("smallNoteLabel");

            //--------------------------------------------------------------------


            //[Video]
              Media shortCutVideo = new Media(new File("..\\tutorials\\Test0.mp4").toURI().toString());

            //[MediaPlayer & Media View]
              shortCutMediaPlayer = new MediaPlayer(shortCutVideo);
                MediaView shortCutMediaView = new MediaView(shortCutMediaPlayer);
                  shortCutMediaView.setFitWidth(800); shortCutMediaView.setFitHeight(450); shortCutMediaView.setPreserveRatio(true);


            //[Button(s)]
            //--------------------------------------------------------------------
 
              //Play Video
                shortCutPlayButton = new Button("➤");
                  shortCutPlayButton.getStyleClass().add("playVideoButton");

              //Mute Video
                Button shortCutMuteButton = new Button("Mute");
                  shortCutMuteButton.getStyleClass().add("muteVideoButton");

              //Reopen the MainPage (allows user to follow along with tutorial(s))
                Button shortCutOpenMainPage = new Button("Open MainPage");
                  shortCutOpenMainPage.getStyleClass().add("regularButton2");

              //Go Back to the Tutorials Page
                Button goBackButton1 = new Button("Exit");
                  goBackButton1.getStyleClass().add("exitButton2");

            //--------------------------------------------------------------------


            //[Video Slider]
              Slider shortCutVideoSlider = new Slider();
                shortCutVideoSlider.getStyleClass().add("videoSlider");

            //[Progress Bar/Throbber]
              ProgressIndicator shortCutProgressBar = new ProgressIndicator();
                shortCutProgressBar.setMaxSize(40, 40);


            //Video Play Option Alignment
              HBox shortCutVideoAlignment = new HBox(5, shortCutProgressBar, shortCutVideoSlider, shortCutMuteButton);
                shortCutVideoAlignment.getStyleClass().add("buttonAlign");


            //Horizontally align the buttons
              HBox horizontalButtonAlign0 = new HBox(10, shortCutOpenMainPage, goBackButton1);
                horizontalButtonAlign0.getStyleClass().add("buttonAlign");


            //Final Alignment
              VBox shortCutSceneAlign = new VBox(5, shortCutLabel, shortCutMediaView, shortCutVideoAlignment, horizontalButtonAlign0, shortCutNoteLabel);
                shortCutSceneAlign.getStyleClass().add("buttonAlign");

            //Assign the Scene
              keyShortcutScene = new Scene(shortCutSceneAlign, 1024, 650);
                keyShortcutScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
                  keyShortcutScene.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


            //[Event Handling]
            //##################################################################################################################

              //Play or Pause the videos
                shortCutPlayButton.setOnAction(e -> {

                  //If the status of the video is playing, pause it & the button when the user presses the button again
                    if(shortCutMediaPlayer.getStatus() != MediaPlayer.Status.PLAYING){ shortCutMediaPlayer.play(); shortCutPlayButton.setText("II"); return; }

                  //Else, pause the media player & update the Play Button
                    shortCutMediaPlayer.pause(); shortCutPlayButton.setText("➤"); 

                });

              //[Mute Audio]
                shortCutMuteButton.setOnAction(e -> {

                  //[Mute Audio]
                    if(!shortCutMediaPlayer.isMute()){ shortCutMediaPlayer.setMute(true); shortCutMuteButton.setText("Unmute"); return; }

                  //[Unmute Audio]
                    else{ shortCutMediaPlayer.setMute(false); shortCutMuteButton.setText("Mute"); }

                });

              //Restart the video
                shortCutMediaPlayer.setOnEndOfMedia(() -> { shortCutMediaPlayer.seek(javafx.util.Duration.ZERO); shortCutMediaPlayer.pause(); shortCutPlayButton.setText("➤"); });

              //[Set Limits for the VideoSlider]
                shortCutMediaPlayer.setOnReady(() -> { shortCutVideoSlider.setMin(0); shortCutVideoSlider.setMax(shortCutMediaPlayer.getTotalDuration().toMillis()); });

              //[Update the According to Sliders Value]
                shortCutVideoSlider.setOnMouseReleased(event -> { shortCutMediaPlayer.seek( javafx.util.Duration.millis(shortCutVideoSlider.getValue()) ); shortCutPlayButton.setText("➤"); });

              //Video Slider Value Listener
                shortCutVideoSlider.valueProperty().addListener((obs, oldValue, newValue) -> {

                  //If the Value is Changing, update it
                    if(shortCutVideoSlider.isValueChanging()){

                      //Pause the video if it is playing, update playbutton text
                        if(shortCutMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING){ shortCutMediaPlayer.pause(); shortCutPlayButton.setText("II"); }

                      //Seek with the new value
                        shortCutMediaPlayer.seek( javafx.util.Duration.millis(newValue.doubleValue()) );

                    }


                  //Slide Percentage
                    double slidePercentage = (newValue.doubleValue() - shortCutVideoSlider.getMin()) / (shortCutVideoSlider.getMax() - shortCutVideoSlider.getMin()) * 100;

                  //Dynamically Color/Adapt the SlideBar according to the percentage
                    shortCutVideoSlider.lookup(".track").setStyle(
                      "-fx-background-color: linear-gradient(to right, " +
                      "#2196F3 0%, #2196F3 " + slidePercentage + "%, " +
                      "#808080 " + slidePercentage + "%, #808080 100%);"
                    );

                });

              //[Load MainPage]
                shortCutOpenMainPage.setOnAction(e -> { primaryStage.show(); });

              //How To Listener for the Video Slider
                shortCutMediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> { if(!shortCutVideoSlider.isValueChanging()){ shortCutVideoSlider.setValue(newTime.toMillis()); } });

              //Have a throbber while we wait for the video to load
                shortCutMediaPlayer.statusProperty().addListener((obs, oldStatus, newStatus) -> {
 
                  //Video Ready, 'remove' the throbber
                    if(newStatus == MediaPlayer.Status.READY && newStatus != MediaPlayer.Status.STALLED){ shortCutVideoAlignment.getChildren().set(0, shortCutPlayButton); } 

                });

              //[Go Back]
                goBackButton1.setOnAction(e -> { goBackButton0.fire(); });

            //##################################################################################################################

          //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~            

        //=================================================================================================================


        //Construct the Tutorials Scene (MainPage) below this line
        //=================================================================================================================
        
          //[Labels]
          //-----------------------------------------------------------------------

            //[Main Title Text]
              Label mainText = new Label("Tutorials");
                mainText.getStyleClass().add("welcomeHeader1");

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

            //Go Back Button
              Button goBackButton = new Button("Exit");
                goBackButton.getStyleClass().add("cancelButton");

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


            //[KeyBoard Shortcuts LinkManager]
              keyboardShortcutButton.setOnAction(e -> {

                //[Load the Scene & show]
                  tutorialsStage.setScene(keyShortcutScene);
                  tutorialsStage.show();
                  tutorialsStage.centerOnScreen(); 

              });


            //[Stage Handling]
              tutorialsStage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

                //[Ctrl + Q]: Leave the Page
                  if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){

                    //Close the Tutorials Stage
                      tutorialsStage.close();

                    //Clear this Object's data (set to null for easier Garbage Collection)
                      ClearAllObjectData();

                    //If the Primary Stage is NOT showing, open it
                      if(!primaryStage.isShowing()){ primaryStage.show(); }

                    //If the Video Is playing Pause it
                      PausePlayingVideos();

                    //Delete the Tutorials Object
                      mainPageObject.DeleteTutorials(); this.mainPageObject = null;

                  }

                //[Escape]: Leave the Page  (if nothing is already opened)
                  else if(keyPressed.getCode() == KeyCode.ESCAPE){

                    //If the scene is NOT displaying the main one, display it
                      if(tutorialsStage.getScene() != tutorialsScene){ goBackButton0.fire(); return; }

                    //Else, just close the Stage
                      tutorialsStage.close();

                    //Clear this Object's data (set to null for easier Garbage Collection)
                      ClearAllObjectData();

                    //Load the MainPage
                      if(!primaryStage.isShowing()){

                        //Load the Primary Stage/Scene
                          primaryStage.show();

                        //If the Video Is playing Pause it
                          PausePlayingVideos();

                        //Delete the Tutorials Object
                          mainPageObject.DeleteTutorials(); this.mainPageObject = null;

                      }

                  }

              });


            //[Go Back Button]
              goBackButton.setOnAction(e -> { tutorialsStage.close(); primaryStage.show(); mainPageObject.DeleteTutorials(); this.mainPageObject = null; });

          //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------


          //[Alignments]
          //-------------------------------------------------------------------------------------------------------------------------

            //Main/Final Vertical Alignment
              VBox finalAlignment = new VBox(15, mainText, howToUseButton, keyboardShortcutButton, goBackButton);
                finalAlignment.getStyleClass().add("buttonAlign");

          //-------------------------------------------------------------------------------------------------------------------------


          //Assign the Scene & set it's CSS
            tutorialsScene = new Scene(finalAlignment, 800, 800);
              tutorialsScene.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
                tutorialsScene.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


          //[Closing the Window Event Handler]
            tutorialsStage.setOnHidden(e -> { PausePlayingVideos(); ClearAllObjectData(); mainPageObject.DeleteTutorials(); this.mainPageObject = null; System.gc(); });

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
      public void CloseTutorialsWindow(){ if(tutorialsStage.isShowing()){ tutorialsStage.close(); if(mainPageObject != null){ mainPageObject.DeleteTutorials(); this.mainPageObject = null; } } }


    //Pause any videos that are playing
      private void PausePlayingVideos(){

        //Return if null
          if(howToMediaPlayer == null || shortCutMediaPlayer == null){ return; }


        //[How To Use]
          if(howToMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING){ howToMediaPlayer.pause(); howToPlayButton.setText("➤"); }

        //[Keyboard Shortcut]
          if(shortCutMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING){ shortCutMediaPlayer.pause(); shortCutPlayButton.setText("➤"); }

      }


    //Method to clear all of the Global Data
      private void ClearAllObjectData(){

        //[Set Data to Null (Free)]
          tutorialsScene = null;
          howToUseScene = null;
          keyShortcutScene = null;
          howToMediaPlayer = null;
          shortCutMediaPlayer = null;
          howToPlayButton = null;
          shortCutPlayButton = null;
          tutorialsStage = null;
          primaryStage = null;
          settingsObject = null;

      }

  //--------------------------------------------------------------------------------------------------------------------------------------------

}