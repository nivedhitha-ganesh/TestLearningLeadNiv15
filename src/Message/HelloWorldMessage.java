package Message;
import java.util.*;

public class HelloWorldMessage {
	public static void main(String[] args) {
		String name=greet();
		System.out.println("Hello "+name);
	}
	public static String greet() {
		Scanner sc=new Scanner(System.in);
		String name=sc.next();
		sc.close();
		return name;
	}

}
