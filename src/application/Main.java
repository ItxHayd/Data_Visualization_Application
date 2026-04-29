package application;
	
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;



public class Main extends Application {
	@SuppressWarnings("unused")
	@Override
	public void start(Stage stage) {
		try {

			 Parent root = FXMLLoader.load(getClass().getResource("/application/components/SideBar.fxml"));

		        Scene scene = new Scene(root, 800, 500);
		        stage.setScene(scene);
		        stage.setTitle("Data Visualization App");
		        stage.show();
		        
		        //stage.setOnCloseRequest(event->exit());
		        
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
//	private void exit() {
//    	
//    	Alert alert = new Alert (AlertType.CONFIRMATION);
//     	alert.setTitle("Quit?");
//     	alert.setContentText("Are You Sure You Want to Exit?");
//     	
//    	if(alert.showAndWait().get() == ButtonType.OK) {
//    		
//    		System.out.println("You successfully logged out!");
//    		Platform.exit();
//        }
//    }
	
	public static void main(String[] args) {
		launch(args);
	}
}
