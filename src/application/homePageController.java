package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

public class homePageController {
	
	 
	@FXML
	private void handleCreate(ActionEvent event) throws IOException {

        Parent page = FXMLLoader.load(
            getClass().getResource("/application/components/CreatePage.fxml")
        );
        
        BorderPane mainPane = (BorderPane) ((Node) event.getSource()).getScene().lookup("#scenePane");

        // 3. Set the center
        mainPane.setCenter(page);

        System.out.println("Entered CreatePage");
    }
}