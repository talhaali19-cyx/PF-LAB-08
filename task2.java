import java.util.Scanner;
public class task2
{
	public static int reverse(int number)
	{

	  int reverse = 0;

	  while (number != 0)
	  {
	    int digit = number % 10;
	    reverse = reverse * 10 + digit;
	    number /= 10;
	  }
	  return reverse;
	}
	
	public static boolean isPalindrome(int number)
	{
	return number == reverse(number);
	}

	public static void main(String [] args)
	{

	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter a number: ");
	  int number = sc.nextInt();
	  System.out.println("Reversed number: ");
	  System.out.println(reverse(number));	
	  
	  if(isPalindrome(number))
	    System.out.println(number + " is a palindrome");
	  else
	    System.out.println(number + " is not a palindrome");

	 
	}
}
