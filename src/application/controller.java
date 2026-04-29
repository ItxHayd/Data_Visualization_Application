package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import java.io.IOException;
import javafx.application.Platform;
import javafx.event.ActionEvent;

public class controller {

    @FXML
    private BorderPane scenePane;
    
    @FXML
    public void initialize() throws IOException {

        Parent homePage = FXMLLoader.load(
            getClass().getResource("/application/components/homePage.fxml")
        );

        scenePane.setCenter(homePage);
    }
    
    @FXML
    private void handleHome(ActionEvent event) throws IOException {

        Parent page = FXMLLoader.load(
            getClass().getResource("/application/components/homePage.fxml")
        );

        scenePane.setCenter(page);

       
    }
    
    @FXML
    private void handleCreate(ActionEvent event) throws IOException {

        Parent page = FXMLLoader.load(
            getClass().getResource("/application/components/CreatePage.fxml")
        );

        scenePane.setCenter(page);

        
    }
    

    @FXML
    private void handleUser() {
        
    }

    @FXML
    private void handleExit(ActionEvent event) {
    	
    	Alert alert = new Alert (AlertType.CONFIRMATION);
     	alert.setTitle("Logout");
     	alert.setContentText("Are You Sure You Want to Logout?");
     	
    	if(alert.showAndWait().get() == ButtonType.OK) {
    		
    		System.out.println("You successfully logged out!");
    		Platform.exit();
        }
    }
}