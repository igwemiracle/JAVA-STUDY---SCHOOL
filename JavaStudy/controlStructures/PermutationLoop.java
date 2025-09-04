import java.util.Scanner;

public class PermutationLoop
{
  public static void main(String[] args)
  {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter the value of n: ");
    int n = scan.nextInt();

    System.out.println("Enter the value of r: ");
    int r = scan.nextInt();

    int fac_n = 1;
    int fac_nr = 1;
    int i = 1;
    while(i <= n)
    {
      fac_n *= i;
      if (i <= (n-r))
      {
        fac_nr *= i;
      }
      i++;
    }
    int permutation = fac_n / fac_nr;
    System.out.println("The Permutation is: " + permutation);

  }
}