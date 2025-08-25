package SetCollectionFramework;
import java.util.*;

public class ListDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Q1)
		List<String> al=new ArrayList<String>();
		al.add("aaa");
		al.add("bbb");
		al.add("ccc");
		al.add("ddd");
		al.add("eee");
		al.add("fff");
		al.add("ggg");
		System.out.println(al);
		
		System.out.println("---");
		
		//here passing array list in hashset will remove duplicates but wont preserve the insertion order
		Set<String> hs=new HashSet<String>(al);
		System.out.println(hs);
		
		System.out.println("===");
		
		//but using linked hash set we can remove the duplicates and also preserve the insertion order
		Set<String> lhs=new LinkedHashSet<String>(al);
		System.out.println(lhs);
		
		System.out.println("||||||||||");
		System.out.println("||||||||||");
		System.out.println("||||||||||");
		
		//Q2)
		//when we want to remove the duplicate elements from the list but sort the list 
		//then we use tree set
		List<Integer> all=new ArrayList<Integer>();
		all.add(1);
		all.add(4);
		all.add(2);
		all.add(5);
		all.add(2);
		all.add(3);
		all.add(1);
		System.out.println(all);
		
		Set<Integer> ts=new TreeSet<Integer>(all);
		System.out.println(ts);
		
		
	
	
	}

}
