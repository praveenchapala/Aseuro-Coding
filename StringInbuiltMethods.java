import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String s1="Welcome to Kodnest";
        System.out.println(s1);
        System.out.println(s1.toLowerCase());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.trim());
        System.out.println(s1.charAt(3));
        System.out.println(s1.indexOf('K'));
        System.out.println(s1.substring(5));
        System.out.println(s1.substring(3,9));
        System.out.println(s1.replace('e','z'));
        System.out.println(s1.length());
        System.out.println(s1.concat("ABC"));
    }
}
