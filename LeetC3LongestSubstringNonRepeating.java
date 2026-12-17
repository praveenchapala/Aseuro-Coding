import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        int lastseen[]=new int[256];
        for(int i=0;i<256;i++){
            lastseen[i]=-1;
        }
        int left=0;
        int maxlength=0;
        for(int right=0;right<str.length();right++){
            char ch=str.charAt(right);
            if(lastseen[ch]>=left){
                left=lastseen[ch]+1;
            }
            lastseen[ch]=right;
            int length=right-left+1;
            if(length>maxlength){
                maxlength=length;
            }
        }
        System.out.println(maxlength);
    }
}


//leetcode Version 

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int lastseen[]=new int[256];
        for(int i=0;i<256;i++){
            lastseen[i]=-1;
        }
        int left=0;
        int maxlength=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(lastseen[ch]>=left){
                left=lastseen[ch]+1;
            }
            lastseen[ch]=right;
            int length=right-left+1;
            if(length>maxlength){
                maxlength=length;
            }

        }
        return maxlength;
    }
}
