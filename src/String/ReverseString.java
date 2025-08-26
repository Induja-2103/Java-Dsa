package String;

import java.util.Arrays;

public class ReverseString{
	public static void main (String []args) {
		String str="Java is Good";
		String arr[]=str.split(" ");
		System.out.println(Arrays.toString(arr));
		
		String rev="";
		
		for (int i = 0; i < arr.length; i++) {
            String word = arr[i];
            String revWord = "";

            for (int j = word.length() - 1; j >= 0; j--) {
                revWord += word.charAt(j);
            }

            rev += revWord + " ";
        }

        System.out.println(rev.trim());
    }

	}
