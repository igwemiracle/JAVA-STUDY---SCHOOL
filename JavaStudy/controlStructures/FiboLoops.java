public class FiboLoops
{
  public void FiboWhileLoop(int n)
  {
    int f0 = 0, f1 = 1, i = 0;
    System.out.print(f0 + " " + f1 + " ");

    while (i <= n)
    {
      int f2 = f0 + f1;
      f0  = f1;
      f1 = f2;
      System.out.print(f2 + " ");
      i++;
    }
    System.out.println("\nThe value of i is: " + i);
  }
}