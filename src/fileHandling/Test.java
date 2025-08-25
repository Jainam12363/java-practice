package fileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Test {

	public void createFile() throws IOException{   //this is necessary to create a file else it will show exception
		
		File file= new File("D:\\cjc\\fileHandling.txt"); //here in the bracket "location of the file to be created"
		if(file.exists()){
			System.out.println("File already created");
		}
		else{
			boolean isCreated = file.createNewFile();  //if file is not already present then it will create a file
		
			if(isCreated){
				System.out.println(file.getName()+" File created succesfully...!");
			}
			else{
				System.out.println("Something went wrong");
			}
		}
		
		//file methods:
		
		boolean canRead= file.canRead(); //it will show whether a file is readable or not
		System.out.println(canRead);
		
		boolean canWrite = file.canWrite(); //it will show whether we can write in a file or not
		System.out.println(canWrite);
		
		String absoluteFile = file.getAbsolutePath(); //it will return a string value i.e. absolute path of the file
		System.out.println(absoluteFile);
		
		String name = file.getName(); //will return name of the file
		System.out.println(name);
		
	}
	
	
	//to delete a file
	public void deleteFile(){
		File file= new File("D:\\cjc\\fileHandling.txt");
		
		if(file.exists()){
			boolean isDelete = file.delete();  // to delete a file
			if(isDelete){
				System.out.println(file.getName()+" File deleted successfully");
			}
			else{
				System.out.println("Something went wrong");
			}
		}
	}
	
	
	
	// 30/09/2025
	
	//to write data in a file
	public void writeData() throws IOException {
		FileWriter fh = new FileWriter("D:\\cjc\\file2.txt", true);  //this is a class to write in a file
//		fh.write("this is first line\nthis is second line\nthis is third line\nthis is fourth line");  //.write() is a method to write in a file	
		fh.write("\nthis is 5th");  //the 'true' keyword will avoid overriding of data and will allow to add new data to file
		fh.close(); //this is close the scope of object of file class
		System.out.println("Data added succesfully");
	}
	
	
	//to read data from a file
	public void readData() throws FileNotFoundException{
		File f=new File("D:\\cjc\\file2.txt");
		Scanner sc=new Scanner(f); //file class takes help of scanner class to read data from file
		
		if(f.exists() && f.canRead()){
			while(sc.hasNextLine()){   //hasNextLine() is method of scanner class. it checks whether there is data on the particular line or not
				String line = sc.nextLine();
				System.out.println(line);
			}
		}
	}
	
	public static void main(String[] args) throws IOException{
		Test t=new Test();
//		t.createFile();
//		t.deleteFile();
//		t.writeData();
		t.readData();
	}

}
