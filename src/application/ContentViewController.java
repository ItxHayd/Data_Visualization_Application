package application;

import java.util.Map;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

public class ContentViewController {
	@FXML
	private Parent root;
	
	@FXML
	private TableView<Map<String,String>> table;
	
	@SuppressWarnings("deprecation")
	@FXML
	public void initialize() {
	    // This forces the columns to stretch to fill the available width of the table
		table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}
	
	public void viewContent(DataSet dataset) {
		
		for (String colName : dataset.getColumnNames()) {

		    TableColumn<Map<String,String>, String> col = //<rowType, cellType>
		        new TableColumn<>(colName);

		    col.setCellValueFactory(cellData ->
		        new SimpleStringProperty(
		            cellData.getValue().get(colName)
		        )
		    );

		    table.getColumns().add(col);
		}
		
		table.setItems( FXCollections.observableArrayList(dataset.getRows()) );
	}
	
	
}
