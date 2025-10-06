import java.util.Scanner;

/**
 * This program calculates the falling distance of an object for each second
 * up to a user-specified number of seconds. It uses the physics formula
 * d=0.5 * g * t^2 where g is acceleration due to gravity
 * 
 * @author Nathan Barno
 * @version v1.0
 * @since 10/05/25
 */
public class FallingDistance {
 public static final double ACCELERATION = 9.8;
 public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Please enter how many seconds to compute: ");
        int numOfSecs = keyboard.nextInt();
        
        System.out.println("Time(secs)\tDistance(m)");
        System.out.println("==========\t===========");
        
        for (int second = 1; second <= numOfSecs; second++) {
            double distance = getDistance(second);
            System.out.printf("%d\t\t%.1f%n", second, distance);
        }
        
        keyboard.close();
    }
     /**
     * This method calculates the falling distance of an object for a given time.
     * It uses the physics formula: distance = 0.5 * acceleration * time^2
     * 
     * @param seconds The time in seconds for which to calculate the falling distance
     * @return The falling distance in meters
     */
    public static double getDistance(int seconds) {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
}