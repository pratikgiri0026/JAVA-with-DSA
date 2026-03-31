import java.util.Scanner;

public class MinArr {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = {4,5,23,-5,3};
      int min =arr[0];
      // int min = Integer.MAX_VALUE;
      // for(int i=0; i<arr.length; i++){
      //   arr[i] = sc.nextInt();
      // }
       for(int i=0; i<arr.length; i++){
       if(arr[i]<min) min = arr[i];
       }
      System.out.print(min);
  }
}
