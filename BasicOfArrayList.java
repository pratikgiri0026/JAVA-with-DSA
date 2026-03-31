// package ArrayList;
import java.util.ArrayList;

public class BasicOfArrayList {

  public static void main(String[] args) {
    ArrayList<Integer> arr = new ArrayList<>();
    arr.add(10);
    arr.add(1);
    arr.add(130);
    arr.add(14);
    arr.add(19);

    System.out.println(arr.get(2));
    arr.set(2, 26);
    System.out.println(arr.get(2));
    System.out.println(arr);
    int n = arr.size();
    for (int i = 0; i < n; i++) {
      System.out.print(arr.get(i) + " ");
    }
    System.out.println();
    for (int ele : arr) {
      System.out.print(ele + " ");
    }
  }
}
