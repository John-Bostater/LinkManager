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
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableRow;
import javafx.scene.Node;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;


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
	  private Scene welcomePage, mainPage;

	//Create a New/Enter Name for a LinkFolder Page
	  private Scene newLinkFolderNamePage;


	//[TextAreas]
	  private TextArea linkFolderNameTxtBox;

	//[Files]
	  private File linkFolderFile;

	//Object for the LinkFolder
	//	(This object will be reassigned everytime the user loads or creates a new LinkFolder to Manage, make sure to garbage collect unused/old allocations)
	  private LinkFolder linkFolder;


	//Object for the Settings Page
	  //Code here...


	//SpreadSheet/TableView containing existing LinkFolder(s)
	  private TableView<Object[]> linkFolderSpreadSheet;


	//VBox that contains the Button Box
	  private VBox buttonBox, manageEditFolderBox;


	//Track the number of the latest linkFolder
	  private short lastLinkFolderNum = -1;

	//String containing the name of the LinkFolder the user has created or wanted to enter
	  private String linkFolderName = "";

	//String of the Dir for: LinkFolders
	  private String linkFolderDirString;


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


	  //[Set/Use the Stage for this Object]
		if(primeStage == null){ primeStage = primaryStage; }

	  //Create the LinkFolder Object if it does not already exist	
		if(linkFolder == null){ linkFolder = new LinkFolder(primeStage, this); }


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
			
	  	
	  //Action Event Handling  {Create New LinkFolder Scene}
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

			//Do NOT proceed if the file already exists (warn the user via the warningLabel Label Object)
			  if(Files.exists(Path.of(linkFolderPath))){ System.out.println("FILE ALREADY EXISTS"); return; }


			//Create the .txt with the name the user has entered
			  try{


				//Create the File using the name entered
				  File newLinkFolderTxt = new File( linkFolderPath );
				  newLinkFolderTxt.createNewFile();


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
				  if(linkFolder != null){  mainPage = null; manageEditFolderBox = null; linkFolder.OpenLinkFolder(linkFolderPath); }

				//Same as above but for error handling
				  else if(linkFolder == null){ linkFolder = new LinkFolder(primeStage, this);  mainPage = null; manageEditFolderBox = null; linkFolder.OpenLinkFolder(linkFolderPath); }

//[TEST!!]
				//Set the Mainpage to Bull
				  mainPage = null;

//[DEBUG!!]
//[DO we make it here??]
System.out.println("ARE WE MAKING IT HERE???");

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


//[TO DO!!]
//
//[Scene for Manage & Edit a LinkFolder]
//
//	OR??
//
//[VBox for Manage & Edit a LinkFolder]


//[NEW IDEA!!]
//
//When a user clicks "Manage & Edit LinkFolders" edit the current scene to have a TableView that displays all of the LinkFolder's names
//	Add an action event handler when a user double-clicks on a folder it will call the method:  OpenLinkFolder(linkFolderPath)	
//
//	We will create an HBox here that we can swap in & out with (mainPageDefaultButtonBox)
//		The HBox defined here will contain a TableView & two buttons, one to Open selected link & another to go back (loads back the: mainPageDefaultButtonBox)

	  //Define The Contents of the VBox for displaying and letting a user select LinkFolders to Open


	  //TableView/SpreadSheet of the LinkFolders and whether or a not a user would like to delete them
	  //	(double-clicking a LinkFolder's name will open it or single clicking and pressing the 'Open' button will too)
		linkFolderSpreadSheet = new TableView<>();

	  //Define the Columns of the linkFolderSpreadSheet (there will be two:  String: containing linkfoldername  RadioButton: to Remove/Delete all selected LinkFolders)
		TableColumn<Object[], String> tableColumn0 = new TableColumn<>("LinkFolder Name");
		TableColumn<Object[], RadioButton> tableColumn1 = new TableColumn<>("Delete");

	  //[LinkFolder Name Column]
		tableColumn0.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[0]));
		  //Set the CSS of the Column
			tableColumn0.getStyleClass().add("linksColumn0");

