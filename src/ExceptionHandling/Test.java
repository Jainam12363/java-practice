package ExceptionHandling;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main -> Start");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num= sc.nextInt();
		int x=200;
		try{
			System.out.println("Try -> start");
			int res= x/num;
			System.out.println(res);
			System.out.println("Try -> end");
		}
		catch(ArithmeticException e){
			System.out.println("Catch -> start");
			System.out.println("Division by zero is not possible");
			System.out.println("Catch -> end");
		}
		System.out.println("Main -> Close");
	}

}
