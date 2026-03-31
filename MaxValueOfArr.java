import java.util.Scanner;

public class MaxValueOfArr {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = {4,5,23,-5,3};
      // int max =arr[0];
      int max = Integer.MIN_VALUE;
      // for(int i=0; i<arr.length; i++){
      //   arr[i] = sc.nextInt();
      // }
       for(int i=0; i<arr.length; i++){
       if(arr[i]>max) max = arr[i];
       }
      System.out.print(max);
  }
}
