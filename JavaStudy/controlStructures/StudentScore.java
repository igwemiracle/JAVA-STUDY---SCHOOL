import java.util.Scanner;

public class StudentScore
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Test Score ");

    int testScore = sc.nextInt();
    if (testScore >= 0 && testScore <= 30)
    {
      System.out.println("Score Recorded");
    }
    else {
      System.out.println("Invalid score");
    }
  }
}