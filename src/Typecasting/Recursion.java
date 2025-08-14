package Typecasting;

public class Recursion {
	public static int rec(int data) {
		if(data<=1) return data;
		else 
			return rec(data-2)+rec(data-1);
		
	}
	public static void main(String[] args) {
		System.out.println(rec(5));
	}
}
