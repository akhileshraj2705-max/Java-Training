package trainy;

import java.util.Scanner;

public class sub {
	public static void main (String [] args ) {
	
	Scanner Sc = new Scanner(System.in);
	int mark1 = Sc.nextInt();
	int mark2 = Sc.nextInt();
	int mark3 = Sc.nextInt();
	int mark4 = Sc.nextInt();
	int mark5 = Sc.nextInt();

	int tot=mark1+mark2+mark3+mark4+mark5;
	int avg = tot/5;
	System.out.println("total:" +tot);
	System.out.println("averge:"+avg );
}
}