import java.util.Scanner;

public class SearchInArr {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = {4,5,23,-5,3};
      System.out.print("enter the search element: ");
      int target = sc.nextInt();
      // boolean flag = false;//means target is not found
      int found = -1;
       for(int i=0; i<arr.length; i++){
        if(arr[i]==target){
          // flag=true;
          found=i;
          break;
        }
       }
       if(found!=-1) System.out.println("target is found: "+found);
       else System.out.println("target is not found");
  }
}
