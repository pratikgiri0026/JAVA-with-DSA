
import java.util.Scanner;

public class TwoSum {
  public static void main(String[] args) {
      System.out.println("Two Sum");
      Scanner sc = new Scanner(System.in);
      int[] arr= {2,4,5,6,4};
      System.out.print("enter target number: ");
      int target = sc.nextInt();
      twosum(arr,target); 
      MYNTRASAVE
  }
  public static void twosum(int arr[], int target){
    int n = arr.length;
    for(int i = 0; i<n; i++){
      for(int j =i+1; j<n; j++){
        if(arr[i]+arr[j]==target) System.out.println("find");
      }
      break;
    }
    System.out.println("not found");
  }
}
