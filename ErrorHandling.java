import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ErrorHandling {

    public static void main(String[] args) {

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);

        try {
            // This thing reads only one character.
            System.out.print("Enter some characters:");
            int answer = bf.read();
            System.out.println("The read character is "+ Character.toChars(answer)[0]);


            Scanner sc  = new Scanner(System.in);
            System.out.println("Enter values for the Scanner class");
            int userValue = sc.nextInt(10);
            System.out.println("The user value is"  + userValue);
            sc.close();


        }
        catch(IllegalArgumentException iae){
            System.out.println("Illegal Argument exception occured" + iae);
        }
         catch (IOException e) {
            e.printStackTrace();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}