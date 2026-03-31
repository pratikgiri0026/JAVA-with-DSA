import java.util.Scanner;

public class ArrOddEven {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = {4,5,23,-5,3};
       for(int i=0; i<arr.length; i++){
       if(arr[i]%2==1) arr[i] *= 2;
       else arr[i] += 10;
        System.out.print(arr[i] + " ");
       }

  }
}
