/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:
	Display a list of the user's saved: LinkFolders
		Allow users to either open a single link, remove it, or set a date/time that it will go off

	The LinkFolders will have a dropdown button which will allow a user to see all of their saved links
		-	a user can use checkboxes on these links should they like to select certain links to be opened, also have a button to open a link individually

[Note(s)]:
 - Buttons to Open a new LinkFolder & Undo a Deletion are not able to be reached via the keyboard (since they are binded to  [Ctrl + S | Z] )

[Save Data & Txt files in]: C:\Users\<userName>\AppData\Local\LinkManager\LinkFolders

[Links are opened via an Exe]:
	WindowlessRun.exe 	(this takes args which specify which links to open & from which folder)


[NOTES]:

 - [Limit of 10 LinkFolders is set]
		Fix this limit by only showing linkFolders 10 at a time (load first 10, then next 10 once the user exceeds rowSelectedToOpen > 9 
		if there were 20 LinkFolders total, then when the user goes back show the first 10 linkfolders
		think of there being 'Pages of linkFolders' per se, also allow a user to navigate these 'pages' via arrow buttons


[TO DO]:

 - Allow the user to uninstall the entire program/application from the App

 - Create a Runtime function that will check all existing linkfolders and ensure that their .txt file name matches the name written  @ line 0  of the .txt file
	If there are discrepencies a copy will be made of the file with the correct naming found @ line 0  & the file with the incorrect naming will be deleted

 - Add dynamic window scaling support to the program (do an  if-else branch when creating scenes? (helps us define 1024,768) we will NOT define this if the user either has the fullscreen setting active or the )

 - Include footers for links to support pages (personal website on github, github account, venmo? stuff like that!!)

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


public class MainPage{

  //[Elements]
  //-------------------------------------------------------------------------------------------------------------

		//Primary Stage 
			private Stage primeStage;
			
		//Welcome Page (First Page/Scene of Program)
			private Scene welcomePage, mainPage;

		//Create a New/Enter Name for a new LinkFolder
			private Scene newLinkFolderPage;

		//[Label(s)]
			private Label changesAlertLabel, changesAlertLabel0;

		//[TextAreas]
			private TextArea linkFolderNameTxtBox;

		//[Files]
			private File linkFolderFile;

		//Object for the LinkFolder
		//	(This object will be reassigned everytime the user loads or creates a new LinkFolder to Manage, make sure to garbage collect unused/old allocations)
			private LinkFolder linkFolder;

		//[HBox]: Button box for program functionality
			private HBox functionBox, smallButtonBox;


		//SpreadSheet/TableView containing existing LinkFolder(s)
			private TableView<Object[]> linkFolderSpreadSheet;


		//VBox that contains the Button Box
			private VBox buttonBox, manageEditFolderBox;


		//Track the number of the latest linkFolder
			private short lastLinkFolderNum = -1;

		//String containing the name of the LinkFolder the user has created or wanted to enter
			private String linkFolderName = "";

		//String of the Dir for: LinkFolders
			private String linkFolderDirString, backupFolderDirString;


		//Track the row the user has selected to open
			private short rowSelectedToOpen = -1;


		//[Booleans]

		//	Flag to prevent a double paste event
			private boolean doublePaste = false;


		//[Stack<String>] keep track of the names of "deleted" linkFolders so we can incrementally (undo) them.
			private Stack<String> deletedLinkFoldersStack;


//[MORE THAN 10 LINKFOLDER MAX]

//[TO DO!!]
//	Implement the following below (if you can)

/*
		//Collect all of the LinkFolder(s) names (used in Pages)
			private ArrayList<String> linkFolderNames;

		//Count the number of pages  (increment when:  rowSelectedToOpen % 10 == 0  )
			private short numberOfPages = 0;
//*/


		//[Settings Object]
			private Settings settingsObject;

		//[Tutorials Object]
			private Tutorials tutorialsObject;

  //-------------------------------------------------------------------------------------------------------------


  //Constructor of the Portals Object/Class
  //------------------------------------------------------------------------------------------------------------------
		public MainPage(Stage primaryStage){


			//[Welcome Page Scene Creation]        
			//The 'Welcome Page' is the "Portal to the Portals", so to speak.
			//i.e.  We will navigate to the other portals from here {Patient, Nurse Doctor}

			//[DEBUG!!]
				System.out.println("MainPage Constructor Called");


			//[Set/Use the Stage for this Object]
				if(primeStage == null){ primeStage = primaryStage; }

			//Create the Settings Object if it is null
			//	We will need to keep this objec allocated at all times since we use it to pull data on the user's settings for certain functions
				if(settingsObject == null){ settingsObject = new Settings(primeStage, this); }


			//[Labels]
			//==========================================================================================================================

				//Welcome Label
					Label header0 = new Label("Welcome"); 
						header0.getStyleClass().add("welcomeHeader");
				
				//Sub-message
					Label header1 = new Label("How would you like to proceed?");
						header1.getStyleClass().add("subHeader");

			//==========================================================================================================================

			
			//[Buttons]
			//=============================================================================================
		
				//3 pathways of navigation
					Button continueBtn = new Button("Continue");
						continueBtn.getStyleClass().add("continueButton");
					Button tutorialBtn = new Button("Tutorials");
						tutorialBtn.getStyleClass().add("regularButton");
					Button exitBtn = new Button("Exit");
						exitBtn.getStyleClass().add("exitButton");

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

				//Handling for when the primary stage closes
					primeStage.setOnHidden(event -> {

						//Call Close the windows for (Settings) & (Tutorials)
							if(tutorialsObject != null){ tutorialsObject.CloseTutorialsWindow(); System.out.println("Closing Windows"); }
								if(settingsObject != null){settingsObject.CloseSettingsWindow(); System.out.println("Closing Windows"); }


						//Collect the path to the  PausedLinks  String
							String pausedLinksDirString = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\PausedLinks.txt", System.getProperty("user.name"));


						//(Parse Backup-LinkFolders (if it exists) and remove any Deleted LinkFolder(s) links from:  PausedLinks.txt
							if(Files.exists(Path.of(backupFolderDirString)) && Files.exists(Path.of(pausedLinksDirString))){


								//Collect the name of each Deleted LinkFolder Dir and use it to remove links from:  PausedLinks.txt  (if any exist)
									try{

										//Collect all the lines of the  PausedLinks  file
											String[] pausedLinksLines = Files.readAllLines(Path.of(pausedLinksDirString)).toArray(new String[0]);

										//Gather all the Deleted LinkFolders
											File[] listOfDeletedLinkFolders = new File(backupFolderDirString).listFiles();


										//Parse all of the LinkFolders/Files
											for(File parsedFile : listOfDeletedLinkFolders){


												//ArrayList containing the editedStrings  (this will be converted to a String Array and update:  pausedLinksLines  )
													//	The ArrayList will do this via   pausedLinksLines = updatedLinesPausedLinks.toArray(new String[0]);
													ArrayList<String> updatedLinesPausedLinks = new ArrayList<>();


												//Continue if the parsed file is a .txt
												//  Split the name @ .txt & use to gather the name w/o .txt via index 0
													if(parsedFile.getName().contains(".txt")){

														//Open:  PausedLinks.txt  collect strings into  ArrayList<String>  skip over/DONT collect  links/strings  with the  parsedFile's  name
															String deletedLinkFolderName = parsedFile.getName().split(".txt")[0];


														//Parse over all the lines of  PausedLinks.txt, collect all lines that do NOT contain the string 'deletedLinkFolderName' to  updatedLinesPausedLinks
														//	this is found at:  parsedLine.split("\t")[2]
															for(String parsedLine : pausedLinksLines){


																//If the Paused Link does NOT contain: deletedLinkFolderName  collect
																	if(!parsedLine.split("\t")[2].equals(deletedLinkFolderName)){ updatedLinesPausedLinks.add(parsedLine); }

																//Else, omitt the line parsed (contains PAUSED Link from Delted LinkFolder	)

															}


														//Lines have been collected, updated  [pausedLinksLines]  with the  [updatedLinesPausedLinks]
														//	This way we can loop again with the updated data to remove anymore deleted/removed LinkFolder's Links
															pausedLinksLines = updatedLinesPausedLinks.toArray(new String[0]);

													}

												//Else, do nothing

											}


										//Rewrite the  Text back into PausedLinks.txt
										//  PausedLinks.txt  will either be modified or unchanged depending on if any Paused Links have been removed or not
											Files.writeString(Path.of(pausedLinksDirString), String.join("\n", pausedLinksLines));

										//[DEBUG!!]
											System.out.println("\nPausedLinks.txt has been either [Modified] or [Unchanged]");

									}

								//Catch Errors with File IO
									catch(Exception e){ System.out.println("!Error Sourcing Backup-LinkFolders to remove links of: " + e); }						

							}

						//Delete the Backup LinkFolders (a user has exited/ended the program)
							DeleteBackupLinkFolders();

					});

				//Load the scene for the LinkFolder Manager
					continueBtn.setOnAction(e -> { LoadMainPage(); }); 
				

//[IMPLEMENT A USER SETTINGS CHECK HERE]
//	Have a settings check to see if the user would like to keep the mainpage(s) window open  (i.e. letting the user decide if they would like  primeStage.close() to fire or not)
//		This way the user would be able to follow along with the tutorial 

				//Load the Tutorials Window				
					tutorialBtn.setOnAction(e -> { if(tutorialsObject != null){ return; } tutorialsObject = new Tutorials(primaryStage, this, settingsObject); primeStage.close(); tutorialsObject.DisplayTutorialsWindow(); } );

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
					welcomePage.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


			//Action-Event Handling for the Welcome Page Scene
			//-----------------------------------------------------------------------------------------------------------------------------------
		
				//[Key-Handling]
					welcomePage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

						//[Escape Key]: Return the user back to the main scene
							if(keyPressed.getCode() == KeyCode.ESCAPE || keyPressed.getCode() == KeyCode.Q){ primeStage.close(); }

					});

			//-----------------------------------------------------------------------------------------------------------------------------------


			//Create the 'Enter name for New LinkFolder' Scene/Page (below this line)
			//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++


			//Count all of the LinkFolders the user has created previously (helps with default naming)

			//Folder we want to access
				linkFolderFile = new File( String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders", System.getProperty("user.name")) );
				
			//Get the number of LinkFolders in the Directory
				lastLinkFolderNum = (short)linkFolderFile.listFiles().length;
			

			//[Labels]
			//=================================================================

				//Instruction/Main Header Label
					header0 = new Label("Enter the Name of the New LinkFolder"); 
					//Set the CSS for the Label
						header0.getStyleClass().add("newLinkFolderHeader");

				//Changes Alert Label
					changesAlertLabel0 = new Label("");
						changesAlertLabel0.getStyleClass().add("changesAlertLabel");

			//=================================================================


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
						acceptTxtBtn.getStyleClass().add("continueButton");
					Button declineTxtBtn = new Button("Cancel");
						declineTxtBtn.getStyleClass().add("cancelButton");
	
			//=============================================================================================

		
			//Vertically align the elements 
			//=============================================================================================================  

				//VBox to align Buttons
					VBox buttonAlign = new VBox(20, acceptTxtBtn, declineTxtBtn);
						//Set the Positioning, etc.
							buttonAlign.setAlignment(Pos.CENTER);


				//Vertical Box to align Headers & Buttons
					buttonsSection = new VBox(20, linkFolderNameTxtBox, buttonAlign);


				//Set Padding & Alignment
					buttonsSection.setAlignment(Pos.CENTER);
					buttonsSection.setPadding(new Insets(10, 0, 10, 0));
				
				//Set up the main layout of the GUI 
					mainLayout = new VBox(20, header0, changesAlertLabel0, buttonsSection);
						//Set all of the relevant Labels, Photos, and Buttons into center alignment
							mainLayout.setPadding(new Insets(10));
							mainLayout.setAlignment(Pos.CENTER);

			//=============================================================================================================  
				
				
			//Action Event Handling  {Create New LinkFolder Scene}
			//================================================================================================================

				//Clear the TextArea when the user interacts with it initially
				//	If the TextArea contains the default text, clear it
					linkFolderNameTxtBox.setOnMouseClicked(e -> { if(linkFolderNameTxtBox.getText().contains("LinkFolder" + lastLinkFolderNum)){ linkFolderNameTxtBox.clear(); } });

				//Focus Handler for the LinkFolderName Box (selecting a link willl )
					linkFolderNameTxtBox.focusedProperty().addListener((observedState, wasFocused, isFocused) -> {

						//Select all text when focused
							if(isFocused){ linkFolderNameTxtBox.selectAll(); }

					});


				//[Key-Blocking]
					linkFolderNameTxtBox.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

//[TO DO!!]
//	Just submit if the user presses enter? or maybe make this a user setting

					//[ENTER]
						if(keyPressed.getCode() == KeyCode.ENTER){ keyPressed.consume(); if( !(linkFolderNameTxtBox.getText().isEmpty()) ){ acceptTxtBtn.requestFocus(); } }

					//Else, do nothing

					});


				//Accept the Name that the user has submitted for a new creating a new LinkFolder
					acceptTxtBtn.setOnAction(e -> {

						//Return Check if the user enters/tries to submit empty text
							if(linkFolderNameTxtBox.getText().isEmpty()){ changesAlertLabel0.setText("Error, Empty Text Box"); return; }

						//[10 LinkFolder Max Limit Check]
						//	User has exceeded Maximum # of LinkFolders (10 Max)
							else if(linkFolderFile.listFiles().length >= 10){ changesAlertLabel0.setText("Maximum Amount of LinkFolders met (10)"); return; }


						//Collect the name of the folder that the user has created (in case they don't use the normal naming conventions)
							linkFolderName = linkFolderNameTxtBox.getText();

						//Save the path to the Txt the user wants to view
							String linkFolderPath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linkFolderName);

						//Do NOT proceed if the file already exists (warn the user via the warningLabel Label Object)
						//	REApply default naming & Increment default LinkFolder naming +1
							if(Files.exists(Path.of(linkFolderPath))){ linkFolderNameTxtBox.setText( String.format("LinkFolder%s", lastLinkFolderNum++) ); return; }
							

						//Create the .txt with the name the user has entered
							try{

								//Create the File using the name entered
									File newLinkFolderTxt = new File( linkFolderPath );
									newLinkFolderTxt.createNewFile();


								//Write the name of the LinkFolder into the New LinkFolder File
								//	This will be the first line of the .txt
									Files.writeString(Path.of(linkFolderPath), linkFolderName + "\n");
									

//[TEST WRITE!!]
//	REMOVE FOR FINAL VERSION (or implement a Settings Check??)

								//Append some strings containing links to the file to mimic links
									Files.writeString(Path.of(linkFolderPath), "https://www.youtube.com\tTue/Wed\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
									Files.writeString(Path.of(linkFolderPath), "https://www.google.com\tEveryday\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);


								//Increment the counter for the number of files
									lastLinkFolderNum++;


								//Call the LinkFolder method for loading the information relevant to the "LinkFolder" the user is going to open
								//	This method will also display the linkFolder we are going to open
									if(linkFolder != null){ DeleteManageEditFolderBox(); linkFolder.OpenLinkFolder(linkFolderPath); }

								//Same as above but for error handling
									else if(linkFolder == null){ System.out.println("Creating New LinkFolder!!"); linkFolder = new LinkFolder(primeStage, this, settingsObject); DeleteManageEditFolderBox(); linkFolder.OpenLinkFolder(linkFolderPath); }


								//Clear the SpreadSheet
									linkFolderSpreadSheet.getItems().clear();

								//Refresh the SpreadSheet
									linkFolderSpreadSheet.refresh();

								//Repopulate the SpreadSheet (since a new LinkFolder has been created)
									PopulateLinkFolderSpreadSheet();

								//Repopulate the SpreadSheet (since a new LinkFolder has been created)
									HighlightSpreadSheetRow();

							}

						//Catch Errors with IO
							catch(IOException ioError){ changesAlertLabel.setText("LinkFolder File Data Corrupted"); }

					}); 
					
					
				//Decline the New LinkFolder creation (go back to the MainPage)
					declineTxtBtn.setOnAction(e -> { LoadMainPage(); });
		
			//================================================================================================================
		

			//Create the Scene
				newLinkFolderPage = new Scene(mainLayout, 1024, 768);
					newLinkFolderPage.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


			//Action-Event Handling for the Scene when creating/naming a New LinkFolder
			//-----------------------------------------------------------------------------------------------------------------------------------
		
				//[Key-Handling]
					newLinkFolderPage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

					//[Escape Key]: Return the user back to the main scene
						if(keyPressed.getCode() == KeyCode.ESCAPE){ declineTxtBtn.fire(); }

					});

			//-----------------------------------------------------------------------------------------------------------------------------------


			//Define The Contents of the VBox for displaying and letting a user select LinkFolders to Open (below this line)
			//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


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

			//Populate the TableView/SpreadSheet with the name(s) of the Existing LinkFolder(s)
			//  Create a String of the Path for doing such
				linkFolderDirString = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\", System.getProperty("user.name"));	

			//String pointing to the Backup-LinkFolder(s) Directory (used later, but just creating it now)
				backupFolderDirString = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\Backup-LinkFolders\\", System.getProperty("user.name"));	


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

						//Ternary Operation to switch values between True * false
						//  All Rows Default to "false" when the page loads
							linkFolderSpreadSheet.getItems().get(getIndex())[1] = linkFolderSpreadSheet.getItems().get(getIndex())[1].equals("false") ? "true" : "false";


						//String containing the row's button data
							String rowRadioButtonData = (String)linkFolderSpreadSheet.getItems().get(getIndex())[1];


						//Parse all of the Rows to update all unselected rows back to default
							for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

								//Instance Handler for the updating of Column0 of every row back to unselected/transparent color
									if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  

									//Highlight this row if "true", set back to default coloring/transparent if set to "false"
										if(rowRadioButtonData.equals("true") && parsedTableRow.getIndex() == getIndex()){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;"); }

									//Else, set back to Transparent
										else if(rowRadioButtonData.equals("false") && parsedTableRow.getIndex() == getIndex()){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: transparent;"); }

								}

							}

					});

					//Set the Focus Traversability off
						removalRadioButton.setFocusTraversable(false);

				}


				//Update the Radio Button when it is clicked functionality
					protected void updateItem(RadioButton item, boolean empty){ super.updateItem(item, empty); setGraphic(empty ? null : removalRadioButton); }

			});;
				//Set the CSS of the Column0
					tableColumn1.getStyleClass().add("removeLinkColumn");


			//Add/Link the Columns to the SpreadSheet so we can create rows with these items
				linkFolderSpreadSheet.getColumns().addAll( List.of(tableColumn0, tableColumn1) );


			//Define an Action-Event Handler for the selection of a row (we will fill the background color of only the first column)
			//	Double-clicking a LinkFolder Row/Name will open said LinkFolder
				linkFolderSpreadSheet.setRowFactory(e -> {

					//Define the TableRow 
						TableRow<Object[]> tableRow = new TableRow<>();


					//Action-Event Handling: User clicks upon/selects a row
						tableRow.setOnMouseClicked(e0 -> {

							//Save the row # that the user has selected (should they like to open the LinkFolder via the button "Open")
								rowSelectedToOpen = (short)tableRow.getIndex();


							//Parse all of the Rows to update all unselected rows back to default coloring
								for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){


									//Instance Handler for the updating of Column0 of every row back to unselected/transparent color
										if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){ 

											//Row Data as an Object
												Object[] rowData = (Object[])parsedTableRow.getItem();


											//Instead or return 'continue' onto the next instance
												if(rowData == null || rowData[1] == null){ continue; }


											//Highlight this row if "true", set back to default coloring/transparent if set to "false"
												if( ((String)rowData[1]).equals("true") ){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;"); }

											//Else, set back to Transparent
												else if( ((String)rowData[1]).equals("false") ){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: transparent;"); }

										}

								}


							//[Only Highlight for Non empty rows]
								if(tableRow.isEmpty()){ return; }


							//Set the Highlight/Background color only when this Row is selected 
								tableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor()));

							//ALWAYS KEEP THE SECOND COLUMN THE COLOR IT IS, set the radio buttons selection to false
								tableRow.getChildrenUnmodifiable().get(1).setStyle("-fx-background-color: transparent;");


//[IMPLEMENT A USER SETTINGS CHECK HERE]

							//Selecting a Row as if to Open or Duplicate will set the Removal button to FALSE if it is actived/set for removal
							//	Make this an optional setting if it causes issues or just doesn't feel right to the user
							//------------------------------------------------------------------------------------------------------------------------------------

								//Access the Row's Second Column/TableCell containing the Removal RadioButton
									TableCell<?, ?> rowsTableCell = (TableCell<?, ?>)tableRow.getChildrenUnmodifiable().get(1);

								//Gather the RadioButton
									RadioButton rowRadioButton = (RadioButton)rowsTableCell.getGraphic();

								//Continue if the row's RadioButton is not null
									if(rowRadioButton != null){ 

										//Set the Selection back to false/off
											rowRadioButton.setSelected(false); 

										//Collect the Object for the Column containing the RadioButtons 'String Flag'
											Object[] rowData = tableRow.getItem();

										//If the RowData is NOT null, set the String Data false
											rowData[1] = "false";

									}

							//-----------------------------------------------------------------------------------------------------------------------------------	-


							//If a double-click is detected, Open the Selected LinkFolder
								if(e0.getClickCount() == 2 && !tableRow.isEmpty()){ 

									//Create a new LinkFolder if necessary
									//	Diagnostic
										if(linkFolder == null && primeStage != null){ System.out.println("Creating New LinkFolder!!!"); linkFolder = new LinkFolder(primeStage, this, settingsObject); }


									//Corrupt File Catch
									//	Open the LinkFolder Selected
										try{ linkFolder.OpenLinkFolder(linkFolderDirString + tableRow.getItem()[0] + ".txt"); linkFolderSpreadSheet.refresh(); }

									//Error Catch
										catch(Exception error0){ changesAlertLabel.setText( String.format("Cannot Open, Corrupt File Contents: %s.txt", tableRow.getItem()[0]) ); return; }

									//Set the pages to null (LinkFolder successfully opened)
										DeleteManageEditFolderBox();


//[IMPLEMENT A USER SETTINGS CHECK HERE]
									//Delete backup LinkFolders
										//DeleteBackupLinkFolders();

								}

						});


					//Return/Apply the TableRow we have defined
						return tableRow;

				});


			//Set the CSS Class for the SpreadSheet & The Resize Policy
				linkFolderSpreadSheet.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
					linkFolderSpreadSheet.getStyleClass().add("linkSpreadSheet0");

			//Get rid of default Row selection color
				linkFolderSpreadSheet.setSelectionModel(null);


			//Call method for Populating/updating the LinkFolder SpreadSheet/TableView
				PopulateLinkFolderSpreadSheet();

			//Call the method for creating a new manageEditFolderBox!!
				CreateNewManageEditFolderBox();


			//[Connect the CSS to the Scenes we created]
				welcomePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
				newLinkFolderPage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );

		}

  //------------------------------------------------------------------------------------------------------------------


  //Method(s) of the Portals Object/Class
  //------------------------------------------------------------------------------------------------------------------

		//Create the Main Page
			public void CreateMainPage(){

				//Return case
					if(mainPage != null){ return; }


				//[Labels]
				//============================================================================================

					//[Main Header Label]
						Label mainHeaderLbl = new Label("Link Manager");
					//Set the Font of the Label
							mainHeaderLbl.getStyleClass().add("welcomeHeader");

				//============================================================================================


				//[Buttons]
				//============================================================================================

					//[Button for Creating a new Link Folder]
						Button createLinkFolderBtn = new Button("Create a new Link Folder");
							createLinkFolderBtn.getStyleClass().add("regularButton");

					//[Button For Directing to Link Folder Manager Page]
						Button manageLinkFoldersBtn = new Button("Manage & edit Link Folder(s)");
							manageLinkFoldersBtn.getStyleClass().add("regularButton");

					//[Button For More Tutorials/More Information]
						Button tutorialBtn0 = new Button("Tutorials");
							tutorialBtn0.getStyleClass().add("regularButton");

//[TO DO!!]
//	Put a button here to display information & links to myself & my work! '
//		(or maybe do a link/Label @ the bottom of the page that will display such	)


					//[Button for Settings]
						//	Always start program on a certain page, dark/light mode, stuff like that
						Button settingsBtn = new Button("Settings");
							settingsBtn.getStyleClass().add("regularButton");

					//[Button to go Back to Main Page]
						Button closeBtn = new Button("Close");
							closeBtn.getStyleClass().add("exitButton1");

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
								primeStage.setScene(newLinkFolderPage);

						});


					//[Manage or Edit an existing LinkFolder]
						manageLinkFoldersBtn.setOnAction(e -> {

							//Create the manageEditFolder Scene
								DeleteManageEditFolderBox();

							//Clear the SpreadSheet (do this everytime to ensure up-to date)
								linkFolderSpreadSheet.getItems().clear();

							//Populate & Recreate/Refresh the page
								PopulateLinkFolderSpreadSheet();
								CreateNewManageEditFolderBox();

							//Swap the buttonBox for the selectFolderToOpenBox
								mainPage.setRoot(manageEditFolderBox);

						});


