// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input=scanner.nextLine();
        char ch=scanner.next().charAt(0);
        char charr[]=input.toCharArray();
        int count=0;
        for(int i=0;i<charr.length;i++){
            if(ch==charr[i]){
                count++;
            }
        }
        System.out.println(count);
        
    }
}
