package scannerFunctions;

import java.util.Scanner;

public class HackerRankProblem4 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++){
            sc.hasNext();
            String s1=sc.next();
            int x=sc.nextInt();
            System.out.print(s1);
            int n= s1.length();
            for(int j=0; j<15-n; j++){
                System.out.print(" ");
            }
            if(x<9){
                System.out.println("00"+x);
                
            }else if(x>9 && x<99){
                System.out.println("0"+x);
            }else{
                System.out.println(x);
            }
            
        }
        System.out.println("================================");


	}

}
