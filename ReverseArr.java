public class ReverseArr {
  public static void main(String[] args) {
      int[] arr={1,2,3,4};
      int n=arr.length;
      // for(int i=0; i<n/2; i++){
      //   // swap arr[i] and arr[n-1-i]
      //   int temp=arr[i];
      //   arr[i]=arr[n-1-i];
      //   arr[n-1-i]=temp;
      // }


      int i=0, j=n-1;
      // int i=2,j=5;
      int temp;
      while(i<j){
        temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
      }
      for(int ele : arr) System.out.print(ele + " ");
  }
}
