import java.util.*;
public class Main{
    static void reverse(int arr[],int left,int right){
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int k=scanner.nextInt();
        if(n>0){
            k=k%n;
            reverse(arr,0,k-1); // reverse the first element and second eleemnt
            reverse(arr,k,n-1); // reverse from k position to end of the array
            reverse(arr,0,n-1); //reverse an entire array
                
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }
}



//leetcode version

class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        reverse(nums,0,n-1); //reverse  an entire array
        reverse(nums,0,k-1); //reverse first k elements
        reverse(nums,k,n-1); //reverse remaining elements
        
    }
    //helper method to reverse the elemtn positions
    private void reverse(int nums[],int left,int right){
        while(left<right){
        int temp=nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
        left++;
        right--;
    }

}
}

// this problem is from leetcode platform where rotate an array to the right
    
