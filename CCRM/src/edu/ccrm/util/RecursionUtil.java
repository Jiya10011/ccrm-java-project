package edu.ccrm.util;

/**
 * Utility class demonstrating recursion.
 * Contains methods for factorial, fibonacci, gcd, etc.
 */
public class RecursionUtil {

    private RecursionUtil() {
        // prevent instantiation
    }

    /**
     * Compute factorial of n using recursion.
     * factorial(n) = n * factorial(n-1), factorial(0) = 1
     */
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative not allowed");
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    /**
     * Compute nth Fibonacci number using recursion.
     * fibonacci(0) = 0, fibonacci(1) = 1
     */
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative not allowed");
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    /**
     * Compute gcd(a,b) using Euclidean recursion.
     */
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
