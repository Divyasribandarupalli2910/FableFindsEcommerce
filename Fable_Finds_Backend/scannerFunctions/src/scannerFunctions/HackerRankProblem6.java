package scannerFunctions;

import java.util.Scanner;

public class HackerRankProblem6 {
	/*
	 * check why ^ symbol is used?
	 * i thought ^ is for power but it is not. for power we must use Math.pow function
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        for(int i=0;i<t;i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            int num=a;
            for(int j=0;j<n;j++){
            	int x=(int) Math.pow(2, j);
               num=num+b*x; 
               System.out.print(num+" ");
            }
            System.out.println();
            
        }
        in.close();

	}

}
