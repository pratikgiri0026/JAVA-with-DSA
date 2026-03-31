// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         System.out.print("* ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// *
// * *
// * * *
// * * * *



// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=row-i+1; j++){
//         System.out.print("* ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// * * * * * 
// * * * * 
// * * * 
// * * 
// * 

// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     int a=1;
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         System.out.print(a + " ");
//         a++;
//       }
//       System.out.println();
//     }
//   }
// }

// output
// 1
// 2 3
// 4 5 6
// 7 8 9 10


// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         if(i%2==0) System.out.print("1");
//         else System.out.print("0");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// 0
// 11
// 000
// 1111
// 00000

// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         if(j%2==0) System.out.print("1");
//         else System.out.print("0");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// 0
// 01
// 010
// 0101
// 01010


// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         if((i+j)%2==0) System.out.print("1 ");
//         else System.out.print("0 ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// 1 
// 0 1 
// 1 0 1 
// 0 1 0 1 


// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=i; j++){
//         System.out.print(2*j-1 + " ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
// 1 
// 1 3 
// 1 3 5 
// 1 3 5 7 


// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=row; j++){
//         if((i+j)>row) System.out.print("* ");
//         else System.out.print(" ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
//     * 
//    * * 
//   * * * 
//  * * * * 
// * * * * * 


// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=row-i; j++){
//         System.out.print("  ");
//       }
//        for(int k=1; k<=i; k++){
//         System.out.print("* ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
//         * 
//       * * 
//     * * * 
//   * * * * 
// * * * * * 

// import java.util.Scanner;

// public class StarTriangle {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("enter row num: ");
//     int row = sc.nextInt();
//     for(int i=1; i<=row; i++){
//       for(int j=1; j<=row-i; j++){
//         System.out.print("  ");
//       }
//        for(int k=1; k<=i; k++){
//         System.out.print(k + " ");
//       }
//       System.out.println();
//     }
//   }
// }

// output
//         1 
//       1 2 
//     1 2 3 
//   1 2 3 4 
// 1 2 3 4 5 



