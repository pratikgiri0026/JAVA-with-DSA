import java.util.Arrays;

public class SortArrBuiltIn {
  public static void print(int[] arr) {
    for (int i = 0; i < arr.length; i++){
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    int[] arr = { 55, 3, 6, 22, -6, -10, 1 };
    print(arr);
    Arrays.sort(arr);
    print(arr);

  }
}
