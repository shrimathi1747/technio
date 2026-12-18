import java.util.*;
class test{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int arr[]= new int[5];
		System.out.println("Enter the elements in the array");
		for(int i=0;i<5;i++){
			arr[i]=sc.nextInt();
		}
		int min=arr[0];
		for(int i=1;i<5;i++){
			if(arr[i]<min)
				min=arr[i];
		}
		System.out.println("The smallest element in the array is:"+min);
	}
}