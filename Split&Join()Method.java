// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence=scanner.nextLine();
        String words[]=sentence.split(" "); // this split()method is used to split the sentence by words at the specified character in the split method 
        //here sentence we are taking and splitting it by words of array by using split() method and printing it using the for loop
        for(int i=0;i<words.length;i++){
            System.out.println(words[i]);
        }
        String joined=String.join("-",words); //"-" this is delimiter used to seperate the sentence by this delimiter  and this join method() is used to join the array of words into single string using String class and join method 
        System.out.println(joined);
    }
}
