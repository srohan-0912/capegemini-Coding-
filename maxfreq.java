// You’re given an array of integers, print the number of times each integer has occurred in the array.
// Example
// Input :
// 10
// 1 2 3 3 4 1 4 5 1 2
// Output :
// 1 occurs 3 times
// 2 occurs 2 times
// 3 occurs 2 times
// 4 occurs 2 times
// 5 occurs 1 times

import java.util.*;
public class maxfreq {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("size:");
        int size=sc.nextInt();
        System.out.println("Enter the  element:");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int cnt=1;
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                cnt++;
            }
            else{
                System.out.println(arr[i]+" "+"occurs"+" "+cnt+" "+"times");
                cnt=1;;
            }
        }
        System.out.println(arr[arr.length-1]+" "+"occurs"+" "+cnt+" "+"times");


     //USING HASHMAP 
    //  TC AND SC ->O(N)

    //      Map<Integer,Integer> map=new HashMap<>(); 
    //    for(int num:arr){
    //     map.put(num,map.getOrDefault(num,0)+1);
    //    }
    //    for(Map.Entry<Integer,Integer> entry:map.entrySet()){
    //     System.out.println(entry.getKey()+" "+"occurs"+" "+entry.getValue()+" "+"times");
    //    }
        }
}
