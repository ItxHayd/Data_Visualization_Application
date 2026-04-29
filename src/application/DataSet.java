package application;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DataSet {
	private String title;
	
	private String fileType;
	
	private List<String> columnNames;
	
	private List<Map<String,String>> rows;
	
	
	DataSet(String title,String fileType){ //CONSTRUCTOR
		this.title = title;
		this.fileType = fileType;
		columnNames = new ArrayList<>();
		rows = new ArrayList<>();
		
	}
	
	//METHODS
	
	public void setcolumnNames(List<String> columnNames){
		this.columnNames = new ArrayList<>(columnNames);
	}
	
	public void addRow(List<String> values) {
	    
	    Map<String,String> row = new LinkedHashMap<>();

	    for(int i = 0; i < columnNames.size(); i++) {

	        String key = columnNames.get(i); //get column name 

	        String value = ""; 

	        if(i < values.size()){
	        	value = values.get(i); // get cell value from current row and col
	        }

	        row.put(key, value);
	    }

	    rows.add(row);
	}
	
	public int getRowCount() {
	        return rows.size();
	}

	public int getColumnCount() {
	        return columnNames.size();
	}
	
	public List<String> getColumnNames() {
        return columnNames;
	}
	
	public List<Map<String, String>> getRows() {
        return rows;
	}
	    
	    
}