//[NEW!!]
	  //Populate the TableView/SpreadSheet with the name(s) of the Existing LinkFolder(s)
		linkFolderDirString = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\", System.getProperty("user.name"));	


	  //[Remove Column]
	  //  Remove the Link Via a RadioButton (the link & it's information will be save in case the user would like to)
		tableColumn1.setCellFactory(col -> new TableCell<Object[], RadioButton>() {

		  //Define a RadioButton so we can apply Action-Event Handling
			RadioButton removalRadioButton = new RadioButton();

		  //Set CSS & Action-Event Handling for the RadioButton
			{ 

			  //Apply CSS
				getStyleClass().add("buttonAlign"); 

			  //Action-Event Handling for button clicks
				removalRadioButton.setOnAction(e -> {

				  //[NEW IDEA TO TRY!!]
				  //	Remove Rows the instant they are selected? (could be annoying for missclicks)

				  //TEST!!
					//System.out.println("REMOVAL RADIO BUTTON INTERACTED: " + getIndex());

				  //Ternary Operation to switch values between True * false
				  //  All Rows Default to "false" when the page loads
					linkFolderSpreadSheet.getItems().get(getIndex())[1] = linkFolderSpreadSheet.getItems().get(getIndex())[1].equals("false") ? "true" : "false";


				  //TEST!!
					//System.out.println("REMOVAL RADIO BUTTON INTERACTED: " + getIndex() + "\nNew Value: " + linkFolderSpreadSheet.getItems().get(getIndex())[1] + "\n");

				});

			}


		  //Update the Radio Button when it is clicked functionality
			protected void updateItem(RadioButton item, boolean empty){ super.updateItem(item, empty); setGraphic(empty ? null : removalRadioButton); }

		});;
		  //Set the CSS of the Column0
			tableColumn1.getStyleClass().add("removeLinkColumn");


	  //Add/Link the Columns to the SpreadSheet so we can create rows with these items
		linkFolderSpreadSheet.getColumns().addAll( List.of(tableColumn0, tableColumn1) );


//[NEW!!]

	  //Define an Action-Event Handler for the selection of a row (we will fill the background color of only the first column)
	  //	Double-clicking a LinkFolder Row/Name will open said LinkFolder
		linkFolderSpreadSheet.setRowFactory(e -> {

		  //Define the TableRow 
			TableRow<Object[]> tableRow = new TableRow<>();


		  //Action-Event Handling
			tableRow.setOnMouseClicked(e0 -> {

			  //Set the Background color of the selected row to our "Highlight color-background" (will either be: blue or a dark gray to indicate selection)


			  //[DEBUG!!]:  Get the Index of the Row Clicked
				//System.out.println("LINKFOLDER LINK/ROW CLICKED!! " + tableRow.getIndex());


			  //Parse all of the Rows to update all unselected rows back to default
				for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

				  //Instance Handler for the updating of Column0 of every row back to unselected/transparent color
					if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: transparent;"); }

				}

//[TO DO!!]
//
//	Make "selectedRow" && "unselectedRow" a CSS Class  use:  getStyleClass().add("<type here>")

			  //Set the Highlight/Background color of only this Row when it is selected 
				tableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: lightgray;");

			  //ALWAYS KEEP THE SECOND COLUMN THE COLOR IT IS
				tableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: transparent;");


			  //If a double-click is detected, Open the Selected LinkFolder
				if(e0.getClickCount() == 2 && !tableRow.isEmpty()){ 

				  //Set Old Scenes & Box(s) to null
					mainPage = null; 
					manageEditFolderBox = null; 

				  //Create a new LinkFolder if necessary
				  //	Diagnostic
					if(linkFolder == null && primeStage != null){ linkFolder = new LinkFolder(primeStage, this); }

				  //Open the LinkFolder Selected
					linkFolder.OpenLinkFolder(linkFolderDirString + "\\" + tableRow.getItem()[0] + ".txt"); 

				}	


			//[DEBUG!!]
			  //DIAGNOSING ISSUES
				//if(linkFolder == null){ System.out.println("Link Folder is NULL"); }
				//if(primeStage == null){ System.out.println("Link Folder is NULL"); }


			});


		  //Return/Apply the TableRow we have defined
			return tableRow;

		});



	  //Set the CSS Class for the SpreadSheet & The Resize Policy
		linkFolderSpreadSheet.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
		  linkFolderSpreadSheet.getStyleClass().add("linkSpreadSheet");

	  //Get rid of default Row selection color
		linkFolderSpreadSheet.setSelectionModel(null);


//[LEFT OFF HERE!!]
//	Just need to make the PopulateLinkFolderSpreadSheet method clear any existing data/rows from the TableView<> IF THEY EXIST!! 
//		(this will effectively update items too!)


//[NEW!!]
	  //Call method for Populating/updating the LinkFolder SpreadSheet/TableView
		PopulateLinkFolderSpreadSheet();


	  //Call the method for creating a new manageEditFolderBox!!
		CreateNewManageEditFolderBox();


	  //[Connect the CSS to the Scenes we created]
		welcomePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
		newLinkFolderNamePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );

	}
  //------------------------------------------------------------------------------------------------------------------



  //Method(s) of the Portals Object/Class
  //------------------------------------------------------------------------------------------------------------------

