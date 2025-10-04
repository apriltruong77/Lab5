import java.util.Scanner;

/**
 * Program Description
 * 1)Creates double distance and in numOfSecs
 * 2)numOfSecs assigned to user input
 * 3)calls getDistance to calculate distance
 * 4)for every second, display seconds and it's given distance
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 9/29/2025
 */

public class FallingDistance{ 
    public static final double ACCELERATION = 9.8;  
    public static void main (String[] args) {
        //var section
        double distance;
        int numOfSecs;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt();
        System.out.println("");
        
        System.out.println("Time(secs)\tDistance(m)");
        System.out.println("==========\t===========");

        for (int i = 1; i<numOfSecs+1; i++)
        {
            distance = getDistance(i);
            System.out.printf(i + "\t\t%.1f"+ "\n", distance);
            
        }
    } //end main
    /**
     * The getDistance method caculates the distance at an amount of seconds
     * @param seconds The number of seconds from 1-numOfSecs at a time
     * @return Distance value
     */
    
    public static double getDistance(int seconds)
    {
        return 0.5*ACCELERATION*Math.pow(seconds,2);
    }
}//end class