package Typecasting;

public class SelectionSort {
	public static void main(String[] args) {
		int arr[]= {89,6,4,7,3};
		int minIdx;
		for(int i=0;i<=arr.length-1;i++) {
			minIdx=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[minIdx]) {
					minIdx=j;
				}
			}
			int temp=arr[minIdx];
			arr[minIdx]=arr[i];
			arr[i]=temp;
		}
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}
}
