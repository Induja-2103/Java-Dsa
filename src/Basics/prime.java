package Basics;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;

        for (int i = 1; i <= n; i++) { 
            boolean isPrime = true; 
            for (int j = 2; j < i; j++) { 
                if (i % j == 0) {
                    isPrime = false; 
                    break; 
                }
                
            }
            
            if (isPrime) {
                System.out.println(i + " "); 
                count++;
            }
            
        }
        System.out.println(count);
        sc.close(); 
    }
}
