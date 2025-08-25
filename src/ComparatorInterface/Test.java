package ComparatorInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		Student s1=new Student(4, "Jainam",22);
		Student s2=new Student(3, "Nikhil",21);
		Student s3=new Student(1, "Aryan",23);
		Student s4=new Student(5, "Vikas",20);
		Student s5=new Student(2, "Prakash",25);
		
		//1)
		//this example is using arrays.
		Student[] stu= {s1,s2,s3,s4,s5};
		System.out.println("Using arrays:");
		
		System.out.println("By name");
		Arrays.sort(stu, Student.nameComparator); //in student class compareTo() is used for sorting which is in comparable interface		
		System.out.println(Arrays.toString(stu));
		
		System.out.println("By age: ");
		Arrays.sort(stu, Student.ageComparator);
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
		
		
		//2)
		//here in this second parameter is passed for comparator interface.
		//this allows user to choose that by what it should be sorted(ex: by name or by id)
		
		System.out.println("By name");
		Collections.sort(al, Student.nameComparator); //this specifically is by name		
		System.out.println(al);
		
		
		System.out.println("By age: ");
		Collections.sort(al, Student.ageComparator); //this is sorting by age
		System.out.println(al);
		
	}

}
