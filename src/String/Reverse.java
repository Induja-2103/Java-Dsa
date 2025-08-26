package String;
public class Reverse{
	public static void main(String []args) {
		String name="Induja good";
		String str="";
		for (int i=name.length()-1;i>=0;i--) {
			char ch=name.charAt(i);
			if(ch>=65 && ch<=90) {
				ch=(char)(ch+32);
			}
			else if(ch>=97 && ch<=122) {
				ch=(char)(ch-32);
			}
			
			str=ch+str;
		}
		System.out.println(str);
		
		
	}
}