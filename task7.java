import java.util.Scanner;
public class task7
{
	public static void printMatrix(int n)
	{
	   for(int i = 0; i < n; i++)
	   {
	     for(int j = 0; j < n; j++)
	     {
		int bit = (int)(Math.random() * 2);
	        System.out.print(bit + " ");
	     }
	   System.out.println();
	   }
	}

	public static void main(String [] args)
	{
	   Scanner sc = new Scanner(System.in);

	   System.out.print("Enter : ");
	   int n = sc.nextInt();
	   printMatrix(n);
	}
}