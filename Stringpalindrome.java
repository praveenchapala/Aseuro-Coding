import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String input=scanner.nextLine();
        String reversed=new StringBuilder(input).reverse().toString();
        if(input.equals(reversed)){
            System.out.println("String is palindrome");
        }else{
            System.out.println("String is not a palindrome");
        }
    }
}
