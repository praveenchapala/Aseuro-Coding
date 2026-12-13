public class Main{
    public static void main(String args[]){
        System.out.println("Inside main 1");
        main(10);
        main("java");
        main(20,30);
    }
    public static void main(int a){
        System.out.println(a);
    }
    public static void main(String b){
        System.out.println(b);
    }
    public static void main(int a,int b){
        System.out.println(a+b);
    }
}
