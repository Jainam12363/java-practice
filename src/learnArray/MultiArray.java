package learnArray;

public class MultiArray {

	public static void main(String[] args) {
		
		
		//new keyword
		int arr[][]=new int[3][3];
		
		arr[0][0]= 10;
		arr[0][1]= 20;
		arr[0][2]= 30;
		arr[1][0]= 40;
		arr[1][1]= 50;
		arr[1][2]= 60;
		arr[2][0]= 70;
		arr[2][1]= 80;
		arr[2][2]= 90;
		
		System.out.println(arr); //hash code
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++){
				System.out.println(arr[i][j]);
			}
		}
		
		//without new keyword
		
		int[][] ar= {{10,20},{30,40},{50,60}};
		System.out.println("------");
		System.out.println(ar[1][0]); //30
		
		System.out.println("------");
		for(int i=0;i<ar.length;i++){
			for(int j=0;j<ar[i].length;j++){
				System.out.println(ar[i][j]);
			}
		}
		
		
		//practical classes
		System.out.println("|||||||||||||||||||||||||||||");
		
//		1. Array Declaration and Initialization
//
//		Question: Declare an array of 5 integers and initialize it with values 1, 2, 3, 4, 5. Then print all elements.

		int arr1[]=new int[5];
		arr1[0]= 1;
		arr1[1]= 2;
		arr1[2]= 3;
		arr1[3]= 4;
		arr1[4]= 5;
		for(int i=0;i<arr1.length;i++){
			System.out.println(arr1[i]);
		}
		
//		2. Sum of Array Elements
//
//		Question: Write a program to find the sum of all elements in an integer array.

		int sum=0;
		for(int i=0;i<arr1.length;i++){
				sum+=arr1[i];
		}
		System.out.println("Sum: "+sum);
		
		
//		3. Average of Array Elements
//
//		Question: Find the average of numbers stored in an array.
		int n= arr1.length;
		int avg= sum/n;
		System.out.println("Average: "+avg);
		
//		4. Maximum and Minimum in Array
//
//		Question: Find the largest and smallest element in an array.

		int max=0;
		int min=arr1[0];
		for(int i=0;i<arr1.length;i++){
			if(arr1[i]>max){
				max=arr1[i];
			}
			if(arr1[i]<min){
				min = arr1[i];
			}
		}
		System.out.println("Max: "+max);
		System.out.println("Min: "+min);
		
//		5. Reverse an Array
//
//		Question: Reverse the elements of an array and print the reversed array.
		
		
		int temp[]=new int[arr1.length];
		int j=temp.length-1;
		for(int i=0;i<arr1.length;i++){
			temp[j]=arr1[i];
			j--;
		}
		System.out.println("Reversed array:");
		for(int i=0;i<temp.length;i++){
			System.out.println(temp[i]);
		}
		
//		6. Search in Array
//
//		Question: Search for a given element in an array and print its index. If not found, print “Not found”.

		int key=3;
		for(int i=0;i<arr1.length;i++){
			if(arr1[i]==key){
				System.out.println("Index: "+i);
			}	
		}
		
		
//		7. Count Even and Odd Numbers
//
//		Question: Count the number of even and odd numbers in an array.
		
		int oddCount =0;
		int evenCount=0;
		for(int i=0;i<arr1.length;i++){
			if(arr1[i]%2==0){
				evenCount++;
			}
			else{
				oddCount++;
			}
		}
		System.out.println("Even Count: "+evenCount);
		System.out.println("Odd Count: "+oddCount);
		
		
//		8. Copy an Array
//
//		Question: Copy all elements from one array to another array.
		
		int copyArr[]= new int[arr1.length];
		for(int i=0;i<copyArr.length;i++){
			copyArr[i]=arr1[i];
		}
		System.out.println("Elements of copied array are:");
		for(int i=0;i<copyArr.length;i++){
			System.out.println(copyArr[i]);
		}

	}
	

	


}












