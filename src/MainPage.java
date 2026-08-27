/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:
	Display a list of the user's saved: LinkFolders
		Allow users to either open a single link, remove it, or set a date/time that it will go off

	The LinkFolders will have a dropdown button which will allow a user to see all of their saved links
		-	a user can use checkboxes on these links should they like to select certain links to be opened, also have a button to open a link individually


[Save Data & Txt files in]: C:\Users\<userName>\AppData\Local\LinkManager\LinkFolders


[User Preferences can be saved in]: C:\Users\<userName>\AppData\Roaming\LinkManager
	(Should you need or like to do such)


[Links are opened via an Exe]:

	WindowlessRun.exe 	(this takes args which specify which links to open & from which folder)

[TO DO]:

	- Open to the "ManageFolders" page everytime the user

	- Function that will quit/exit the program once a link is opened ()

	- Allow the user to uninstall the entire program/application from the App

	- Allow the user to access Tutorial Videos from the MainPage

*/


//[Libraries]
//--------------------------------------
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import javafx.scene.input.Clipboard;

//File I/O
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
//--------------------------------------


public class MainPage{

  //[Elements]
  //----------------------------------------------

	//Primary Stage 
	  private Stage primeStage;
		
	//Welcome Page (First Page/Scene of Program)
	  private Scene welcomePage;

	//Create a New/Enter Name for a LinkFolder Page
	  private Scene newLinkFolderNamePage;


	//[TextAreas]
	  TextArea linkFolderNameTxtBox;

	//[Files]
		File linkFolderFile;

	//Object for the LinkFolder
	//	(This object will be reassigned everytime the user loads or creates a new LinkFolder to Manage, make sure to garbage collect unused/old allocations)
	  LinkFolder linkFolder;


	//Object for the Settings Page
	  //Code here...


	//Track the number of the latest linkFolder
	  private short lastLinkFolderNum = -1;

	//String containing the name of the LinkFolder the user has created or wanted to enter
	  private String linkFolderName = "";

	//[Booleans]

	//Flag to prevent a double paste event
	  private boolean doublePaste = false;

  //----------------------------------------------


