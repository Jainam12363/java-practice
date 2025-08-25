package ExceptionHandling;

import java.util.Scanner;

public class CustomException {
	
	public void checkVoting() throws AgeInvalidException{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age: ");
		int age=sc.nextInt();
		if(age>=18){
			System.out.println("You are eligible to vote");
		}
		else{
			throw new AgeInvalidException("Age is not valid to vote: "+age);
		}
	}
	
	
	public static void main(String[] args) {
		CustomException ce=new CustomException();
		try{
			ce.checkVoting();
		}catch(AgeInvalidException e){
			String message= e.getMessage();
			System.out.println(message);
		}
	}
}
