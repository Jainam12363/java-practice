package CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class ArrayListFramework {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//example1
		List al=new ArrayList<>();
		al.add(10);
		al.add("aaa");
		al.add(20.20);
		System.out.println(al);
		String s= (String)al.get(1);
		System.out.println(s);
	
		System.out.println("++++");
		//example2
		List<Integer> as=new ArrayList<>();
		as.add(101);
		as.add(102);
		as.add(103);
		as.add(104);
		System.out.println(as);
		
		System.out.println("++++++");
		//example3
		
		List<String> am=new ArrayList<String>();
		am.add("aaa");
		am.add("sss");
		am.add("qqq");
		System.out.println(am);
	}

}
