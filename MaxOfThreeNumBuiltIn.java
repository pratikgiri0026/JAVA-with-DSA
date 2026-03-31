import java.util.Scanner;

public class MaxOfThreeNumBuiltIn {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number: ");
      int a = sc.nextInt();
      int b = sc.nextInt();
      int c = sc.nextInt();
      System.out.println("result is:  "+Math.max(Math.max(a,b),c));
  }
}
