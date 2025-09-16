import java.util.Arrays;

class main {
    public static void main(String[] args) {
        int[] arr={1,1,2,3,2,4,3};
        int[] a=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            a[arr[i]]++;
        }
        for(int j=0;j<arr.length;j++){
            if(a[j]>=1){
                System.out.println(j+"->"+a[j]);
            }
        }

    }
    
}
