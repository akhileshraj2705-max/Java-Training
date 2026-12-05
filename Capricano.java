package trainy;

import java.util.Scanner;

public class Capricano {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	        Scanner sc = new Scanner(System.in);
	            int n = sc.nextInt();
	            
	            int sum = 0 ;
	            int rev =0;
	            int temp = n;
	            int sum_r = 0 ;
	            int t = 0;
	            int temp1 = 0 ;
	            
	        while (n!=0) {
	        	int rem = n%10;
	        	sum = sum+rem;
	        	n = n/10;
	        	
	        }	  System.out.println(sum);       
	        temp1 = sum;
	        while(sum!=0)
	        {
	        	int rem_s= sum%10;
	             rev = sum *10+rem_s;
	        	 t = *temp1;
	        	 sum= sum/10;
	        } 
	        
	        //System.out.println(sum_2);
	    
        	System.out.println(rev);
        	System.out.println(t);
	        
	        
	        if (temp == t ) {
	        	System.out.println("caprico  number ");
	        }else {
	        	System.out.println("not caprico  number ");
	        }
	}

}
