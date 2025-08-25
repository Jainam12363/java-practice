package CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class TestStudent {
	
	public List<List<Student>> allStudentData(){
		List<Student> java=new ArrayList<Student>();
		java.add(new Student(101,"aaa"));
		java.add(new Student(102,"bbb"));
		
		List<Student> py=new ArrayList<Student>();
		py.add(new Student(103,"ccc"));
		py.add(new Student(104,"ddd"));
		
		List<List<Student>> list=new ArrayList<List<Student>>();
		list.add(java);
		list.add(py);
		
		return list;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestStudent t=new TestStudent();
		List<List<Student>> all=t.allStudentData();
		for(List<Student> list:all){
			for(Student s:list){
				System.out.println(s);
			}
		}
	}

}
