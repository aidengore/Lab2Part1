
/**
 * This is my second Java app. It prints Lab2Part1Imprecison to the console.
 *
 * @author Aiden Haimovitch-Gore, ahaimovitchgore.student.sdccd.edu
 * @version v1.0
 * @since 08/28/2025
 */ 
public class Lab2Part1Imprecision 
{
    public static void main(String[] args) {
    double x = 12345.6789e200; 
    double y = 1/x; 
    double z = x*y;
    double result = 1-z;
    System.out.println("The value of x is:" + x);
    System.out.println("The value of y is:" + y);
    System.out.println("The value of z (x*y) is:" + z);
    System.out.println("The value of 1 - z is:" + result);
    
    }
}