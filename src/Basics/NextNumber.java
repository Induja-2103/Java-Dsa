package Basics;

 
 import java.util.Arrays;

 public class NextNumber {
     public static void main(String[] args) {
         int num = 1295862;
         char[] digits = String.valueOf(num).toCharArray();
         
         int i = digits.length - 2;
         while (i >= 0 && digits[i] >= digits[i + 1]) i--;

         if (i >= 0) {
             int j = digits.length - 1;
             while (digits[j] <= digits[i]) j--;
             char temp = digits[i];
             digits[i] = digits[j];
             digits[j] = temp;
         }
         
        
         

         System.out.println(Integer.parseInt(new String(digits))); // 1296258
     }
 }
