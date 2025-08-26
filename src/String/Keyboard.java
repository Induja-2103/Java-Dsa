package String;

import java.util.Scanner;

public class Keyboard{
	boolean Word(String str){
		String stArr[]={"qwertyuiopQWERTYUIOP","ASDFGHJKLasdfghjkl","ZXCVBNMzxcvbnm"};
		char ch=str.charAt(0);
		int ind=-1;
		for(int i=0;i<stArr.length;i++) {
			if(stArr[i].indexOf(ch)>=0) {
				ind=i;
				break;
			}
		}
		for(int i=1;i<str.length();i++) {
			ch=str.charAt(i);
			if(stArr[ind].indexOf(ch)<0) {
				return false;
			}
		}
		return true;
	}

	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
	    String str=sc.nextLine();
	    Keyboard kb=new Keyboard();
	    kb.Word(str);
	    System.out.println( kb.Word(str));
	    sc.close();
	}
	
}