import java.util.*;
class Sum{
    public static void main(String[] args){

    
    int x,y,z,average;
    
    System.out.println("Enter the values:");
    Scanner sc = new Scanner(System.in);
    x=sc.nextInt();
    y=sc.nextInt();
    z=sc.nextInt();
    average=(x+y+z)/3;
    float f= (float)average;
    System.out.println("The average is:"+ f);

  
    sc.close();
}
}