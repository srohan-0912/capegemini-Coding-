
import java.util.*;
public class reverseString {
    public static void main(String[] args) {
        String str="Hello World";
        //  String ans="";
        //  for(int i=str.length()-1;i>=0;i--){
        //     ans+=str.charAt(i);
        //  }
        //  System.out.println(ans);

        char[] ans=str.toCharArray();
        int st=0;
        int end=str.length()-1;
        while(st<end){
            char temp=ans[st];
            ans[st]=ans[end];
            ans[end]=temp;
            st++;
            end--;
        }
        System.out.println(ans);
    }
}
