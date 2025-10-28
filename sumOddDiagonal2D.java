// A 2-D array (matrix) with m rows and n columns.
// You have to add up all the odd numbers that are present on the main diagonal of the matrix. (The main diagonal means elements where row index column index, i.e. top-left to bottom-right.)
// Return the sum.
// Example 1
// Matrix:
// 1 2 3
// 4 5 6
// 7 8 9
// Main diagonal = 1, 5, 9
// Odd ones all three are odd = 1 + 5 + 9 = 15
// Example 2
// Matrix:
// 10 20 30
// 40 51 60
// 70 80 81
// Main diagonal 10,51, 81
// Odd ones 51 and 81 + sum = 51 + 81 = 132
// So the question is: "Find sum of all odd numbers in the main diagonal."


public class sumOddDiagonal2D {
    public static void main(String[] args) {
        int[][] arr={{10,20,30},{40,51,60},{70,80,81}};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(i==j && arr[i][j]%2!=0){
                    sum+=arr[i][j];
                }
            }
        }
        System.out.println(sum);
    }
}
