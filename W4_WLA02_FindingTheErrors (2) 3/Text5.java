import java.util.Scanner;

public class Text5 {

  public static void main(String[] args){
    Scanner scnr = new Scanner(System.in);
    String one = "Hello, ";  // Initialize 'one' with a string value
    String two = scnr.nextLine();  // Read input from the user
    System.out.println(one + two);  // Concatenate 'one' and 'two' and print the result
  }

}