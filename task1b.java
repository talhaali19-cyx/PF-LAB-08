import java.util.Scanner;
public class task1b
{
	public static void reverse(int number)
	{

	  int n = Math.abs(number);

	  while (n > 0)
	  {
	    int digit = n % 10;
	    System.out.print(digit);
	    n /= 10;
	  }
	}

	public static void main(String [] args)
	{

	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter a number: ");
	  int number = sc.nextInt();
	  System.out.println("Reversed number; ");
	  reverse(number);
	}
}
	    