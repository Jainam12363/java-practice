package CollectionFramework;


import java.util.ArrayList;
import java.util.List;

public class Fruits {

	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();
		list.add("apple");
		list.add("avacado");
		list.add("banana");
		

		for(String fruit: list){
		    if(fruit.startsWith("a")){
		        list.remove(fruit);
		    }
		}
		System.out.println(list);
	}

}
