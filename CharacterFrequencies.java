import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        char arr[]=str.toCharArray();
        boolean visited[]=new boolean[arr.length];
        System.out.println("character frequencies:");
        for(int i=0;i<arr.length;i++){
            if(visited[i]){
                continue;
            }
            int count=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(arr[i]+":"+count);
        }
    }
}
