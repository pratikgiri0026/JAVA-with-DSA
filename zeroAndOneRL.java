public class zeroAndOneRL {
  public static void main(String[] args) {
		int[] arr={1,0,0,0,1,1,0,1,0,1};
		for(int ele : arr){
		  System.out.print(ele + " ");
		}
		System.out.println();
		int n=arr.length;
		int zero=0;
		int one=0;
		for(int i=0; i<n; i++){
		    if(arr[i]==0) zero++;
		    else one++;
		}
		System.out.print(zero + " " + one);
		System.out.println();
		for( int i =0; i<zero; i++){
		    arr[i]=0;
		}
		for(int j=zero; j<n; j++){
		    arr[j] =1;
		}
		for(int ele : arr){
		  System.out.print(ele + " ");
		}
	}
}
