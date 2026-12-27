import java.util.*;
public class Main{
    public static void generatepermutations(String remaining,String current){
        if(remaining.isEmpty()){
            System.out.println(current);
            return;
        }
        for(int i=0;i<remaining.length();i++){
            char ch=remaining.charAt(i);
            String nextremaining=remaining.substring(0,i)+remaining.substring(i+1);
            generatepermutations(nextremaining,current+ch);
        }
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        generatepermutations(str,"");
    }
}
