package application;

import java.io.File;

public interface Reader {
	DataSet read(File file) throws Exception;
}
