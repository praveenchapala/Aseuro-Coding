import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(i==0||str.charAt(i-1)==' '){
                result+=Character.toUpperCase(ch);
            }else{
                result+=Character.toLowerCase(ch);
            }
        }
        System.out.println(result);
    }
}
