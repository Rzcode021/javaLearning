import java.util.*;

public class largest{

    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
              System.out.print("Enter the first number:");
        int a = sc.nextInt();
        System.out.print("Enter the second number:");
        int b = sc.nextInt();
           System.out.print("Enter the third number:");
        int c = sc.nextInt();

        if(a>b && a>c){
             System.out.println("A is the largest number:" + a);
        }else if(b>a && b>c ){
            System.out.println("B is the largest number:" + b);
        }else{
            System.out.println("C is the largest number:" + c);
        }
        sc.close();
    }
}