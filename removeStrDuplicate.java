// Question :
// Given a string s which may contain lowercase and uppercase characters.The task is to remove all duplicate characters from the string and find the resultant string.
// Note: The order of remaining characters in the output should be the same as in the original string.
// Input: s = hellottoo
// Output: helot
// Explanation: After removing duplicate characters such as o,t we bave string as "helot"

import java.util.*;
public class removeStrDuplicate {
    public static void main(String[] args) {
        // String str="abaabccd";          Output:abcd
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
        String str=sc.nextLine();
        remove(str);
    }
    
    public static void remove(String str){
       List<Character> list =new ArrayList<>();
       for(char c:str.toCharArray()){
        if(!list.contains(c)){
            list.add(c);
        }
       }
       StringBuilder sb=new StringBuilder();
       for(char s:list){
        sb.append(s);
       }
       System.out.println(sb.toString());
    }
}