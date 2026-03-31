import java.util.Scanner;

public class HelloRectangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter row number: ");
    int n = sc.nextInt();
    System.out.print("enter col number: ");
    int m = sc.nextInt();
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (i == 1 || i == m || j == 1 || j == n) {
          System.out.print("*");
        }
        else{
        System.out.print(" ");
        }
      }
      System.out.println();
    }
  }
}
