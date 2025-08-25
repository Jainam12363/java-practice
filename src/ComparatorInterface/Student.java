package ComparatorInterface;

import java.util.Comparator;

public class Student implements Comparable<Student> {
	
	int id;
	String name;
	int age;
	
	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age=age;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + "]";
	}

	
	//if we want sort using ids:
	@Override
	public int compareTo(Student s) {
		return this.id - s.id;
	}
	
	//static object for comparator
	public static Comparator<Student> nameComparator= new Comparator<Student>(){

		@Override
		public int compare(Student o1, Student o2) {
			return o1.name.compareTo(o2.name);
		}
		
	};
	
	public static Comparator<Student> ageComparator= new Comparator<Student>(){
		
		@Override
		public int compare(Student o1, Student o2){
			return o1.age - o2.age;
		}
	};

}
















