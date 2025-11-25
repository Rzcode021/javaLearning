import java.util.*;
public class array {

    public static void main(String[] args){
        int n;
        int sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<n; i++){
            sum = sum + arr[i];
        }
        System.out.println("Sum of the array is:"+sum);
        sc.close();
    }
    
}
