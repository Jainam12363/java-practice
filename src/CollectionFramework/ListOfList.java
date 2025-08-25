package CollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListOfList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		List<Integer> odd=new ArrayList<Integer>();
		odd.add(1);
		odd.add(3);
		odd.add(5);
		odd.add(7);
		
		List<Integer> even=new ArrayList<Integer>();
		even.add(2);
		even.add(4);
		even.add(6);
		even.add(8);
		
		List<List<Integer>> ll=new ArrayList<List<Integer>>();
		ll.add(odd);
		ll.add(even);
		System.out.println(ll);
		
		for(List<Integer> l: ll){
			for(int i:l){
				System.out.println(i);
			}
			System.out.println("----------");
		}
	}

}
