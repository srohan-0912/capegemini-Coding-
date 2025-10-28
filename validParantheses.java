//Valid Parantheses LC SUM
// 1-> String s="()";
// OP:-true
//2-> String s={()}
//    o/p true
//2-> String s="(()"
// output : flase

import java.util.*;
public class validParantheses {
    public static void main(String[] args) {
        // String s="(){[}]";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String:");
        String s=sc.nextLine();

         System.out.println(check(s));
    }
public static boolean check(String s){
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='('){
                st.push(')');
            }
            else if( c=='{'){
               st.push('}');
            }
            else if(c=='['){
                st.push(']');
            }
           else {
            if(st.isEmpty() || st.pop() != c){
                return false;
            }
           }
        } 
      return st.isEmpty();
       
     } 
    }

