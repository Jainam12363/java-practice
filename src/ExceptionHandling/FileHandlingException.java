package ExceptionHandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingException {
	public void writeFileData() throws IOException{
		FileWriter fw=new FileWriter("D:\\cjc\\fileException.txt");
		fw.write("This is new line");
		fw.close();
	}
}
