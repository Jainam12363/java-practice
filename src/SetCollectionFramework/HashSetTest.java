package SetCollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class HashSetTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> set=new HashSet<String>();
		set.add("aaa");
		set.add("bbb");
		set.add("ccc");
		set.add("ddd");
		set.add("eee");
		set.add("fff");
		set.add(null);
		
		System.out.println(set);
		
		for(String s: set){
			System.out.println(s);
		}
		System.out.println("---");
		for(String b:set){
			boolean res = b == "bbb";
			System.out.println(res);
		}
		 
		System.out.println("===");
		boolean res1 = set.contains("ccc");
		System.out.println(res1);
	}

}
