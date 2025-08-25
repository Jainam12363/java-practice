package MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test {

	public static void main(String[] args) {
		
		//1) simple map implementation

//		Map<String, Integer> map=new HashMap<>();
//		map.put("aaa", 101);
//		map.put("bbb", 102);
//		map.put("ccc",103);
//		map.put("ddd", 103);
//		map.put("aaa", 104);
//		System.out.println(map);
		
		//2) using of get() in map
		
//		Map<Integer,String> map=new HashMap<>();
//		map.put(1,"aaa");
//		map.put(2,"bbb");
//		map.put(3,"ccc");
//		map.put(4,"ddd");
//		map.put(5,"eee");
//		System.out.println(map);
//		
//		String v=map.get(4);
//		System.out.println(v);
//		
//		Set<Integer> keys= map.keySet(); //it returns set of key values present in our map
//		
//		System.out.println(keys);
//		
//		for(int key:keys){
//			System.out.println("KEY: "+key+" VALUE: "+map.get(key));
//		}
		
		//3) creating custom object for map
		
		Student stu1=new Student();
		stu1.setRollno(101);
		stu1.setName("Jainam");
		
		Student stu2=new Student();
		stu2.setRollno(102);
		stu2.setName("Nikhil");
		
		Map<Integer,Student> map=new HashMap<>();
		map.put(1,stu1);
		map.put(2,stu2);
		
		Set<Integer> keys=map.keySet();
		
		for(Integer key:keys){
			Student stu= map.get(key);
			System.out.println(stu.getRollno());
			System.out.println(stu.getName());
			System.out.println("-------------");
		}
		
	}

}
