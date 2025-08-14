package search;
import java.util.Arrays;
import java.util.Scanner;
public class BinarySearch {
	public static int binary(int[] arr,int target) {
		int low=0,high=arr.length-1;

		 while(low<=high) {
			 int mid=low-(high+low)/2;
			 if(arr[mid]==target) return mid;
			 else if(arr[mid]<target) low=mid-1;
			 else high=mid+1;
		 }
		 return -1;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size:");
		int size=sc.nextInt();
		
	}
}
