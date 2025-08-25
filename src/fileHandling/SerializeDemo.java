package fileHandling;
import java.io.*;

//here Serializable is an interface. 
//It is a marker interface- meaning it has no methods
//but it signals the JVM: “Hey JVM, it’s okay to save (serialize) objects of this class!”
//the interface is like giving permission to Java to convert this object into bytes

class Student implements Serializable{
	String name;
	int age;
	public Student(String name, int age){
		this.name=name;
		this.age=age;
	}
}

public class SerializeDemo {

	public static void main(String[] args) throws Exception {
		
		Student s1=new Student("Jainam",22);
		
		//serialize(Writing object to file)
		ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:\\cjc\\student.ser"));
		oos.writeObject(s1);
		oos.close();
		
		//Deserialization (Reading object from file)
		ObjectInputStream ois=new ObjectInputStream(new FileInputStream("D:\\cjc\\student.ser"));
		Student s2= (Student) ois.readObject(); //the readObject() read the object and (Student) converts it back to Student object.
		ois.close();
		
		System.out.println("Name: " + s2.name + ", Age: " + s2.age);
		
	}

}
