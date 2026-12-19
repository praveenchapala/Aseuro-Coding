import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int number=scanner.nextInt();
        boolean prime=number>1;
        for(int i=2;i<Math.sqrt(number);i++){ //number/i can also be used for safe way of checking square root boundary of a number
            if(number%i==0){
                prime=false;
                break;
            }
        }
        System.out.println(prime?"Prime":"Not Prime");
        
       
    }
}

// Leetcode 204

// Sieve of Eratosthenes algorithm.

class Solution {
    public int countPrimes(int n) {
        boolean notprime[]=new boolean[n];  //here initially the boolean array is false by default we will check all the prime numbers which are 
        //This creates a boolean array of size n.
        int count=0;
        if(n<2){
            return 0;
        }
        for(int i=2;i<n;i++){
            if(notprime[i]==false){ //here we are checking the prime numbers against false values so count is increased 
                count++;
            }
            //- false means we have not marked the number as non-prime.
// - true means the number is known to be non-prime.
            for(int j=2;i*j<n;j++){ //this is the core logic of this algorithm we will check the multiples with true value if any mutliples are 
                notprime[i*j]=true;
            }
        }
        
        return count;
    }
    
}
