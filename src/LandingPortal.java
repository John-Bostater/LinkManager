/*
[Author]: John Bostater

[Creation Date]: 7/4/26

[Description]:
	Welcome/Landing Page for new users.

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


public class LandingPortal {

	//This object contains: 
	//	[WelcomePage] 


	//[Stage & Page to Be Displayed]
	//----------------------------------------------

	  //Primary Stage 
		private Stage primeStage;
		
	  //Welcome Page (First Page/Scene of Program)
		private Scene welcomePage;
	//----------------------------------------------


	//Constructor of the Portals Object/Class
	//------------------------------------------------------------------------------------------------------------------
	  public LandingPortal(Stage primaryStage){


		//Welcome Page Scene          
		  //The 'Welcome Page' is the "Portal to the Portals", so to speak.
          //i.e.  We will navigate to the other portals from here {Patient, Nurse Doctor}
        
		  //Header(s)/Label(s): 
	      //==========================================================================================================================
	        Label header0 = new Label("Welcome");
	        //header0.setStyle("-fx-font-size: 55px; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-family: 'Times New Roman';");
	        header0.getStyleClass().add("helloWorld");
	         

	        Label header1 = new Label("Select Login");
	        header1.setStyle("-fx-font-size: 32px; -fx-text-fill: white; -fx-font-family: 'Times New Roman';");
	      //==========================================================================================================================
	        
	         
	      //Navigation buttons for Main Page:
	      //=============================================================================================
	        //Create buttons for navigating TO the portals {Patient, Nurse, Doctor} & exiting the program
	          Button staffLogin = new Button("HELLO");
	          Button exitProg = new Button("Exit");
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

           	//Vertical Box
           	  VBox buttonsSection = new VBox(20, staffLogin, exitProg);
            
            //Set the dimensions of the Buttons
	          //[Width x Height]
           	    staffLogin.setPrefSize(100, 50);  
           	    staffLogin.setMaxSize(100, 50);
           	    staffLogin.setMinSize(100, 50);
           	  //[Width x Height]
				exitProg.setPrefSize(80, 45);  
				exitProg.setMaxSize(80, 45);
				exitProg.setMinSize(80, 45);          
		          
              //Set text Size within buttons
				staffLogin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Times New Roman';");
				exitProg.setStyle("-fx-font-size: 24px; -fx-font-family: 'Times New Roman';");
              
              //Set padding
              	buttonsSection.setAlignment(Pos.CENTER);
              	buttonsSection.setPadding(new Insets(10, 0, 10, 0));
                    
            //Set up the main layout of the GUI 
			  VBox mainLayout = new VBox(20, header0, header1, buttonsSection);
			  mainLayout.setPadding(new Insets(10));
	        //Set all of the relevant Labels, Photos, and Buttons into center alignment
	      	  mainLayout.setAlignment(Pos.CENTER);
			//Set the background color of the Welcome page to a dark gray
//			  mainLayout.setStyle("-fx-background-color: #3A3A3A;");
	      //=============================================================================================================  
	              
	         
	      //Action Event Handling  {Welcome Page}
	      //================================================================================================================
		        
			//Load the scene for the 
	          staffLogin.setOnAction(e -> { helloWorldPageLoad(); });        
		        
		        
	        //End the program (More of a debug thing but why not keep it)
	          exitProg.setOnAction(e -> {

				//Clear the Welcome Page Object/Scene
	        	  welcomePage = null;
	        	  primeStage.close();	        	 
	          });
		
	        //Create the welcomePage Scene	//[4x3] aspect ratio
	          welcomePage = new Scene(mainLayout, 1024, 768);

//*
			welcomePage.getStylesheets().add(
				getClass().getResource("Styles.css").toExternalForm()
			);
//*/

System.out.println(getClass());
System.out.println(getClass().getResourceAsStream("/Styles.css"));

	      //================================================================================================================

	        
	  	
		//[Set the Stage Variable]
		//----------------------------
			primeStage = primaryStage;
		//----------------------------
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


	  //{Page Load}: Hello World Example
	  	private void helloWorldPageLoad(){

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
		  //=====================================================================


		  //Action-Event Handling
		  //======================================================================================
	
			//Go Back (Set all of the global variables to 'null' and go back)
			  goBack.setOnAction(e -> {
				//Run the main page again
				  loadWelcomePage();
			  });
		  //======================================================================================


		  //Scene & Alignments
		  //============================================================================

			//[VBox for ordering buttons, text, etc.]
			  VBox buttonBox = new VBox(20, header0, goBack);
			  	//Align the vbox elements to be in the middle???
				  buttonBox.setAlignment(Pos.CENTER);
			  	//Set the Background color of the page
				  buttonBox.setStyle("-fx-background-color: #3A3A3A;");

			//Scene for the 
			  Scene staffPage = new Scene(buttonBox, 1024, 768);
		  //============================================================================


		  //Set the Scene & display it
			primeStage.setScene(staffPage);
			primeStage.show();
		}

}