//[IMPLEMENT A USER SETTINGS CHECK HERE]
//	Have a settings check to see if the user would like to keep the mainpage(s) window open  (i.e. letting the user decide if they would like  primeStage.close() to fire or not)
//		This way the user would be able to follow along with the tutorial 

					//[Tutorials]
						tutorialBtn0.setOnAction(e -> { if(tutorialsObject != null){ return; }  tutorialsObject = new Tutorials(primeStage, this, settingsObject); primeStage.close(); tutorialsObject.DisplayTutorialsWindow(); });


					//[Settings]
						settingsBtn.setOnAction(e -> { if(settingsObject != null){ settingsObject.DisplaySettingsWindow(); } });


					//Go Back (Set all of the global Objects to 'null' and go back)
						closeBtn.setOnAction(e -> { primeStage.close(); });

				//======================================================================================


				//[Update Relevant Data]
				//===========================================================================
				
					//Update the new DefaultLink Folder TextArea
						lastLinkFolderNum = (short)linkFolderFile.listFiles().length;
							linkFolderNameTxtBox.setText("LinkFolder" + lastLinkFolderNum); 

				//===========================================================================


				//[Scene & Alignments]
				//============================================================================

					//[VBox for ordering buttons, text, etc.]
						buttonBox = new VBox(20, mainHeaderLbl, createLinkFolderBtn, manageLinkFoldersBtn, tutorialBtn0, settingsBtn, closeBtn);
							//Align the vbox elements to be in the center
								buttonBox.setAlignment(Pos.CENTER);

					//Set Scene & it's dimensions
						mainPage = new Scene(buttonBox, 1024, 768);
							mainPage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
                mainPage.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );

				//============================================================================


				//[Action-Event Handling for the MainPage Scene & PrimeStage]
				//==============================================================================================================================
					//Can listen for keys entered by the user (any item, button, textArea, etc. being selected doesn't disrupt the key listener)

					//[Main Page/Scene Key Handling]
						mainPage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressed -> {

							//[Increment & Decrement] the value: rowSelected do NOT exceed or go under a certain bounds

							//[Ctrl + Q]: Close the Entire Program
								if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Q){ primeStage.close(); }

							//[Ctrl + M]: Mark the Selected row for Deletion
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.M && rowSelectedToOpen != -1){

									//Track the rows parsed
										short rowIndex = 0;

									//Parse all of the Rows to update all unselected rows back to default
										for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

											//Instance Handler for the updating of Column0 of every row back to unselected/transparent color
												if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  


													//Identify the row we want to mark for Deletion
														if(rowIndex < linkFolderSpreadSheet.getItems().size() && rowIndex == rowSelectedToOpen){

															//Access the TableCell in the desired row and column
																TableCell<?, ?> removalCell = (TableCell<?, ?>) parsedTableRow.getChildrenUnmodifiable().get(1);

															//Access the TextArea inside the TableCell
																RadioButton removalRadioButton = (RadioButton)removalCell.getGraphic();


															//String containing the row's button data
																linkFolderSpreadSheet.getItems().get(rowIndex)[1] = linkFolderSpreadSheet.getItems().get(rowIndex)[1].equals("false") ? "true" : "false";

															//Turn on the button's graphic based on it's updated/new value
																removalRadioButton.setSelected(linkFolderSpreadSheet.getItems().get(rowIndex)[1].equals("true") ? true : false);

														}

													//Increment the counter
														rowIndex++; 
												}

										}

									//Highlight all rows again
										HighlightSpreadSheetRow();

								}

							//Move the user to the Page for 
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.A){

									//Return if the Page is not already being shown
										if(primeStage.getScene() == newLinkFolderPage){ return; }

									//Else, load the Scene
										primeStage.setScene(newLinkFolderPage);

								}

							//[Ctrl + X]: Delete the Marked Rows
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.X && rowSelectedToOpen != -1){ ((Button)functionBox.getChildren().get(0)).fire(); }

							//[Ctrl + D]: Duplicate the Selected LinkFolder/Row
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.D && rowSelectedToOpen != -1){ ((Button)functionBox.getChildren().get(1)).fire(); }

							//[Ctrl + Z]: Undo Button
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.Z && rowSelectedToOpen != -1){ ((Button)smallButtonBox.getChildren().get(1)).fire(); }

							//[Ctrl + R]: Refreshes the SpreadSheet
								else if(keyPressed.isControlDown() && keyPressed.getCode() == KeyCode.R){ ((Button)functionBox.getChildren().get(2)).fire(); }


							//[Up Arrow Key]
								else if(mainPage.getRoot() == manageEditFolderBox && keyPressed.getCode() == KeyCode.UP){

									//Increment the selected row
										if(rowSelectedToOpen > 0){ rowSelectedToOpen--; }

									//Else if, the row has not been set yet, default to 0
										else if(rowSelectedToOpen == -1){ rowSelectedToOpen = 0; }

									//Else, set back to 0 (there is overflow)
										else{ rowSelectedToOpen = (short)(linkFolderSpreadSheet.getItems().size()-1); }

									//Unfocus buttons if any in focus
										if(ButtonInFocus()){ mainPage.getRoot().requestFocus(); }


									//Call the method for higlighting the row accordingly
										HighlightSpreadSheetRow();

								}

							//[Down Arrow Key]
								else if(mainPage.getRoot() == manageEditFolderBox && keyPressed.getCode() == KeyCode.DOWN){

									//Increment the selected row
										if(rowSelectedToOpen+1 < (short)linkFolderSpreadSheet.getItems().size()){ rowSelectedToOpen++; }

									//Else, set back to 0 (there is overflow)
										else{ rowSelectedToOpen = 0; }


									//Call the method for higlighting the row accordingly
										HighlightSpreadSheetRow();
								}

							//[Enter Key]
								else if(mainPage.getRoot() == manageEditFolderBox && keyPressed.getCode() == KeyCode.ENTER && rowSelectedToOpen != -1 && !ButtonInFocus()){

									//Create a new LinkFolder if necessary
									//	Diagnostic
										if(linkFolder == null && primeStage != null){ System.out.println("Creating New LinkFolder!!!!"); linkFolder = new LinkFolder(primeStage, this, settingsObject); }

									//Use the saved number to open the LinkFolder via it's Row index in the LinkFolderSpreadsheet
										try{ linkFolder.OpenLinkFolder(linkFolderDirString + linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0] + ".txt"); linkFolderSpreadSheet.refresh(); }

									//Catch File Errors
										catch(Exception error0){ changesAlertLabel.setText( String.format("Cannot open, Corrupt File Contents: %s.txt", (String)linkFolderSpreadSheet.getItems().get(0)[0]) ); return; }

									//Set the pages to null (LinkFolder successfully opened)
										DeleteManageEditFolderBox();

								}

