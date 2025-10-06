import java.util.Scanner;
/**
 * This program tests whether a user-entered number is prime or not.
 * It uses an efficient algorithm that only tests divisors up to the
 * square root of the number. The program allows the user to test
 * multiple numbers in a single session.
 * @author Nathan Barno
 * @version v1.0
 * @since 10/05/25
 */
public class Prime {
    public static void main(String[] args) {
        boolean isPrime;
        int number;
        String playAgain;
        
        do {
            Scanner keyboard = new Scanner(System.in);
            System.out.print("Enter a whole number > 2 (ie 19) to test if prime: ");
            number = keyboard.nextInt();
            
            isPrime = testForPrime(number);
            
            if (isPrime) {
                System.out.println(number + " is prime.");
            } else {
                System.out.println(number + " is not prime.");
            }
            
            System.out.print("Enter yes to test another number, no to quit: ");
            playAgain = keyboard.next();
            
        } while (playAgain.equalsIgnoreCase("yes"));
    }
    
    /**
     * This method tests whether a given number is prime by checking
     * if it has any divisors other than 1 and itself. It uses
     * an efficient algorithm that only tests divisors up to the square
     * root of the number.
     * 
     * @param inNumber The number to test for primality
     * @return true if the number is prime, false otherwise
     */
    public static boolean testForPrime(int inNumber) {
        int inNumberSqRt = (int)Math.sqrt(inNumber);
        boolean isPrimeMeth = true;
        
        for (int i = 2; isPrimeMeth && i <= inNumberSqRt; i++) {
            if (inNumber % i == 0) {
                isPrimeMeth = false;
            }
        }
        
        return isPrimeMeth;
    }
}