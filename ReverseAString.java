
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String original=scanner.next();
        String rev="";
        for(int i=original.length()-1;i>=0;i--){
            rev+=original.charAt(i);
        }
        System.out.println("Original String is:"+original);
        System.out.println("Reversed String is:"+rev);
    }
}
