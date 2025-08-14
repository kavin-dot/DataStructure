package Typecasting;

public class InsertionSort {
	public static void main(String[] args) {
		int[] arr= {1,9,5,6,3,7};
		int cur,j;
		for(int i=1;i<arr.length;i++) {
			cur=arr[i];
			j=i-1;
			while(j>=0 && arr[j]>cur) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=cur;
		}
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}
}
