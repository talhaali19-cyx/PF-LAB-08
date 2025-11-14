public class task1a
{
	public static int sumDigits(long n)
	{
	  int sum = 0;
	  n = Math.abs(n);
	  while (n > 0)
	  {
	   sum += n % 10;
	   n /= 10;
	  }
	  return sum;
	}

	public static void main(String [] args)
	{
          System.out.println(sumDigits(6767));
          System.out.println(sumDigits(777));
	}
}