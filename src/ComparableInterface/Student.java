package ComparableInterface;

public class Student implements Comparable<Student> {
	int id;
	String name;
	
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

	
	//if we want sort using ids:
	@Override
	public int compareTo(Student s) {
		return this.id - s.id;
	}
	
	
	//if we want to sort using names:
	
//	public int compareTo(Student s) {
//		return this.name.compareTo(s.name);
//	}
}
