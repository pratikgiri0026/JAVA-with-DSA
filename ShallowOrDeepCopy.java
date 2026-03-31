import java.util.Arrays;

public class ShallowOrDeepCopy {
  public static void main(String[] args) {
    // Shallow Copy
    int[] arr = {4,5,3,5,3};
    int[] shallow = arr;
    shallow[0]=10;
    System.out.println("this is Shallow Copy(value is change): " + arr[0]);

    // DeepCopy
    int[] brr = {4,5,3,5,3};
    int[] deep = Arrays.copyOf(brr,brr.length);
    deep[0]=100;
    System.out.println("this is DeepCopy(value is no change): " + brr[0]);

    // 2nd method

    // int[] a = new int[arr.length];
    // for(int i=0; i<a.length; i++){
    //   a[i]=arr[i];
    // }

  }
}
