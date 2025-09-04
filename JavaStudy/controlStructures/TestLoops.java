public class TestLoops
{
  public static void main(String[] args)
  {
    EvenSumLoop wL = new EvenSumLoop();

    int resultForWhileLoop = wL.WhileLoopEvenSum(100);
    int resultForDoWhileLoop = wL.DoWhileLoopEvenSum(100);
    int resultForLoop = wL.forLoopEvenSum(100);

    System.out.println("While Loop EvenNumber Sum is: " + resultForWhileLoop);
    System.out.println("Do While Loop EvenNumber Sum is:  " + resultForDoWhileLoop);
    System.out.println("For Loop EvenNumber Sum is: " + resultForLoop);

  }
}