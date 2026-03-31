// import java.util.Scanner;

// public class AlphabetSquare {
  
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter  number: ");
//     int num = sc.nextInt();
//     for (int i = 1; i <= num; i++) {
//       for (int j = 1; j <= num; j++) {
//         // System.out.print("* ");
        
//         if(i%2==1) System.out.print((char)(i+96) + " "); //odd
//         else System.out.print((char)(i+64) + " "); //even
//       }
//       System.out.println();
//     }
//   }
// }

import java.util.Scanner;

public class AlphabetSquare {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter  number: ");
    int num = sc.nextInt();
    for (int i = 1; i <= num; i++) {
      for (int j = 1; j <= num; j++) {
        if(i==num/2+1 || j==num/2+1) System.out.print("* ");
        // if(j==num/2+1) System.out.print("*");
        else System.out.print("  ");
      }

      System.out.println();
    }
  }
}


