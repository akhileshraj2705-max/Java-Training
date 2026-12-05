package trainy;
import java.util.*;
public class cod {
public static void main (String [] args ) {
	Scanner sc = new Scanner (System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int c = sc.nextInt();

	if (a>b && a>c ) {
		System.out.println(a+"a is greatest   ");
	}else if (c<b && a<b ) {
		System.out.println(b+"b is greatest ");

	}else {
		System.out.println(c +" c is greatest ");

	}
}
}
