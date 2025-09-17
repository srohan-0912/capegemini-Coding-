//PATTERN
//I/P:-   num=5
//OP:-
// a
// ab 
// abc
// abcd
// abcde
import java.util.*;
public class printAlphabet {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter num:");
    int num=sc.nextInt();
    for(int i=1;i<=num;i++){
        char c='a';
        for(int j=1;j<=i;j++){
            System.out.print(c);
            c++;
        }
        System.out.println();
    }
}
}
