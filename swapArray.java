//Write a method arrayReverse that reverses the elements of an array in place. I
// Example:
// Input: [4,2,8,6] Output: [6,8,2,4]
// Input: [11,20,17] Output: [17,20,11]
// So first element swaps with last, second with second-last, etc.

import java.util.Arrays;
import java.util.Scanner;
public class swapArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(swap(arr)));
    }
    public static int[] swap(int[] arr){
        int st=0;
        int end=arr.length-1;
        while(st<end){
            int temp=arr[st];
            arr[st]=arr[end];
            arr[end]=temp;
            st++;
            end--;
        }
        return arr;
    }
}