//[TO DO!!]
//	Make it so the LinkFolderSpreadSheet refreshes & set's all rows back to "false" while also setting  rowSelectedToOpen back to -1
//	  DO this for the  [Escape Key]  else-if  branches below!! (because all of the user's selections before they left the page will be there when they get back)

							//[Escape Key]: Manage & Edit LinkFolder SpreadSheet Displayed
							//	Set the root back to the Main Button Box (if we're in  [Manage & Edit LinkFolders] page/scene)
								else if(mainPage.getRoot() == manageEditFolderBox && keyPressed.getCode() == KeyCode.ESCAPE){

									//Focus back to button if a row is selected but no buttons are
										if(rowSelectedToOpen != -1 && !ButtonInFocus()){

											//Set focus back to buttons
												((Button)((HBox) manageEditFolderBox.getChildren().get(2)).getChildren().get(0)).requestFocus();

										}

									//A user has a row selected (unselect all rows & set focus back to buttons)
										else if(rowSelectedToOpen != -1 && ButtonInFocus()){

											//Set the row select back to -1
												rowSelectedToOpen = -1;

											//Clear the SpreadSheet
												linkFolderSpreadSheet.getItems().clear();

											//Refresh the SpreadSheet
												linkFolderSpreadSheet.refresh();

											//Repopulate the SpreadSheet
												PopulateLinkFolderSpreadSheet();

										}

									//Else, a button is Selected leave the page
										else{ linkFolderSpreadSheet.refresh(); mainPage.setRoot(buttonBox); }

								}

							//[Escape Key]: MainPage Displayed
								else if(mainPage.getRoot() == buttonBox && keyPressed.getCode() == KeyCode.ESCAPE){ closeBtn.fire(); }

							//Else, do nothing

						});


				//==============================================================================================================================

	  	}


		//Create the VBox for the Manage Edit Folder selection
		//	Since we deallocate the VBox so often & call this method from two other locations
			private void CreateNewManageEditFolderBox(){

				//Return case
					if(manageEditFolderBox != null){ return; }

				//[Instantiation]
					if(deletedLinkFoldersStack == null){ deletedLinkFoldersStack = new Stack<>(); }


				//[Buttons]
				//=================================================================

					//Button to Open a Selected LinkFolder
						Button openLinkFolderButton = new Button("Open");
							openLinkFolderButton.getStyleClass().add("continueButton0");

					//Button to Delete all Selected LinkFolder(s)
						Button deleteLinkFoldersButton = new Button("Delete Marked LinkFolder(s)");
							deleteLinkFoldersButton.getStyleClass().add("regularButton1");

					//Button to Duplicate LinkFolder(s) 
						Button duplicateLinkFolderButton = new Button("Duplicate Selected LinkFolder");
							duplicateLinkFolderButton.getStyleClass().add("regularButton1");

					//Button to Unselect all Selected folders (either for removal (red color) or just selected (gray color))
						Button unselectAllRowsButton = new Button("Unselect All Rows");
							unselectAllRowsButton.getStyleClass().add("regularButton1");
	
					//Button to Undo any Deletions the user has made
						Button undoDeletionButton = new Button("Undo");
							undoDeletionButton.getStyleClass().add("regularButton0");
	
					//Buttons to Go Back (loads buttonBox)
						Button goBackButton = new Button("Exit");
							goBackButton.getStyleClass().add("exitButton0");

				//=================================================================


				//[Labels]
				//=================================================================

					//Welcome Label
						Label welcomeLabel = new Label("Manage & Open LinkFolders");
							welcomeLabel.getStyleClass().add("welcomeHeader");

					//Alert-Label
						changesAlertLabel = new Label("");
							changesAlertLabel.getStyleClass().add("changesAlertLabel");

				//=================================================================


				//[Action-Event Handling for Manage & Edit LinkFolder Buttons]
				//=========================================================================

					//[Open LinkFolder]
						openLinkFolderButton.setOnAction(e -> {

							//Return Case: the linkFolder is empty or a selection hasn't been made
								if(linkFolderSpreadSheet.getItems().isEmpty() || rowSelectedToOpen == -1){ return; }			


							//Create a new LinkFolder if necessary
							//	Diagnostic
								if(linkFolder == null && primeStage != null){ System.out.println("Creating New LinkFolder!!!!!"); linkFolder = new LinkFolder(primeStage, this, settingsObject); }

							//Use the saved number to open the LinkFolder via it's Row index in the LinkFolderSpreadsheet
								try{ linkFolder.OpenLinkFolder(linkFolderDirString + linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0] + ".txt"); linkFolderSpreadSheet.refresh(); }

							//Catch File Errors
								catch(Exception error0){ changesAlertLabel.setText( String.format("Cannot open, Corrupt File Contents: %s.txt", (String)linkFolderSpreadSheet.getItems().get(0)[0]) ); return; }

							//Set the pages to null (LinkFolder successfully opened)
								DeleteManageEditFolderBox();

						});


					//[Delete all Selected LinkFolder(s)]
						deleteLinkFoldersButton.setOnAction(e-> {

							//[DEBUG!!]
								//System.out.println("Deleting Selected LinkFolders");

							//[Return Check]
								if(linkFolderSpreadSheet.getItems().isEmpty()){ return; }


							//[Keep track of the # of rows marked for deletion]
								short numRowsForDeletion = 0;

							//Parse all of the Rows and identify the ones that have been marked for deletion
								for(Object[] parsedRow : linkFolderSpreadSheet.getItems()){


									//LinkFolder is marked for deletion
										if(parsedRow[1] == "true"){


										//[Move the File to the Backup/Deletion Dir]
											try{ 

											//Count the row
												numRowsForDeletion++;

											//Create the Back-Up directory if it does not already exist
												if(!Files.exists(Path.of(backupFolderDirString))){ Files.createDirectory(Path.of(backupFolderDirString)); }
										

											//Try & remove the name from the Stack if it already exists (does nothing if it DNE)
												deletedLinkFoldersStack.remove( (String)parsedRow[0] );

											//Save the path of the File we have moved (@ it's new/backup location) so we can move it back when necessary
												deletedLinkFoldersStack.push( (String)parsedRow[0] );


											//Move the File to the backup directory
												Files.move( Path.of(linkFolderDirString + parsedRow[0] + ".txt"), Path.of(backupFolderDirString, parsedRow[0] + ".txt"), StandardCopyOption.REPLACE_EXISTING ); 

											//Check if the LinkFolder has a Shortcut reference (delete/move it if so)
											
											//String holding reference to the desktop shortcut (if it exists)
												String desktopShortcutPath = String.format("C:\\Users\\%s\\OneDrive\\Desktop\\%s.lnk", System.getProperty("user.name"), parsedRow[0]);

											//Check if the LinkFolder exists, move it if so
												if(Files.exists(Path.of(desktopShortcutPath))){ Files.move( Path.of(desktopShortcutPath), Path.of(backupFolderDirString, parsedRow[0] + ".lnk"), StandardCopyOption.REPLACE_EXISTING ); }


											//Path to the LinkFolder's LinkName(s) file
												String linkNamesFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\%s-LinkNames.txt", System.getProperty("user.name"), parsedRow[0]);

											//Check if the [LinkNames.txt] for the LinkFolder exists! ('delete'/move it if so)
												if(Files.exists(Path.of(linkNamesFilePath))){ Files.move( Path.of(linkNamesFilePath), Path.of(backupFolderDirString, parsedRow[0] + "-LinkNames.txt"), StandardCopyOption.REPLACE_EXISTING ); }

										}

										//Catch File Errors
											catch(Exception e1){ System.out.println("Trying to delete a LinkFolder file that DNE"); }

									}

								}


							//[Second-Return Check]
								if(numRowsForDeletion == 0){ return; }


							//Set the SpreadSheet
								SetSpreadSheet();


							//Inform the user of the update (if the text is not already full)
								if(changesAlertLabel.getText().isEmpty()){

									//Set a 2-second timer to display a notification to the user about this				
										PauseTransition shortTextDisplay = new PauseTransition(Duration.seconds(2));

									//Set the temp-notification
										changesAlertLabel.setText("LinkFolder has been Deleted");

									//Will execute when timer is up (clear notification)
										shortTextDisplay.setOnFinished(event -> { changesAlertLabel.setText(""); });

									//Activate
										shortTextDisplay.play();

								}

						});


					//[Duplicate the Selected Folder]
						duplicateLinkFolderButton.setOnAction(e -> {


//[10 LinkFolder Max Limit Check]

								//Enforce the limit
								//	Limit of 10 LinkFolders Reached  (may get rid of this later)
									if(linkFolderFile.listFiles().length >= 10){ changesAlertLabel.setText("*Limit of 10 LinkFolders Reached"); return; }


								//Return if there is no folder selected (use rowSelectedToOpen)
									if(rowSelectedToOpen == -1){ System.out.println("No LinkFolder Selected to Duplicate"); return; }


								//String to the path of the LinkFolder File we want to duplicate
									String pathToLinkFolder = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s.txt", System.getProperty("user.name"), linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]);
									String pathToCopyLinkFolder = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\LinkFolders\\%s-copy.txt", System.getProperty("user.name"), linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0]);


								//Make a copy of the LinkFolder (if the 'copy' version doesn't already exist)
									try{ 

										//Create a copy of the file & apply the naming
											Files.copy(Path.of(pathToLinkFolder), Path.of(pathToCopyLinkFolder)); 

										//Access the copied file & update it's first line to the new title/naming
											String[] linesOfCopyFile = Files.readAllLines(Path.of(pathToCopyLinkFolder)).toArray(new String[0]);

										//Edit the first line
											linesOfCopyFile[0] = linkFolderSpreadSheet.getItems().get(rowSelectedToOpen)[0] + "-copy";

										//Update the file
											Files.writeString(Path.of(pathToCopyLinkFolder), String.join("\n", linesOfCopyFile));

									}

								//Catch Exceptions
									catch(Exception fileError){ System.out.println("File Duplication Error: " + fileError); }


								//Set the SpreadSheet
									SetSpreadSheet();

						});


					//[Unselect All Rows]
						unselectAllRowsButton.setOnAction(e -> {

							//Track the rows parsed
								short rowIndex = 0;


							//Parse all of the Rows to update all unselected rows back to default
								for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){

									//Instance Handler for the updating of Column0 of every row back to unselected/transparent color
										if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){  

											//String containing the row's button data
												linkFolderSpreadSheet.getItems().get(rowIndex)[1] = "false";

											//Increment the counter
												if(rowIndex+1 < linkFolderSpreadSheet.getItems().size()){ rowIndex++; }

										}

								}

							//Refresh the visual of the SpreadSheet back to default (removes all higlighting)
								linkFolderSpreadSheet.refresh();

							//Set the row Selected to open back to -1 (none selected)
								rowSelectedToOpen = -1;

						});


					//[Undo Deleted Folders]
						undoDeletionButton.setOnAction(e -> {

							//[Return check]  No LinkFolder's have been deleted  or the LinkFolder we are to bring back DNE
								if(deletedLinkFoldersStack.size() == 0 || !Files.exists(Path.of(backupFolderDirString + deletedLinkFoldersStack.peek() + ".txt")) )
									{ System.out.println("No Deleted LinkFolder(s) to Bring Back! [Undo]"); return; }


							//[File-Moving attempt]  moving the  'Deleted LinkFolder'  from  BACKUP  to  LinkFolders
								try{

									//Gather the name by popping the stack
										String linkFolderName = deletedLinkFoldersStack.pop();


									//Pop the Deleted LinkFolder(s) one-by-one from the stack containing Deleted/Moved LinkFolder path(s)
									//	Peek the Name the first time, then pop to both read & remove
										Files.move( Path.of(backupFolderDirString + linkFolderName + ".txt"), Path.of(linkFolderDirString + linkFolderName + ".txt"), StandardCopyOption.REPLACE_EXISTING );


									//Check if the LinkFolder has a Shortcut reference (delete/move it if so)
								
									//String holding reference to the desktop shortcut (if it exists)
										String destFolder = String.format("C:\\Users\\%s\\OneDrive\\Desktop\\%s.lnk", System.getProperty("user.name"), linkFolderName);

									//Check if the LinkFolder exists, move it if so
										if(Files.exists(Path.of(backupFolderDirString, linkFolderName + ".lnk"))){ Files.move( Path.of(backupFolderDirString, linkFolderName + ".lnk"), Path.of(destFolder), StandardCopyOption.REPLACE_EXISTING ); }


									//Path to the LinkFolder's LinkName(s) file
										String linkNamesFilePath = String.format("C:\\Users\\%s\\AppData\\Local\\LinkManager\\data\\%s-LinkNames.txt", System.getProperty("user.name"), linkFolderName);

									//Check if the [LinkNames.txt] for the LinkFolder exists! ('delete'/move it if so)
										if(Files.exists(Path.of(backupFolderDirString, linkFolderName + "-LinkNames.txt"))){ Files.move( Path.of(backupFolderDirString, linkFolderName + "-LinkNames.txt"), Path.of(linkNamesFilePath), StandardCopyOption.REPLACE_EXISTING ); }

								}

							//[Catch Errors]
								catch(Exception undoError){ System.out.println("Error trying to restore a deleted LinkFolder: " + undoError); return; }


							//Set the SpreadSheet
								SetSpreadSheet();

						});


					//[Go Back/Exit]
						goBackButton.setOnAction(e-> { linkFolderSpreadSheet.refresh(); changesAlertLabel.setText(""); mainPage.setRoot(buttonBox); });

				//=========================================================================


				//HBox to Align Buttons
					smallButtonBox = new HBox(10, openLinkFolderButton, undoDeletionButton);
					//Set the CSS
						smallButtonBox.getStyleClass().add("buttonAlign");

				//Box to align functionality
					functionBox = new HBox(10, deleteLinkFoldersButton, duplicateLinkFolderButton, unselectAllRowsButton);
					//Set the CSS
						functionBox.getStyleClass().add("buttonAlign");

				//[VBox for Manage & Edit a LinkFolder]
					manageEditFolderBox = new VBox(15, welcomeLabel, changesAlertLabel, functionBox, linkFolderSpreadSheet, smallButtonBox, goBackButton);
						manageEditFolderBox.getStyleClass().add("buttonAlign");
							manageEditFolderBox.setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );

			}


	//Method for deleting the manageEditFolderBox
		private void DeleteManageEditFolderBox(){

			//Set the items related to the box to null
				smallButtonBox = null;
				functionBox = null;
				manageEditFolderBox = null;

		}



