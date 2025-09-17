// number. Write a function countDigits(int num) that returns the remainder when the given number is divided by the number of digits in that
// That is: result = (number) % (number_of_digits_in_number).
// Examples:
// Input 782 digits 3782 % 3=2 → return 2.
// Input 21340 digits 521340 % 5=0 return 0.
import java.util.*;
public class countDigit {
    public static void main(String[] args) {
        // int a= 21340;
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int num=a;
        int cnt=0;
        while(a!=0){
            int rem=a%10;
            cnt++;
            a/=10;
        }
        int res=num%cnt;
        System.out.println(res);
    }
}
