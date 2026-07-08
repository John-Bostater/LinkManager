/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:
	Display a list of the user's saved: LinkFolders
		Allow users to either open a single link, remove it, or set a date/time that it will go off

	The LinkFolders will have a dropdown button which will allow a user to see all of their saved links
		-	a user can use checkboxes on these links should they like to select certain links to be opened, also have a button to open a link individually


[Save Data & JSON files in]: C:\Users\<userName>\AppData\Local\LinkManager\LinkFolders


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


public class MainPage{


	//[Stage & Page to Be Displayed]
	//----------------------------------------------

	  //Primary Stage 
		private Stage primeStage;
		
	  //Welcome Page (First Page/Scene of Program)
		private Scene welcomePage;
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

		//Create buttons for navigating TO the portals {Patient, Nurse, Doctor} & exiting the program
			Button continueButton = new Button("Continue");
			Button tutorialButton = new Button("Tutorial");
			Button exitButton = new Button("Exit");
		//=============================================================================================
		
               
          //Load Logo onto Main Page:
          //=============================================================================================
			/*

            //Load the image
           	  Image logoImg = new Image(getClass().getResourceAsStream("azMedical.png"));
	           
           	//Create an ImageView to display the image
           	  ImageView imageView = new ImageView(logoImg);
	           
           	//Adjust the size of the ImageView
           	  imageView.setFitWidth(500);
           	  imageView.setFitHeight(500);
           	  imageView.setPreserveRatio(true);
	           
           	//Add the image into a StackPane ("Picture Frame")
           	  StackPane azMedLogo = new StackPane();
           	  azMedLogo.getChildren().add(imageView);
			
			//*/
          //=============================================================================================  
			
          
          //Vertically align the elements 
	      //=============================================================================================================  

           	//Vertical Box to align headers & buttons
           	  VBox buttonsSection = new VBox(20, continueButton, exitButton);
    

			//[Set text within Buttons]
			  continueButton.getStyleClass().add("continueButton");
			  exitButton.getStyleClass().add("exitButton");
			
			//Set Padding & Alignment
			  buttonsSection.setAlignment(Pos.CENTER);
			  buttonsSection.setPadding(new Insets(10, 0, 10, 0));
                    
            //Set up the main layout of the GUI 
			  VBox mainLayout = new VBox(20, header0, header1, buttonsSection);
			  mainLayout.setPadding(new Insets(10));
	        //Set all of the relevant Labels, Photos, and Buttons into center alignment
	      	  mainLayout.setAlignment(Pos.CENTER);

	      //=============================================================================================================  
	              
	         
	      //Action Event Handling  {Welcome Page}
	      //================================================================================================================
		        
			//Load the scene for the LinkFolder Manager
	          continueButton.setOnAction(e -> {

				//Place Holder, we will load the scene from the object we created
				  loadLinkFolderManager(); 


				/*[Example of loading a new scene from an object]
				//	We will do that for from [here] to [ManageFolders] & from [ManageFolders] to [LinkFolder]


				//Load Nurse Portal Object/Class to display / use the portal
				  doctorView = new DoctorPortal(primeStage, welcomePage);

				//Call upon the object method for displaying/using the main page for the Doctor
				  doctorView.displayPortal();

				//*/

			  }); 
		        
		        
	        //End the program (More of a debug thing but why not keep it)
	          exitButton.setOnAction(e -> {

				//Clear the Welcome Page Object/Scene
	        	  welcomePage = null;
	        	  primeStage.close();	        	 
	          });
		
	        //Create the welcomePage Scene	//[4x3] aspect ratio
	          welcomePage = new Scene(mainLayout, 1024, 768);

	      //================================================================================================================

		
		//[Connect the CSS to the Scene]
		  welcomePage.getStylesheets().add( getClass().getResource("Styles.css").toExternalForm() );
	        

		//[Set/Use the Stage for this Object]
		  primeStage = primaryStage;
	  }
	//------------------------------------------------------------------------------------------------------------------



	//Method(s) of the Portals Object/Class
	//------------------------------------------------------------------------------------------------------------------

	  //Starts the Program at the Welcome Page
	    public void loadWelcomePage() {
		
		  //Set the Scene of the Stage & Display it
			primeStage.setScene(welcomePage);
			primeStage.show();
		}


//[EXAMPLE OF A PAGE LOAD]
///*
	  //{Page Load}: Load the FolderManager page (user can open a 'LinkFolder', create a new one, or delete any previous ones)
	  	private void loadLinkFolderManager(){

		  //Buttons && Labels
		  //============================================================================================
			//Label
			  Label header0 = new Label("Select User");
				//Set the Font of the Label
		          header0.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: white");

		
			//Go Back	[Main Page]
			  Button goBack = new Button("Go Back");
				//Set the dimensions of the Buttons
		        //[Width x Height]
			  	  goBack.setPrefSize(125, 40);  
		  		  goBack.setMinSize(125, 40);
		  		  goBack.setMaxSize(125, 40);
	            //Set the Font of the Button's text
		          goBack.setStyle("-fx-font-size: 24px; -fx-font-family: 'Times New Roman';");
		  //============================================================================================


		  //Action-Event Handling
		  //======================================================================================
	

			//Go Back (Set all of the global variables to 'null' and go back)
			  goBack.setOnAction(e -> {

				//Load the Welcome Page
				  loadWelcomePage();
			  });
		  //======================================================================================


		  //Scene & Alignments
		  //============================================================================

			//[VBox for ordering buttons, text, etc.]
			  VBox buttonBox = new VBox(20, header0, goBack);
			  	//Align the vbox elements to be in the center
				  buttonBox.setAlignment(Pos.CENTER);
			  	
			//Set Scene & it's dimensions
			  Scene staffPage = new Scene(buttonBox, 1024, 768);
		  //============================================================================


		  //Set the Scene & display it
			primeStage.setScene(staffPage);
			primeStage.show();
		}
//*/

}