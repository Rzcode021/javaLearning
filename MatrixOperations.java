import java.util.Scanner;

public class MatrixOperations {

    
    static void inputMatrix(int[][] mat, int r, int c, Scanner sc) {
        System.out.println("Enter elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
    }

    static void printMatrix(int[][] mat, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

   
    static void addMatrix(int[][] a, int[][] b, int r, int c) {
        int[][] sum = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Result of Addition:");
        printMatrix(sum, r, c);
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n====== Matrix Operations Menu ======");
            System.out.println("1. Addition");      
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter rows and columns: ");
                    int r = sc.nextInt();
                    int c = sc.nextInt();
                    int[][] a = new int[r][c];
                    int[][] b = new int[r][c];
                    System.out.println("Enter Matrix A:");
                    inputMatrix(a, r, c, sc);
                    System.out.println("Enter Matrix B:");
                    inputMatrix(b, r, c, sc);
                    addMatrix(a, b, r, c);
                    break;

                case 2:
                    System.out.print("Enter rows & columns of Matrix A: ");
                    int r1 = sc.nextInt();
                    int c1 = sc.nextInt();
                    System.out.print("Enter rows & columns of Matrix B: ");
                    int r2 = sc.nextInt();
                    int c2 = sc.nextInt();
                    int[][] x = new int[r1][c1];
                    int[][] y = new int[r2][c2];
                    System.out.println("Enter Matrix A:");
                    inputMatrix(x, r1, c1, sc);
                    System.out.println("Enter Matrix B:");
                    inputMatrix(y, r2, c2, sc);
                    multiplyMatrix(x, y, r1, c1, r2, c2);
                    break;

                case 3:
                    System.out.print("Enter rows and columns: ");
                    int rT = sc.nextInt();
                    int cT = sc.nextInt();
                    int[][] t = new int[rT][cT];
                    inputMatrix(t, rT, cT, sc);
                    transposeMatrix(t, rT, cT);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