  //Constructor of the Portals Object/Class
  //------------------------------------------------------------------------------------------------------------------
	public MainPage(Stage primaryStage){


	  //[Welcome Page Scene Creation]        
	  //The 'Welcome Page' is the "Portal to the Portals", so to speak.
	  //i.e.  We will navigate to the other portals from here {Patient, Nurse Doctor}

	  //[Labels]
	  //==========================================================================================================================

		//Welcome Label
		  Label header0 = new Label("Welcome"); 
			//Set the CSS for the Label
			  header0.getStyleClass().add("welcomeHeader");
		
		//Sub-message
		  Label header1 = new Label("How would you like to proceed?");
			//Set the CSS for the Label
			  header1.getStyleClass().add("subHeader");

	  //==========================================================================================================================

		
	  //[Buttons]
	  //=============================================================================================
  
		//3 pathways of navigation
		  Button continueBtn = new Button("Continue");
		  Button tutorialBtn = new Button("Tutorial");
		  Button exitBtn = new Button("Exit");
	  //=============================================================================================

			
	  //Load Logo onto Main Page (if one exists):
	  //=============================================================================================

		//Description here
		  //Code here...

	  //=============================================================================================  
		
	
	  //Vertically align the elements 
	  //=============================================================================================================  

	    //Vertical Box to align headers & buttons
		  VBox buttonsSection = new VBox(20, continueBtn, tutorialBtn, exitBtn);


	    //[Set text within Buttons]
		  continueBtn.getStyleClass().add("continueButton");
		  exitBtn.getStyleClass().add("exitButton");
	
	    //Set Padding & Alignment
		  buttonsSection.setAlignment(Pos.CENTER);
		  buttonsSection.setPadding(new Insets(10, 0, 10, 0));
			
	    //Set up the main layout of the GUI 
		  VBox mainLayout = new VBox(20, header0, header1, buttonsSection);
		    //Set all of the relevant Labels, Photos, and Buttons into center alignment
			  mainLayout.setPadding(new Insets(10));
			  mainLayout.setAlignment(Pos.CENTER);

	  //=============================================================================================================  
			
	  	
	  //Action Event Handling  {Welcome Page}
	  //================================================================================================================
	  	
	    //Load the scene for the LinkFolder Manager
	  	  continueBtn.setOnAction(e -> { loadMainPage(); }); 
	  	
	  	
	    //End the program (More of a debug thing but why not keep it)
	  	  exitBtn.setOnAction(e -> {
  
	  	    //Clear & Delete all allocated Objects
	  		  welcomePage = null;
  
	  	    //Close the Stage/GUI
	  		  primeStage.close();
	  	  });
  
	  //================================================================================================================
  

	  //Define/Create the welcomePage Scene	//[4x3] aspect ratio
		welcomePage = new Scene(mainLayout, 1024, 768);


	  //Create the 'Enter name for New LinkFolder' Scene/Page (below this line)
	  //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++


	  //Count all of the LinkFolders the user has created previously (helps with default naming)

	  //Folder we want to access
		linkFolderFile = new File( String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders", System.getProperty("user.name")) );
		  
	  //Get the number of LinkFolders in the Directory
		lastLinkFolderNum = (short)linkFolderFile.listFiles().length;
		

	  //[Labels]
	  //===============================================================

		//Instruction/Main Header Label
		  header0 = new Label("Enter the Name of the New LinkFolder"); 
			//Set the CSS for the Label
			  header0.getStyleClass().add("newLinkFolderHeader");			
	  //===============================================================


	  //[TextAreas]
	  //==================================================================================

		//Enter the name for the new LinkFolder
		  linkFolderNameTxtBox = new TextArea("LinkFolder" + lastLinkFolderNum); 
			//Set CSS of text field
			  linkFolderNameTxtBox.getStyleClass().add("linkFolderNameInput");

	  //==================================================================================
		

	  //[Buttons]
	  //=============================================================================================
  
		//Accept Text & Navigate Page
		  Button acceptTxtBtn = new Button("Continue");
		  Button declineTxtBtn = new Button("Cancel");
	  //=============================================================================================

	
	  //Vertically align the elements 
	  //=============================================================================================================  

		//VBox to align Buttons
		  VBox buttonAlign = new VBox(20, acceptTxtBtn, declineTxtBtn);
			//Set the Positioning, etc.
			  buttonAlign.setAlignment(Pos.CENTER);


	    //Vertical Box to align Headers & Buttons
		  buttonsSection = new VBox(20, linkFolderNameTxtBox, buttonAlign);


	    //[Set CSS within Buttons]
		  acceptTxtBtn.getStyleClass().add("continueButton");
		  declineTxtBtn.getStyleClass().add("cancelButton");
	
	    //Set Padding & Alignment
		  buttonsSection.setAlignment(Pos.CENTER);
		  buttonsSection.setPadding(new Insets(10, 0, 10, 0));
			
	    //Set up the main layout of the GUI 
		  mainLayout = new VBox(20, header0, buttonsSection);
		    //Set all of the relevant Labels, Photos, and Buttons into center alignment
			  mainLayout.setPadding(new Insets(10));
			  mainLayout.setAlignment(Pos.CENTER);

	  //=============================================================================================================  
			
	  	
	  //Action Event Handling  {Enter New LinkFolder Name Scene}
	  //================================================================================================================

		//Clear the TextArea when the user interacts with it initially
		//	If the TextArea contains the default text, clear it
		  linkFolderNameTxtBox.setOnMouseClicked(e -> { if(linkFolderNameTxtBox.getText().contains("LinkFolder" + lastLinkFolderNum)){ linkFolderNameTxtBox.clear(); } });

		//Clear the Default Text if a user types too
		  linkFolderNameTxtBox.setOnKeyPressed(e -> {

			//If the TextArea contains the default text, clear it
			  if(linkFolderNameTxtBox.getText().contains("LinkFolder" + lastLinkFolderNum)){ 

				//User has pasted a new String
				  if(e.isControlDown() && e.getCode() == KeyCode.V){ linkFolderNameTxtBox.setText(Clipboard.getSystemClipboard().getString()); }

				//Else, insert the single char entered
				  else if(!e.isControlDown() && !e.isShiftDown()
						&& e.getCode() != KeyCode.UP && e.getCode() != KeyCode.DOWN && e.getCode() != KeyCode.LEFT && e.getCode() != KeyCode.RIGHT
				  ){ linkFolderNameTxtBox.setText(e.getCharacter()); linkFolderNameTxtBox.positionCaret(1); } 

			  }

		  });


	    //Load the scene for the LinkFolder Manager
	  	  acceptTxtBtn.setOnAction(e -> {

//[TO DO!!!]
//
//Make sure the user does not enter the name of a linkfolder that already exists
//	(otherwise it will rewrite all of the file data for the specified LinkFolder)


			//Collect the name of the folder that the user has created (in case they don't use the normal naming conventions)
			  linkFolderName = linkFolderNameTxtBox.getText();

			//Save the path to the Txt the user wants to view
			  String linkFolderPath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linkFolderName);

//[NEW!!]
			//Do NOT proceed if the file already exists (warn the user via the warningLabel Label Object)
			  if(Files.exists(Path.of(linkFolderPath))){ System.out.println("FILE ALREADY EXISTS"); return; }


			//Create the .txt with the name the user has entered
			  try{


				//Create the File using the name entered
				  File newLinkFolderTxt = new File( linkFolderPath );
				  newLinkFolderTxt.createNewFile();

				//Create the LinkFolder Object if it does not already exist	
				  if(linkFolder == null){ linkFolder = new LinkFolder(primeStage, this); }


				//Write the name of the LinkFolder into the New LinkFolder File
				//	This will be the first line of the .txt
				  Files.writeString(Path.of(linkFolderPath), linkFolderName + "\n");
				  

				//[TEST WRITE!!]
				//	Append some strings containing links to the file to mimic links
				  Files.writeString(Path.of(linkFolderPath), "https://www.youtube.com\tHello!\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
				  Files.writeString(Path.of(linkFolderPath), "https://www.google.com\tAnother TEST!\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);


				//Increment the counter for the number of files
				  lastLinkFolderNum++;

				//Call the LinkFolder method for loading the information relevant to the "LinkFolder" the user is going to open
				//	This method will also display the linkFolder we are going to open
				  linkFolder.OpenLinkFolder(linkFolderPath);

			  }

			//Catch Errors with IO
			  catch(IOException ioError){}


			//[DEBUG!!]
			  //System.out.println(linkFolderName);  

	  	  }); 
	  	
	  	
		//Decline the New LinkFolder creation (go back to the MainPage)
	  	  declineTxtBtn.setOnAction(e -> { loadMainPage(); });
  
	  //================================================================================================================
  

	  //Create the Scene
		newLinkFolderNamePage = new Scene(mainLayout, 1024, 768);


	  //[Connect the CSS to the Scenes we created]
		welcomePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
		newLinkFolderNamePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );


	  //[Set/Use the Stage for this Object]
		primeStage = primaryStage;
	}
  //------------------------------------------------------------------------------------------------------------------



  //Method(s) of the Portals Object/Class
  //------------------------------------------------------------------------------------------------------------------

	//Delete the LinkFolder Reference
	  public void DeleteLinkFolder(){ linkFolder = null; }


	//[Welcome Page Load]
	  public void loadWelcomePage() {

		//Set the Scene of the Stage & Display it
			primeStage.setScene(welcomePage);
			primeStage.show();
	  }


	//[Main Page Load]
	  public void loadMainPage(){

/*[TO DO/Program Note]

From here the user will decide whether they would like to create a new LinkFolder, manage LinkFolders, 
or quickly do so via the QuickView Panel @ the bottom, also have a settings option
*/


		//[Labels]
		//============================================================================================

		  //[Main Header Label]
			Label mainHeaderLbl = new Label("Main Page");
			//Set the Font of the Label
			  mainHeaderLbl.getStyleClass().add("welcomeHeader");
		//============================================================================================


		//[Buttons]
		//============================================================================================

		  //[Button for Creating a new Link Folder]
			Button createLinkFolderBtn = new Button("Create a new Link Folder");

		  //[Button For Directing to Link Folder Manager Page]
			Button manageLinkFoldersBtn = new Button("Manage & edit Link Folder(s)");

		  //[Button For More Tutorials/More Information]
			Button moreInfoBtn = new Button("More Information/Tutorials");

		  //[Button for Settings]
		  //	Always start program on a certain page, dark/light mode, stuff like that
			Button settingsBtn = new Button("Settings");

		  //[Button to go Back to Main Page]
			Button goBack = new Button("Go Back");
			  //Set the dimensions of the Buttons
			  //[Width x Height]
				goBack.setPrefSize(125, 40);  
				goBack.setMinSize(125, 40);
				goBack.setMaxSize(125, 40);
			  //Set the Font of the Button's text
				goBack.setStyle("-fx-font-size: 24px; -fx-font-family: 'Times New Roman';");
		//============================================================================================


		//[Action-Event Handling]
		//======================================================================================

		  //[Create a New Link Folder]
		  //	this will open the object related to the linkfolder UI
			createLinkFolderBtn.setOnAction(e -> {

			  //Display a scene where it contains a text box for the user to enter the LinkFolder's name (it will contain a default name)
			  //	then have two buttons:		
			  //
			  //	[Accept]: Create a .Txt with the name entered in the textbox scene shown & continue to the DisplayLinkFolder Method Below
			  //	[Decline]: return the user to the previous page/welcome page
				

			  //Set the Scene of the Page and display it 
				primeStage.setScene(newLinkFolderNamePage);
				primeStage.show();

			});


		  //[Manage or Edit a Link Folder]
			//Code here...

			//Call the Method:  OpenLinkFolder(String linkFolderPath)


		  //Go Back (Set all of the global Objects to 'null' and go back)
			goBack.setOnAction(e -> { loadWelcomePage(); });
		//======================================================================================


		//[Update Relevant Data]
		//===========================================================================
		
		  //Update the new DefaultLink Folder TextArea
			lastLinkFolderNum = (short)linkFolderFile.listFiles().length;
			  linkFolderNameTxtBox.setText("LinkFolder" + lastLinkFolderNum); 


		  //[DEBUG!!]
		  //System.out.println("NEW NUMBER: " + lastLinkFolderNum);

		//===========================================================================


		//[Scene & Alignments]
		//============================================================================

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
	  }

	//------------------------------------------------------------------------------------------------------------------
//*/

}