// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String str= scanner.nextLine();
        int vowel=0;
        int consonants=0;
        for(int i=0;i<str.length()-1;i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vowel++;
            }else{
                consonants++;
            }
            
        }
        System.out.println("Vowels Count:"+vowel);
        System.out.println("Consonants Count:"+consonants);
        
    }
}
