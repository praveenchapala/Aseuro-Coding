import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        int positions=scanner.nextInt();
        String direction=scanner.next();
        int length=str.length();
        positions=positions%length;
        String result="";
        if(direction.equalsIgnoreCase("Left")){
            result+=str.substring(positions)+str.substring(0,positions);
        }else if(direction.equalsIgnoreCase("Right")){
            result+=str.substring(length-positions)+str.substring(0,length-positions);
        }else{
            System.out.println("Invalid Positions");
            return;
        }
        System.out.println("Rotated array is:"+result);
    }
    
}
