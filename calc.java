import java.util.*;

public class calc{

    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
              System.out.print("Enter the first number:");
        float a = sc.nextInt();
        System.out.print("Enter the second number:");
        float b = sc.nextInt();
           System.out.print("Enter 1 for addition / 2 for subtraction/ 3 for multiply/ 4 for divide/ 5 for modulus:");
        int number = sc.nextInt();

        switch(number){
            case 1 : System.out.print("Addition is: " + (a+b));
             break;
             case 2: System.out.print("Subtraction is:" + (a-b));
             break;
             case 3: System.out.print("Multiplication is:" + (a*b));
             break;
             case 4: System.out.print("Division is:" + (a/b));
             break;
             case 5: System.out.print("Modulus is:" + (a%b));
             break;
             default : System.out.print("You enter the wront number");
        }
        sc.close();

    }
}