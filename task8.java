import java.util.Scanner;
public class task8
{
	public static int countVowels(String s)
	{
	   int count = 0;
	   s = s.toLowerCase();
	   
           for(int i = 0; i < s.length(); i++)
	   {
	     char ch = s.charAt(i);

	     if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u');
	     {
	        count++;
	     }
	   }
	   return count;
	}
	
	public static void main(String [] args)
	{
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter a string: ");
	  String str = sc.nextLine();
	  
	  int vowels = countVowels(str);
          System.out.println("Number of vowels in the string: " + vowels);
	}
}	