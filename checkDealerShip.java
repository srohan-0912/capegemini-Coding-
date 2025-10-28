// Problem Statement –
// A function is there which tells how many dealerships there are and the total number of cars in each dealership.
// Your job is to calculate how many tyres would be there in each dealership.
// Input
// 3 
// 4 2
// 4 0
// 1 2

// Output
// 20
// 16
// 8

// There are total 3 dealerships
// dealerships1 contains 4 cars and 2 bikes
// dealerships2 contains 4 cars and 0 bikes
// dealerships3 contains 1 cars and 2 bikes
// Total number of tyres in dealerships1  is (4 x 4) + (2 x 2) = 20
// Total number of tyres in dealerships2 is (4 x 4) + (0 x 2) = 16
// Total number of tyres in dealerships3 is (1 x 4) + (2 x 2) = 8



import java.util.*;
public class checkDealerShip {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter size:");
        int size=sc.nextInt();
        int[] car=new int[size];
        int[] bike=new int[size];
        System.out.println("Enter elements:");
        for(int i=0;i<size;i++){
            car[i]=sc.nextInt();
            bike[i]=sc.nextInt();
        }
       
        for(int i=0;i<size;i++){
          int sum=(car[i]*4)+(bike[i]*2);
          System.out.println(sum);
        }
        
        

    }
}
