import java.util.Scanner;

/**
 * Program Description
 * 1) creates boolean isPrime, int number, and String playAgain
 * 2) do while loop (repeats body when user types "yes" to the system at the end)
 * 3) number assigned to input
 * 4) isPrime assigned to return of testForPrime
 * 5) if isPrime true, system prints out number is prime, else number is not prime
 * 6) systems asks to play again, playAgain set to user input, repeats loop if input equals "yes"
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 9/30/2025
 */
public class Prime{ 
    public static void main (String[] args) {
        boolean isPrime;
        int number;
        String playAgain;

        do
        {
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");

            Scanner keyboard = new Scanner(System.in);
            number = keyboard.nextInt();
            isPrime = testForPrime(number);
            
            if (isPrime)
            {
                System.out.println(number + " is prime");
            }
            else
            {
                System.out.println(number + " is not prime");
            }
     
            System.out.print("Enter yes to test another number, no to quit. ");
            playAgain = keyboard.next();
        }while (playAgain.equalsIgnoreCase("yes"));
    }//end main

    /**
     * The testForPrime method finds if a number is prime
     * @param inNumber The number a user inputs
     * @return Boolean value of isPrimeMeth
     */
    public static boolean testForPrime(int inNumber)
    {
        int inNumberSqRt = (int)Math.sqrt(inNumber);
        boolean isPrimeMeth = true;

        for(int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){ 
            if (inNumber%i == 0)
            {
                isPrimeMeth = false;
            }
        }
        return isPrimeMeth;
    }
}//end testForPrime
//end Prime