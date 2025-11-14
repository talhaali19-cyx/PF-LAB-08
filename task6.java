import java.util.Scanner;
public class task6
{
	public static String capatalize(String lower_case_word)
	{
	  if (lower_case_word == null || lower_case_word.length() == 0)
	  {
	    return lower_case_word;
	  }
	  return lower_case_word.substring(0, 1).toUpperCase() + lower_case_word.substring(1);
	}

	public static void main(String [] args)
	{
	  Scanner sc = new Scanner(System.in);

	  System.out.println("Enter a line of lowercase words: ");
	  String line = sc.nextLine();

	  String[] words = line.split(" ");
	  StringBuilder capatalizedLine = new StringBuilder();
	  for (String word : words)
	  {
	    capatalizedLine.append(capatalize(word)).append(" ");
	  }
	  System.out.println("Capatalized line: " + capatalizedLine.toString().trim());
	}
}