//[NEW!!]
	//Create the VBox for the Manage Edit Folder selection
	//	Since we deallocate the VBox so often & call this method from two other locations
	  private void CreateNewManageEditFolderBox(){


		//Button to Open a Selected LinkFolder
		  Button openLinkFolderButton = new Button("Open");

		//Button to Delete all Selected LinkFolder(s)
		  Button deleteLinkFoldersButton = new Button("Delete Selected LinkFolder(s)");

		//Buttons to Go Back (loads buttonBox)
		  Button goBackButton = new Button("Exit");


		//[Action-Event Handling for Manage & Edit LinkFolder Buttons]
		//=========================================================================

		  //[Open LinkFolder]
			openLinkFolderButton.setOnAction(e -> {

			  //Description here
				//Code here..



				//[DEBUG!!]
				  System.out.println("Button Pressed 0");

			});


		  //[Delete all Selected LinkFolder(s)]
			deleteLinkFoldersButton.setOnAction(e-> {

			  //[DEBUG!!]
				System.out.println("Deleting Selected LinkFolders");

			  //[Return Check]
				if(linkFolderSpreadSheet.getItems().isEmpty()){ return; }

			  //Parse all of the Rows and identify the ones that have been marked for deletion
			  	for(Object[] parsedRow : linkFolderSpreadSheet.getItems()){


//[LEFT OFF HERE!!]


				  //LinkFolder is marked for deletion
					if(parsedRow[1] == "true"){


//[DEBUG!!]
System.out.println("Deleting a LinkFolder marked for Deletion");

					  //Delete the File via it's Path
						try{ Files.delete(Path.of(String.format(linkFolderDirString + parsedRow[0] + ".txt"))); }

					  //Catch File Errors
						catch(Exception e1){ System.out.println("Trying to delete a LinkFolder file that DNE"); }

					//[TO DO!!]
					//	Create a Generalized method for doing such? (just sets all rows/content to null & rereads from the /LinkFolders Directory??)
					//		i.e. how we populated the rows in the first place

					}

				}


				//Delete existing data from the TableView	(as we are going to repopulate with updated data)
				  linkFolderSpreadSheet.getItems().clear();

				//Update the contents of the TableView
				  PopulateLinkFolderSpreadSheet();

			  });


		  //[Go Back/Exit]
			goBackButton.setOnAction(e-> { mainPage.setRoot(buttonBox); });

		//=========================================================================

			
		//HBox to Align Buttons
		  HBox smallButtonBox = new HBox(10, openLinkFolderButton, deleteLinkFoldersButton);
			//Set the CSS
			  smallButtonBox.getStyleClass().add("buttonAlign");

		//[VBox for Manage & Edit a LinkFolder]
		  manageEditFolderBox = new VBox(10, linkFolderSpreadSheet, smallButtonBox, goBackButton);
		  manageEditFolderBox.getStyleClass().add("buttonAlign");

	  }

	//Populate/Update the LinkFolderSpreadSheet
	  private void PopulateLinkFolderSpreadSheet(){

		//Save the names/create new Rows for all LinkFolders parsed (excluding .txt)
		  try{

			//Gather all the files @ /LinkFolder
			  File[] listOfLinkFolders = new File(linkFolderDirString).listFiles();


			//Parse all of the LinkFolders/Files
			  for(File parsedFile : listOfLinkFolders){

				//Continue if the parsed file is a .txt
				//  Split the name @ .txt & use to gather the name w/o .txt via index 0
				  if(parsedFile.getName().contains(".txt")){ linkFolderSpreadSheet.getItems().add(new String[]{parsedFile.getName().split(".txt")[0], "false"}); }


				//[DEBUG!!]: name of the file W/O extension (i.e. .txt)
				  /*System.out.println("First Name: " + parsedFile.getName().split(".txt")[0]);*/
			  }

		  }

		//Catch Errors with File IO
		  catch(Exception e){ System.out.println("!Error with Sourcing .txt files within /LinkFolders " + e); }
			
	  }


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


		  //[Manage or Edit an existing LinkFolder]
			manageLinkFoldersBtn.setOnAction(e -> {

			  //Create the manageEditFolder Scene
				if(manageEditFolderBox == null){ linkFolderSpreadSheet.getItems().clear(); PopulateLinkFolderSpreadSheet(); CreateNewManageEditFolderBox(); }

			  //Swap the buttonBox for the selectFolderToOpenBox
				mainPage.setRoot(manageEditFolderBox);

			});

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
			buttonBox = new VBox(20, mainHeaderLbl, createLinkFolderBtn, manageLinkFoldersBtn, moreInfoBtn, settingsBtn, goBack);
			  //Align the vbox elements to be in the center
				buttonBox.setAlignment(Pos.CENTER);
				
		  //Set Scene & it's dimensions
			mainPage = new Scene(buttonBox, 1024, 768);
			mainPage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
		//============================================================================


		//Set the Scene & display it
		  primeStage.setScene(mainPage);
		  primeStage.show();
	  }

	//------------------------------------------------------------------------------------------------------------------
//*/

}