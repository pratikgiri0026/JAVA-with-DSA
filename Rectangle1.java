import java.util.Scanner;

public class Rectangle1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter row number: ");
    int row = sc.nextInt();
    System.out.print("enter col number: ");
    int col = sc.nextInt();
    for (int i = 1; i <= row; i++) {
      for (int j = 1; j <= col; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }
}


