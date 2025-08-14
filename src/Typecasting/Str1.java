package Typecasting;

import java.util.LinkedList;
import java.util.List;

public class Str1 {
    public static void main(String[] args) {
        int[] arr = {14, 5, 7, 23, 6};
        List<Integer> primes = new LinkedList<>();

        // Find primes in arr
        for (int num : arr) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }

        System.out.println(primes);

        // Example: for each prime, print its divisors (except 1 and itself)
        for (int prime : primes) {
            System.out.print("Divisors of " + prime + ": ");
            for (int j = 2; j < prime; j++) {
                if (prime % j == 0) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }

    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
