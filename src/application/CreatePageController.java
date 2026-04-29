package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.event.ActionEvent;
//import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
public class CreatePageController {

    @FXML
    private VBox csvInput, xlsInput;
    
    @FXML
    private AnchorPane UploadPane;
    
    @FXML
    private Parent root;
    
    @FXML
    private Scene scene;
    

    DropShadow shadow = new DropShadow();

    @FXML
    public void initialize() {

        applyHover(csvInput);
        applyHover(xlsInput);
    }

    @SuppressWarnings("unused")
	private void applyHover(VBox box) {

        box.setOnMouseEntered(e -> {
            box.setStyle("-fx-border-color: black; -fx-border-radius: 4px; -fx-border-width: 2px; -fx-background-color: #80aaff;");
            box.setEffect(shadow);
        });

        box.setOnMouseExited(e -> {
            box.setStyle("-fx-border-color: black; -fx-border-radius: 4px; -fx-border-width: 2px; -fx-background-color: transparent;");
            box.setEffect(null);
        });
    }

    @FXML
    void UploadCsv(MouseEvent event) throws FileNotFoundException, IOException {
    	FileChooser fileChooser = new FileChooser();
    	
        fileChooser.setTitle("Select File");

        // Optional: restrict file types
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")      
        );

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        
        File selectedFile = fileChooser.showOpenDialog(stage);
        
        try {
        	
	        if(selectedFile != null) {
	            System.out.println("Selected: " + selectedFile.getAbsolutePath());
	            CsvReader reader = new CsvReader();
	            DataSet ds =  reader.read(selectedFile);
	            
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/components/ContentViewPage.fxml"));
	            root = loader.load(); // load the root node of viewPage
	            
	            BorderPane scenePane =
	            	    (BorderPane)((Node) event.getSource())
	            	        .getScene()
	            	        .getRoot(); // loading our main pane
	                
	            scenePane.setCenter(root);
	            
	            
	            ContentViewController contentViewController = loader.getController();
	            contentViewController.viewContent(ds);    // using another controller's functions
	            
	            System.out.println(ds.getColumnNames());
	            System.out.println(ds.getRows()); 
	            
	        } 
        }catch(FileNotFoundException f) {
        	System.out.println("No file selected/found");
        	System.out.println(f);
        }
    }

    @FXML
    void UploadXls() {
        System.out.println("Upload XLS Clicked");
    }
}
