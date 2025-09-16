//ROTATE ARRAY LC-->189
//Given an array, rotate the array to the right by k steps, where k is non-negative.
//Example 1:Input: nums = [1,2,3,4,5,6,7], k = 3
//Output: [5,6,7,1,2,3,4]
import java.util.Arrays;

public class shiftArrayKthTime {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int k=3;  
        //TC->O(n^2)
    //    k=k%arr.length;    
    //    for(int i=1;i<=k;i++){
    //     int temp=arr[0];
    //     for(int j=0;j<=arr.length-2;j++){
    //         arr[j]=arr[j+1];
    //     }
    //     arr[arr.length - 1] = temp;
    //    }
       
    //     System.out.println(Arrays.toString(arr));


    // efficient approach TC->O(n) SC->O(1)
    int n=arr.length;
    k=k%n;
      if(k==0)  {
        System.out.println(Arrays.toString(arr));
         return;
      }  
     reverse(arr,0,k-1);
     reverse(arr,k,n-1);
     reverse(arr,0,n-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void reverse(int[] arr,int st,int end){
        while(st<end){
            int temp=arr[st];
            arr[st]=arr[end];
            arr[end]=temp;
            st++;
            end--;
        }

    }
}
