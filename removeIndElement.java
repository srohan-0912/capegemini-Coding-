// Write a method removeElement that removes the element at a given index from an array and then prints the remaining elements space-separated.
// Example:
// Input: size=9, index=3, inputList=[1,2,3,4,5,6,7,8,9]
// Output: 1 2 3 5 6 7 8 9 (the element at index 3, which is 4, is removed).
// Input: size 6, index=10, inputList=[11, 23, 12,34,54,32] Index is out of range print the full array unchanged.

import java.util.*;
public class removeIndElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the  element:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the index element to remove:");
        int tar=sc.nextInt();
        remove(arr,tar);
    }
    public static void remove(int[] arr,int tar){
        int[] a=new int[arr.length-1];
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(i == tar){
                continue;
            }
            else{
              a[j++]=arr[i];
            }
        }
        System.out.println(Arrays.toString(a));
        
    }
}
