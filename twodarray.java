import java.util.*;
public class twodarray {

    public static void main(String[] args) {
        int m , n, sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows:");
        m = sc.nextInt();
        System.out.print("Enter the number of columns:");
        n = sc.nextInt();
        int arr[][] = new int [m][n];
        int arr1[][] = new int [m][n];
        System.out.println("Enter the data of array-1:");
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

          System.out.println("Enter the data of array-2:");
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        


            System.out.println("Sum of two arrays is:");
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){

               
            }
          

           
        }








       
        sc.close();



    }







    
}