//[MORE THAN 10 LINKFOLDER MAX]

//[TO DO!!]
//	Only Populate the rows 10 @ a time? (save all names to an array?)
//
//	Proceed with saving the LinkFolder names below to   linkFolderName.add(<parsedFile.getName().split(".txt")[0]>)
//
//	Then use this ArrayList to populate the spreadsheet according to the  "Populate"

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

							}

					}

				//Catch Errors with File IO
					catch(Exception e){ System.out.println("!Error with Sourcing .txt files within /LinkFolders " + e); }
				
			}


		//Delete the LinkFolder Reference
			public void DeleteLinkFolder(){ linkFolder.ClearLinkFolder(); linkFolder = null; System.gc(); }


		//[Welcome Page Load]
			public void loadWelcomePage() {

				//Ensure the Background color is accurate
					welcomePage.getRoot().setStyle( String.format("-fx-background-color: %s", settingsObject.GetBackgroundColor()) );


				//Set the Scene of the Stage & Display it
					primeStage.setScene(welcomePage);

//[LEFT OFF HERE!!]

//[TO DO!!]
//  When a user presses the Maximize window button set the user's settings for 'Fullscreen' to  true  (do this under and action-event handler elsewhere)
//    Add the action event handler to primaryStage (or primeStage)'s  Maximize window button to write the new value to the user's setting
//			Have the inverse of this (i.e. a handler for the minimize window button, which will set the user's setting for FullScreen back to:  false)
//
//	Make sure the  setMaximized is NOT already set to true also! (this would cause it to NOT be fullScreen)
//		Only maximize the stage if:  settingsObject.getFullScreenValue()  returns:  true!!
//
//	Do this for all of the  [IMPLEMENT SETTINGS CHECK ...]  with:   primeStage.setMaximized(true)  below it


//[IMPLEMENT A USER SETTINGS CHECK HERE]

				//Check if the user's has the fullscreen flag activated, if so set the maximized window
					//primeStage.setMaximized(true);

				//Activate the PrimeStage (only need to do this once unless it is closed {i.e. Tutorials or Settings Window Activated})
					primeStage.show();

			}


		//[Main Page Load]
			public void LoadMainPage(){

				//Create the MainPage if it DNE
					if(mainPage == null){ CreateMainPage(); }

				//Set the Scene & display it
					primeStage.setScene(mainPage);

			}


		//Load [Manage & Edit]
			public void LoadManageEditLinkFolder(){

				//Create the main page if it DNE
					if(mainPage == null){ CreateMainPage(); }


				//Create the manageEditFolder Scene
					if(manageEditFolderBox == null){ CreateNewManageEditFolderBox(); }

				//Swap the buttonBox for the selectFolderToOpenBox
					mainPage.setRoot(manageEditFolderBox);


				//Set the Scene & display
					primeStage.setScene(mainPage);

			}


