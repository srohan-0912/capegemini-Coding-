import java.util.*;
class a{
    public static void main(String[] args){
      String str="asf#zaf##d";
      // StringBuilder sb1=new StringBuilder();
      // StringBuilder sb2=new StringBuilder();
      // for(char c:str.toCharArray()){
      //   if(c=='#'){
      //     sb1.append(c);
      //   }
      //   else{
      //     sb2.append(c);
      //   }
         

      // }
      // System.out.println(sb1.append(sb2).toString());


      String ans="";
      for(char c:str.toCharArray()){
        if(c=='#'){
          ans+=c;
        }
      }
      for(char c:str.toCharArray()){
        if(c!='#'){
          ans+=c;
        }
         
      }
      System.out.println(ans);
    }
}