import java.util.Scanner;
import java.io.*;
/**
 * This program reads grade data from an input file, processes the grades
 * to calculate statistics (A's, B's, C's, D's, F's, min, max, average),
 * and writes the results to an output file. It handles multiple sets of
 * grades separated by -1 sentinel values.
 * 
 * @author Nathan Barno
 * @version v1.0
 * @since 10/05/25
 */
public class Grades {
    
    public static void main(String[] args) throws IOException {
        String inFile, outFile;
        
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile, outFile);
    }
    
    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner
     * @throws IOException if there are file I/O errors
     */
    public static String getInFile() throws IOException {
        String fileName;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();
        
        File file = new File(fileName);
        
        while (!file.exists()) {
            System.out.println("The input file cannot be found.");
            System.out.print("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        
        return fileName;
    }
    
    /**
     * Uses Scanner to get and return output file name
     * @return name of output file from Scanner
     */
    public static String getOutFile() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file: ");
        return keyboard.nextLine();
    }
    
    /**
     * Processes the input file containing grades and writes statistics
     * to the output file. Calculates letter grade counts, min, max,
     * and average for each set of grades.
     * @param inFile The name of the input file containing grades
     * @param outFile The name of the output file to write results
     * @throws IOException if there are file I/O errors
     */
    public static void processFile(String inFile, String outFile) throws IOException {
        int number;
        int As, Bs, Cs, Ds, Fs, min, max;
        int total, count;
        double avg;
        int set = 1;
        
        File inputFile = new File(inFile);
        Scanner inStream = new Scanner(inputFile);
        PrintWriter outStream = new PrintWriter(outFile);
        
        while (inStream.hasNextLine()) {
            As = Bs = Cs = Ds = Fs = count = 0;
            avg = 0.0;
            number = inStream.nextInt();
            min = max = number;
            total = count = 0;
            
            while (number != -1) {
                if (number < min) {
                    min = number;
                }
                
                if (number > max) {
                    max = number;
                }
                
                count++;
                total += number;
                
                if (number >= 90) {
                    As++;
                } else if (number >= 80) {
                    Bs++;
                } else if (number >= 70) {
                    Cs++;
                } else if (number >= 60) {
                    Ds++;
                } else {
                    Fs++;
                }
                
                number = inStream.nextInt();
            }
            
            outStream.println("Set " + set + " of grades calculated");
            set++;
            
            if (count == 0) {
                outStream.println("No grades to average");
            } else {
                outStream.println("Number of As: " + As);
                outStream.println("Number of Bs: " + Bs);
                outStream.println("Number of Cs: " + Cs);
                outStream.println("Number of Ds: " + Ds);
                outStream.println("Number of Fs: " + Fs);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                avg = (double) total / count;
                outStream.printf("The avg score is: %.1f%n", avg);
            }
        }
        
        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at: " + outFile);
        
        inStream.close();
        outStream.close();
    }
}