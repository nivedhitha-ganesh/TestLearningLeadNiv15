package Message;

public class ReverseString {
	public static void main(String[] args) {
		System.out.println("Reverse String Program");
		String str="malayalaM good";
		String rev="";
		for(int j=str.length()-1;j>=0;j--) {
			rev+=str.charAt(j);
		}
		System.out.println(rev);
	}

}
