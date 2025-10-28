// Input :
// hello world
// l
// Output :
// heLLo worLd
import java.util.*;
public class changeltoUpperCase {
    public static void main(String[] args) {
        // String str="hello world";
        // char c='l';
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        char c=sc.next().charAt(0);
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == c){
              sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
        }
    }
