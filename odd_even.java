import java.util.Scanner;
class odd_even{
    public static void main(String arr[]){
        int a,b;
        Scanner obj=new Scanner(System.in);
        a=obj.nextInt();
       // b=obj.nextInt();
        if (a%2==0){
            System.out.println("even");
        }
        else System.out.println("odd");
    }
}
