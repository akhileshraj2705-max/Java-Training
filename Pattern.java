package trainy;

import java.util.Scanner;

public class Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt(); 
		 for (int i=1;i<=n;i++) {
			 
			 for (int j=1;j<=n;j++) {
				 
				 System.out.print("* ");
			 } System.out.println();
			 
		 } 
		 /*
				
				 for (int i=1;i<=n;i++) {
					 
					 for (int j=1;j<=n;j++) {
						 if (i==1|| j==n || j==1|| i==n) // if (i+j>=n+1 )  if (i+j<=n+1 ) 
						 System.out.print("* ");
		                 else 
		                     System.out.print("  ");
					 }System.out.println( );
					  if (i==j||i+j<=n+1 ) 				 if (j==i||i+j>=n+1 )
					   if (j==i || j==n || i==1) empty   if (j==i || i==n || j==1)
					    if ( i==1 || j==n || i+j==n+1) 	 if ( i==n || j==1 || i+j==n+1)  
				 }*/
		 
 
			} 
	} 

