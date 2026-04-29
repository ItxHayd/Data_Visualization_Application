package application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class CsvReader implements Reader {
	

	public DataSet read(File file) throws IOException,FileNotFoundException {
		
		DataSet data = new DataSet(file.getName(),"csv");
		
		String line;
		
		BufferedReader br = new BufferedReader(new FileReader(file));
		
		
		boolean firstRow = true;
		
        while((line = br.readLine()) != null) {
        	line = line.trim();
    
            
            String[] cellValues = line.split(",");
            
            if(firstRow) {
            	data.setcolumnNames(Arrays.asList(cellValues));
            	firstRow = false;
            }
            else {
            	data.addRow(Arrays.asList(cellValues));
            }
        }
		
		
		
		
		br.close();
		return data;
	}
}
