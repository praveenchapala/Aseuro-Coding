
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        String res="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                res=res+str.charAt(i);
            }
        }
        System.out.println("Original String:"+str);
        System.out.println("ModifiedString:"+res);
    }
}
