package ExceptionHandling;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try{
			String s= args[0];
			int x= Integer.parseInt(s);
			int res= 10/x;
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Enter input value");
		}
		catch(NumberFormatException e){
			System.out.println("Enter number");
		}
		catch(ArithmeticException e){
			System.out.println("Enter non-zero value");
		}

	}

}
