import java.util.Scanner;
public class task3
{
	public static void displaySortedNums(double num1, double num2, double num3)	
	{
   
	  if (num1 > num2)
 	  {
	    double temp = num1;
	    num1 = num2;
	    num2 = temp;
	  }

	  if (num2 > num3)
 	  {
	    double temp = num2;
	    num2 = num3;
	    num3 = temp;
	  }	

	  if (num1 > num2)
 	  {
	    double temp = num1;
	    num1 = num2;
	    num2= temp;
	  }  
	  
	  System.out.println("The numbers in ascending order are " + num1 + " , " + num2 + " , " + num3);
	}

	public static void main(String [] args)
	{
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter three numbers: ");
	  double num1 = sc.nextDouble();
	  double num2 = sc.nextDouble();
	  double num3 = sc.nextDouble();
	  displaySortedNums(num1, num2, num3);
	}
}