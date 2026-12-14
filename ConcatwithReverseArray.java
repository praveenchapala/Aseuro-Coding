import java.util.*;
class Main{
    public int[] concatwithreverse(int nums[]){
        int n=nums.length;
        int result[]=new int[2*n];
        for(int i=0;i<n;i++){
            result[i]+=nums[i];
        }
        for(int i=0;i<n;i++){
            result[n+i]+=nums[n-1-i];
        }
        return result;
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=scanner.nextInt();
        }
        Main obj=new Main();
        int result[]=obj.concatwithreverse(nums);
    System.out.println(Arrays.toString(result));
    }
}
