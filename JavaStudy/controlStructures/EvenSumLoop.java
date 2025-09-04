public class EvenSumLoop 
{
  public int WhileLoopEvenSum(int a)
  {
    int count = 2;
    int sum = 0;

    while (count <= a)
    {
      sum += count;
      count += 2;
    }
    return sum;
  }

  public int DoWhileLoopEvenSum(int a)
  {
    int sum = 0;
    int count = 2;

    do {
      sum += count;
      count += 2;
    } 
    while (count <= a);
    return sum;
  }

  public int forLoopEvenSum(int a)
  {
    int sum = 0;
    for (int i = 0; i <= 100; i+=2)
    {
      sum += i;
    }
    return sum;
  }
}