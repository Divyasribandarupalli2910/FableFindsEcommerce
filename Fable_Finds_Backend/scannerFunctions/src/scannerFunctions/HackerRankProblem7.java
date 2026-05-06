package scannerFunctions;

import java.util.Scanner;

public class HackerRankProblem7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        /*
         * i solved it this way but chat gpt has suggested easy way to do it
         *  Scanner sc = new Scanner(System.in);
        
        try {
            long x = sc.nextLong();
            System.out.println(x + " can be fitted in:");

            // Check for byte
            if (x >= Byte.MIN_VALUE && x <= Byte.MAX_VALUE) {
                System.out.println("* byte");
            }
            // Check for short
            if (x >= Short.MIN_VALUE && x <= Short.MAX_VALUE) {
                System.out.println("* short");
            }
            // Check for int
            if (x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE) {
                System.out.println("* int");
            }
            // Check for long
            if (x >= Long.MIN_VALUE && x <= Long.MAX_VALUE) {
                System.out.println("* long");
            }
        } catch (Exception e) {
            System.out.println(sc.next() + " can't be fitted anywhere.");
        }
 -----------------------------------------------------------------------------------------------       
        3. Why x <= (long) (Math.pow(2, 63) - 1) Works

When you subtract 1 from Math.pow(2, 63) before casting:

Math.pow(2, 63) - 1 becomes 9223372036854775807.0, which is exactly 9223372036854775807 (a valid long value).

So, x <= (long) (Math.pow(2, 63) - 1) works perfectly because the result after subtraction is now exactly representable as a long.

4. Why x < (long) Math.pow(2, 63) Doesn't Work

When you directly cast (long) Math.pow(2, 63) without subtracting 1, the value of Math.pow(2, 63) (which is 9223372036854775808.0) is truncated to 9223372036854775808 when cast to long.

However, 9223372036854775808 is outside the valid range of a long (since Long.MAX_VALUE is 9223372036854775807).

So, when you use x < (long) Math.pow(2, 63), the cast to long effectively gives you 9223372036854775808, which is one value beyond the maximum long. As a result, the check x < 9223372036854775808 fails for values that should be valid, such as 9223372036854775807.
 --------------------------------------------------------------------------------------------------------------------
         */
        for(int i=0;i<t;i++)
        {

            try
            {
                long x=sc.nextLong();
                System.out.println(x+" can be fitted in:");
                if(x>=-128 && x<=127)System.out.println("* byte");
                if(x>=-32768 && x<=32767)System.out.println("* short");
                if(x>=(int) -(Math.pow(2,31)) && x<=(int) (Math.pow(2, 31)-1))System.out.println("* int");
                if(x>=(long) -(Math.pow(2,63)) && x<=(long) (Math.pow(2, 63)-1))System.out.println("* long");
            }
            catch(Exception e)
            {
                System.out.println(sc.next()+" can't be fitted anywhere.");
            }

        }

	}

}
