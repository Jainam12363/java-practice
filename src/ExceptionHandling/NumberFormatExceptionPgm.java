package ExceptionHandling;

import java.util.Scanner;

public class NumberFormatExceptionPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
//		Integer num= sc.nextInt();
		String str= sc.next();
		try{
			int s= Integer.parseInt(str);
			System.out.println(s);
		}
		catch(NumberFormatException e){
			System.out.println("Not a number");
			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println(e.getLocalizedMessage());
			System.out.println(e.getCause());
			System.out.println(e.getClass());
			System.out.println(e.getStackTrace());
			System.out.println(e.getSuppressed());
			System.out.println(e.hashCode());
			System.out.println(e.fillInStackTrace());
			e.notify();
			e.notifyAll();
		}
	}

}
