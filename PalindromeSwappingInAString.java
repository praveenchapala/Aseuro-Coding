import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner =new Scanner(System.in);
        String str=scanner.nextLine();
        int freq[]=new int[256];
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            freq[ch]++;
            }
        int oddcount=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]%2!=0){
                oddcount++;
            }
        }
        if(oddcount<=1){
            System.out.println("the string '"+str+"' can be rearranged to form a palindrome");
        }else{
            System.out.println("The string '"+str+"' cannot be rearranged to form a palindrome");
        }
        
    }
}
