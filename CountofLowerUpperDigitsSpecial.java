// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String str= scanner.next();
        int lowercasecount=0;
        int uppercasecount=0;
        int digitscount=0;
        int spclcount=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch>='a' && ch<='z'){
                lowercasecount++;
            }else if(ch>='A' && ch<='Z'){
                uppercasecount++;
            }else if(ch>='0' && ch<='9'){
                digitscount++;
            }else{
                spclcount++;
            }
        }
        System.out.println("LowerCaseCount:"+lowercasecount);
        System.out.println("UppercaseCount:"+uppercasecount);
        System.out.println("digitscount:"+digitscount);
        System.out.println("Specialcharactercount:"+spclcount);
    }
}
