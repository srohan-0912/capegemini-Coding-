// ip:-1,2,3
//     4,5,6
//     7,8,9

// op;- 1,2,3,6,9,8,7,4,5

import java.util.*;
public class matrix2D {
    public static void main(String[] args) {
        // int[][] matrix={{1,2,3},{4,5,6},{7,8,9}};
        // int n=matrix.length;
        // int m=matrix[0].length;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][] matrix=new int[n][m];
        for(int i=0;i<n;i++){
           for(int j=0;j<m;j++){
                matrix[i][j]=sc.nextInt();
           }
        }
        int top=0;
        int bottom=n-1;
        int left=0;
        int right=m-1;
       ArrayList<Integer> ans=new ArrayList<>();
        while(top<=bottom && left<=right){
             for(int i=left;i<=right;i++){
                ans.add(matrix[top][i]);
            }
            top++;
           for(int i=top;i<=bottom;i++){
                ans.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }
       System.out.println(ans);
    }
}
