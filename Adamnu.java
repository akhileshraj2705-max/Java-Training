package trainy;

import java.util.Scanner;

public class Adamnu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 int sq= n*n;
		 int sum = 0;
		 int sum_2 = 0;
		 
		 while(n!=0) {
		 int rem = n%10;
		sum = sum*10+rem;
		n = n/10;
		 }
		 int rev = sum*sum;
		 int rev_2=rev;
		 
	while(rev!=0) {
		int rem_2= rev%10;
		sum_2 = sum_2*10+rem_2;
		rev/=10;
	}
	System.out.println("square of input"+sq);
	System.out.println("reverse of the input "+sum);
	System.out.println("square of reverse input  "+rev_2);
	System.out.println(" reverse of reverse square "+sum_2);
if (sq == sum_2) {
		 System.out.println("given is ADAM number ");
	}else {
		System.out.println("given is  not ADAM number ");
	}

}
}
