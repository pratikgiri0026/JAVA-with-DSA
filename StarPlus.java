import java.util.Scanner;

public class StarPlus {
  public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter row number: ");
    // int row = sc.nextInt();
    // System.out.print("Enter col number: ");
    // int col = sc.nextInt();
    for (int i = 1; i <= 5; i++) {
      for (int j = 1; j <= 5; j++) {
        if (i == 3 || j == 3)
          System.out.print("* ");
        else
          System.out.print("  ");
      }
    System.out.println();
    }
  }
}
