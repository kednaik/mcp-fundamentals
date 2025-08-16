import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FibonacciGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get number of terms from user
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int n = scanner.nextInt();
        
        // Generate Fibonacci series
        long[] fibonacci = new long[n];
        if (n >= 1) fibonacci[0] = 0;
        if (n >= 2) fibonacci[1] = 1;
        
        for (int i = 2; i < n; i++) {
            fibonacci[i] = fibonacci[i-1] + fibonacci[i-2];
        }
        
        // Write to file
        String filename = "fibonacci_series.txt";
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Fibonacci Series (" + n + " terms):\n");
            writer.write("================================\n\n");
            
            for (int i = 0; i < n; i++) {
                writer.write("F(" + i + ") = " + fibonacci[i] + "\n");
                System.out.println("F(" + i + ") = " + fibonacci[i]);
            }
            
            writer.write("\nGenerated using Java Fibonacci Generator");
            System.out.println("\nFibonacci series has been written to: " + filename);
            
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
        
        scanner.close();
    }
    
    // Alternative method using recursion (less efficient for large numbers)
    public static long fibonacciRecursive(int n) {
        if (n <= 1) return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }
    
    // Method to generate and return Fibonacci series as array
    public static long[] generateFibonacci(int count) {
        long[] series = new long[count];
        if (count >= 1) series[0] = 0;
        if (count >= 2) series[1] = 1;
        
        for (int i = 2; i < count; i++) {
            series[i] = series[i-1] + series[i-2];
        }
        
        return series;
    }
}
