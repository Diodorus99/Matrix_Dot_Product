import java.util.Scanner;

public class MatrixDotProduct 
  {
  public static void main(String[] args) 
  {
    Scanner scanner = new Scanner(System.in);

    // Prompt for dimensions of matrix a
    System.out.print("Enter the number of rows for matrix a: ");
    int rowsA = scanner.nextInt();
    System.out.print("Enter the number of columns for matrix a: ");
    int colsA = scanner.nextInt();

    // Create matrix a
    double[][] a = new double[rowsA][colsA];
    System.out.println("Enter the elements of matrix a:");
    for (int i = 0; i < rowsA; i++) 
    {
      for (int j = 0; j < colsA; j++) 
      {
        a[i][j] = scanner.nextDouble();
      }
    }

    // Prompt for dimensions of matrix b
    System.out.print("Enter the number of rows for matrix b: ");
    int rowsB = scanner.nextInt();
    System.out.print("Enter the number of columns for matrix b: ");
    int colsB = scanner.nextInt();

    // Check if multiplication is possible (cols of a must equal rows of b)
    if (colsA != rowsB)
    {
      System.out.println("Error: Dot product requires number of columns of matrix a to be equal to number of rows of matrix b.");
      return;
    }

    // Create matrix b
    double[][] b = new double[rowsB][colsB];
    System.out.println("Enter the elements of matrix b:");
    for (int i = 0; i < rowsB; i++) 
    {
      for (int j = 0; j < colsB; j++) 
      {
        b[i][j] = scanner.nextDouble();
      }
    }

    // Create result matrix c
    double[][] c = new double[rowsA][colsB];

    // Perform matrix multiplication
    for (int i = 0; i < rowsA; i++)
    {
      for (int j = 0; j < colsB; j++) 
      {
        c[i][j] = 0.0;
        for (int n = 0; n < colsA; n++) 
        {
          c[i][j] += a[i][n] * b[n][j];
        }
      }
    }

    // Print the result matrix
    System.out.println("Result of the dot product (Matrix c):");
    for (int i = 0; i < rowsA; i++) 
    {
      for (int j = 0; j < colsB; j++) 
      {
        System.out.print(c[i][j] + " ");
      }
      System.out.println();
    }
    scanner.close();
  }
}
