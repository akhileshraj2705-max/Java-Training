package trainy;
import java.util.*;
public class Diss {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
 System.out.println("enter the number of rows");
 int row = sc.nextInt();
 System.out.println("enter the number of colunm");
 int col= sc.nextInt();

 System.out.println("enter the number of tree number");
 int trees = sc.nextInt();
 
 if (trees <=col || trees%col == 0 || trees == (trees-1)% col) {
	 System.out.println("the tree is mongo yes ");

 }else {
	 System.out.println("no");

 }
	}

}
