public class maxfreq {
    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,2,4,6,6,5,5};
        int[] a=new int[100];
        for(int i=0;i<arr.length;i++){
            a[arr[i]]++;
        }
        int max=0;
        for(int i=0;i<a.length;i++){
            if(max<a[i]){
                max=a[i];
            }
    }
    for(int i=0;i<a.length;i++){
        if(a[i] == max){
             System.out.println(i); 
        }
    }
        }
}
