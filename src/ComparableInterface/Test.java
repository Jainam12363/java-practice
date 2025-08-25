package ComparableInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(4, "Jainam");
		Student s2=new Student(3, "Nikhil");
		Student s3=new Student(1, "Aryan");
		Student s4=new Student(5, "Vikas");
		Student s5=new Student(2, "Prakash");
		
		
		//this example is using arrays.
		Student[] stu= {s1,s2,s3,s4,s5};
		Arrays.sort(stu); //in student class compareTo() is used for sorting which is in comparable interface
		System.out.println("Using arrays:");
		System.out.println(Arrays.toString(stu));
		
		System.out.println("================");
		
		//this example is using list.
		List<Student> al=new ArrayList<>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		al.add(s4);
		al.add(s5);
		System.out.println("Using List:");
		Collections.sort(al);
		System.out.println(al);
	}

}
