//Move the array to the left 

import java.util.Arrays;

public class shiftArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };     // move array to the left one time
       int temp=arr[0];
       for(int i=0;i<=arr.length-2;i++){
        arr[i]=arr[i+1];
       }
       arr[arr.length-1]=temp;
        System.out.println(Arrays.toString(arr));
    }
}
