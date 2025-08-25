package ExceptionHandling;

import java.io.IOException;

public class TestFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileHandlingException fh=new FileHandlingException();
		try{
			fh.writeFileData();
		}
		catch(IOException e){
			e.printStackTrace();
		}
	}

}