//[METHOD WE WILL DO A SETTINGS CHECK ON]

	  //Method that will delete the 'Backup of Deleted LinkFolders'
	  //  Will execute once the user either Exits  the [Manage & Edit LinkFolders]  Scene via [Exit] or Opening a [LinkFolder]: button & double-click
			private void DeleteBackupLinkFolders(){

				//[Return check]  See if the Directory DNE, return if it doesn't
					if(!Files.exists( Path.of(backupFolderDirString) )){ return; }

				//[DEBUG!!]
					System.out.println("\nDeleting Backup LinkFolders!");

				//Clear the Stack (If we haven't already)
					deletedLinkFoldersStack.clear();


				//Run Command for deleting the Backup-LinkFolders Dir 
					try{

						//Parse & Delete all files from the Directory before deleting the directory itself
							Process deletionProcess = new ProcessBuilder("cmd", "/c", "rmdir", "/s", "/q", backupFolderDirString).start();

					}

				//[Catch Errors]
					catch(Exception deletionError){ System.out.println("Backup Folder Deletion Error: " + deletionError); }

			}


	  //Method to Higlight the given row's LinkFolderSpreadSheet
			private void HighlightSpreadSheetRow(){

				//Functionality to 'Advance the page'
					//if(rowSelectedToOpen != 0 && rowSelectedToOpen != -1 && rowSelectedToOpen % 10 == 0){ System.out.println("Page Advancing"); linkFolderSpreadSheet.getItems().clear(); PopulateLinkFolderSpreadSheet(); }


				//Count the row iterations to higlight the correct one
					short rowCount = 0;

				//Parse all of the Rows to update all unselected rows back to default coloring
					for(Node parsedTableRowNode : linkFolderSpreadSheet.lookupAll(".table-row-cell")){


						//Instance Handler for the updating of Column0 of every row back to unselected/transparent color
							if(parsedTableRowNode instanceof TableRow<?> parsedTableRow){ 

								//Row Data as an Object
									Object[] rowData = (Object[])parsedTableRow.getItem();


								//Instead of return 'continue' onto the next instance
									if(rowData == null || rowData[1] == null){ continue; }


								//Highlight this row if "true", set back to default coloring/transparent if set to "false"
									if( ((String)rowData[1]).equals("true") && rowCount != rowSelectedToOpen ){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: #ffcccc;"); }

								//Else if, set back to Transparent
									else if( ((String)rowData[1]).equals("false") && rowCount != rowSelectedToOpen){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle("-fx-background-color: transparent;"); }

								//Else if the row selected matches the index, highlight accordingly
									else if(rowCount == rowSelectedToOpen){ parsedTableRow.getChildrenUnmodifiable().get(0).setStyle(String.format("-fx-background-color: %s;", settingsObject.GetSelectedRowHighlightColor())); } 

							}

						//Increment the # of rows parsed
							rowCount++;
					}

			}


	  //Get the focus status of the Functionality Buttons (Manage & Edit LinkFolders Page)
			private boolean ButtonInFocus(){

				//Return the status if a button any of the Buttons are Focused
					return (
							(((Button)((HBox) manageEditFolderBox.getChildren().get(2)).getChildren().get(0)).isFocused())
						||	(((Button)((HBox) manageEditFolderBox.getChildren().get(2)).getChildren().get(1)).isFocused())
						||	(((Button)((HBox) manageEditFolderBox.getChildren().get(2)).getChildren().get(2)).isFocused())
					);

			}


		//Delete the Tutorials Object (frees up RAM when not in use)
			public void DeleteTutorials(){ tutorialsObject = null; }


		//Method to Highlight the LinkFolderSpreadsheet
			public void SetSpreadSheet(){

				//Clear All Items
					linkFolderSpreadSheet.getItems().clear();
						linkFolderSpreadSheet.refresh();

				//Repopulate the SpreadSheet
					PopulateLinkFolderSpreadSheet();

				//Apply the CSS & layout (since we refreshed the page)
					linkFolderSpreadSheet.applyCss();
						linkFolderSpreadSheet.layout();


				//Highlight the Selected Row
					HighlightSpreadSheetRow();

			}


//[NEW!!]
		//Method to set the background color of the scenes
			public void SetBackgroundColor(String newBackgroundColor){

				//Set background color of the global Scenes
					welcomePage.getRoot().setStyle( String.format("-fx-background-color: %s", newBackgroundColor) );
						mainPage.getRoot().setStyle( String.format("-fx-background-color: %s", newBackgroundColor) );
							newLinkFolderPage.getRoot().setStyle( String.format("-fx-background-color: %s", newBackgroundColor) );

			}

	//------------------------------------------------------------------------------------------------------------------

}