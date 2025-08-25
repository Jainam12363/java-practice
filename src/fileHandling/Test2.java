package fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Test2 {
	
	public void fileHandle() throws IOException{
		FileWriter fh=new FileWriter("D:\\cjc\\file3.txt",true);
		fh.write("\nThis is my content");
		fh.close(); //this is close the scope of object of file class
		System.out.println("Data added succesfully");
		
		File f=new File("D:\\cjc\\file3.txt");
		Scanner sc=new Scanner(f);
		if(f.exists() && f.canRead()){
			while(sc.hasNextLine()){
				String line= sc.nextLine();
				System.out.println(line);
			}
		}
		
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Test2 t=new Test2();
		t.fileHandle();
	}

}
