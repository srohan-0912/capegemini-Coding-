import java.util.*;
public class charaCnt {
    public static void main(String[] args){
    
        // String str="aabbccccd";     --> o/p: a2b2c4d1
        Scanner sc=new Scanner(System.in);
        sc.nextLine(); // consume the leftover newline
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        int cnt = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                cnt++;
            } else {
                sb.append(str.charAt(i));
                sb.append(cnt);
                cnt = 1;
            }
        }
        sb.append(str.charAt(str.length() - 1));
        sb.append(cnt);
        System.out.println(sb.toString());
    }
    
}
