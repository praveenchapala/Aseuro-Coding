import java.util.*;
import java.util.regex.Pattern;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String regex=scanner.nextLine();
        try{
            Pattern.compile(regex);
            System.out.println("The pattern '"+regex+"'is valid");
        }catch(Exception e){
            System.out.println("The Pattern is'"+regex+"' is not valid");
        }
    }
}
