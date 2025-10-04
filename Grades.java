import java.util.Scanner;
import java.io.*; 

/**
 * Program Description
 * 1) String inFile and outFile created
 * 2) inFile assigned to method getInFile(), repeat with outFile assigned to getOutFile()
 * 3) processFile called with inFile and outFile
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 9/29/2025
 */
public class Grades{ 
    public static void main (String[] args) throws IOException{  //look how small main() is when we divide and conquer into (resusable) methods!  Only 4 lines!!!
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile, outFile);
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of the input file
     */
    public static String getInFile(){
        //create String var
        String fileName;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        
        fileName = keyboard.nextLine();
        File file = new File(fileName);
        
        while(!(file.exists()))
        {
            System.out.println("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        return fileName;
        }

    /**
     * Gets the name of the output file
     * <@return name of the output file
     */
    public static String getOutFile(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
        }
    
    /**
     * 1)creates variables
     * 2)while loop that checks each score
     * 3)while loop finds the max, min, inreases count by 1, adds each score to total, and finds 
     * the number of As, Bs, Cs, Ds, and Fs, runs for number != -1
     * 4)set increases by 1
     * 5)if no scores counted system prints "no grades to average"
     * 6)else prints about amount of As, Bs, Cs, Ds, Fs recieved, and the high and low scores
     * 7)calculates avg (total/count) and prints out the average
     * 8)closes files
     * 
     * @param inFileName what the user named the input file
     * @param outFileName what the user named the output file
     * @return the anount of As, Bs, Cs, Ds, Fs, the highest and lowest score, and the average of the scores
     */    
    public static void processFile(String inFileName, String outFileName) throws IOException
    {
        int number, As, Bs, Cs, Ds, Fs, min, max, total, count, set;
        double avg;
        
        File file = new File(inFileName);
        Scanner inputFile = new Scanner(file);
        
        PrintWriter outputFile = new PrintWriter(outFileName);
        set = 1;
        while (inputFile.hasNextLine())
        {
            As=Bs=Cs=Ds=Fs=count=0;
            avg = 0.0;
            number = inputFile.nextInt();
            min=max=number;
            total=count=0;
            
            while (number != -1)
            {
                if(number < min)
                {
                    min = number;
                }
                if(number >  max)
                {
                    max = number;
                }
                count++;
                total += number;
                    if(number>=90)
                {
                    As++;
                }
                else if(number >=80)
                {
                    Bs++;
                }
                else if(number >=70)
                {
                    Cs++;
                }
                else if(number >=60)
                {
                    Ds++;
                }
                else
                {
                    Fs++;
                }
                number = inputFile.nextInt();
            }
            outputFile.println("Set " + set + " of grades calculated");
            set++;
            if(count == 0)
            {
                count = 0;
                outputFile.println("No grades to average");
                outputFile.println("");
            }
            else
            {
                outputFile.println("Number of As: " + As);
                outputFile.println("Number of Bs: " + Bs);
                outputFile.println("Number of Cs: " + Cs);
                outputFile.println("Number of Ds: " + Ds);
                outputFile.println("Number of Fs: " + Fs);
                outputFile.println("The high score was: " + max);
                outputFile.println("The low score was: " + min);
                
                avg = (double) total / count;
                outputFile.printf("The avg score was: %.1f\n", avg);
                outputFile.println("");
            }
        }
        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at, output.txt");
        outputFile.close();
        inputFile.close();
        }
    }