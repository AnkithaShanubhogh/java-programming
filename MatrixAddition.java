// Develop a java program to add two matrices of order N*N where N is read from command line.
import java.util.Scanner;       //importing the Scanner class from java.util package to read the input from the user
public class MatrixAddition{
	public static void main(String[] args){   //main method is the entry point of the program, it takes an array of strings as command line arguments :: args-> refers to the command line arguments passed to the program when it is executed
		if(args.length==0){
			System.out.println("usage:java MatrixAddition<N>");    //prints usage if no command line argument is provided
			return;
		}
		int n=Integer.parseInt(args[0]);  //converts the command line argument to integer,parseInt() method is used to convert the string argument to integer,args[0] is the first command line argument which is the order of the matrix 
		int[][]a=new int[n][n];
		int[][]b=new int[n][n];
		int[][]c=new int[n][n];
		Scanner sc=new Scanner(System.in);     //Scanner class is used to read the input from the user
		System.out.println("Enter the elements of first matrix:");
		for(int i=0;i<n;i++)
			for(int j=0;j<n;j++)
				a[i][j]=sc.nextInt();
		System.out.println("Enter the elements of second matrix:");
		for(int i=0;i<n;i++)
			for(int j=0;j<n;j++)
				b[i][j]=sc.nextInt();
		for(int i=0;i<n;i++)
			for(int j=0;j<n;j++)
				c[i][j]=a[i][j]+b[i][j];
		System.out.println("Sum of the two matrices");
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++)
				System.out.print(c[i][j]+"\t");
				System.out.println();
		}
	}
} 