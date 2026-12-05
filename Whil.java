package trainy;

import java.util.Scanner;

public class Whil {
	public static void main (String [] args ) {
		Scanner sc = new Scanner (System.in);
   int n = sc.nextInt();
   int rem = 0;
   int sum = 0;
   int mul = 1;
   
   while (n!=0) {
	   rem = n%10;
	   sum = sum + rem;
	   mul = mul*rem;
	   n = n/10; 
   }
   if (sum==mul) {
	   System.out.println("spy number ");
   }else {
	   System.out.println(" not spy number ");

   }
}
}