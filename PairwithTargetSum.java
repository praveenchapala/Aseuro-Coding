import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int left=0;
        int right=arr.length-1;
        int target=scanner.nextInt();
        while(left<right){
            int currsum=arr[left]+arr[right];
            if(currsum==target){
                System.out.println(arr[left]+" "+arr[right]);
                return;
            }else if(currsum<target){
                left++;
            }else{
                right--;
            }
        }
        System.out.println(-1);
    }
}
