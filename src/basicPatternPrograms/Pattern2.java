package basicPatternPrograms;

import java.util.Scanner;

public class Pattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number of Rows of Pyramid:");
		int n=sc.nextInt();

		for(int i=1;i<=n;i++) {
			//For Printing the spaces
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
		    //For Printing the Numbers
			for(int k=1;k<=i;k++) {
				System.out.print(k+" ");
			}
			System.out.println();
		}
		
		sc.close();

	}

}
