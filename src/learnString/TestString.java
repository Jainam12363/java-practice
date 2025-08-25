package learnString;

public class TestString {

	public static void main(String[] args) {
		String str= new String("CJC");
		System.out.println(str);
		
		String sr= "pune";
		System.out.println(sr);
		
		char[] nagar={'k', 'a', 'r', 'v', 'e', 'n', 'a', 'g', 'a', 'r'};
		String s1= new String(nagar);
		System.out.println(s1);
		
		char charAt1 = str.charAt(0);
		System.out.println(charAt1);
		
		//how to iterate the String
		int len= sr.length();
		System.out.println(len);
		
		for(int i=0;i<len;i++){
			System.out.println(sr.charAt(i));
		}
		
		String concat= s1.concat(" pincode 411052");
		System.out.println(concat);
		
		boolean res= s1.endsWith("nagar");
		System.out.println(res);
		
		int indexOf= s1.indexOf('k');
		System.out.println(indexOf);
		
		String s2="";
		boolean empty = s2.isEmpty();
		System.out.println(empty);
		
		int lastIndex= s1.lastIndexOf('a');
		System.out.println(lastIndex);
		
		String[] split= s1.split("");
		
		boolean startsWith= s1.startsWith("karve");
		System.out.println(startsWith);
		
		String upperCase= s1.toUpperCase();
		System.out.println(upperCase);
		
		String lowerCase= str.toLowerCase();
		System.out.println(lowerCase);
		
		String sr1= "akash";
		String sr2= "anurag";
		boolean equals=sr1.equals(sr2);
		System.out.println(equals);
	
		////////////Practical/////////
		
		String sr3= "Everything";
		char sr3CharAt= sr3.charAt(1);
		System.out.println(sr3CharAt);
		
		int len1= sr3.length();
		System.out.println(len1);
		
		for(int i=0;i<len1;i++){
			System.out.println(sr3.charAt(i));
		}
		
		String concat1= sr3.concat(" okay");
		System.out.println(concat1);
		
		boolean res1= sr3.endsWith("thing");
		System.out.println(res1);
		
		int indexOf1= sr3.indexOf('v');
		System.out.println(indexOf1);
		
		boolean empty1 = sr3.isEmpty();
		System.out.println(empty1);
		
		int lastIndex1= sr3.lastIndexOf('e');
		System.out.println(lastIndex1);
		
		boolean startsWith1= sr3.startsWith("every");
		System.out.println(startsWith1);
		
		String upperCase1= sr3.toUpperCase();
		System.out.println(upperCase1);
		
		String lowerCase1= sr3.toLowerCase();
		System.out.println(lowerCase1);
	}
	
	

}















