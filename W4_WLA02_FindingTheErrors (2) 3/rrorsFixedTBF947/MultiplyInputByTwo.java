import java.util.Scanner; // Added missing import

public class MultiplyInputByTwo {  // Fixed 'Public' to 'public'

  public static void main(String[] args) {  // Fixed method signature
    Scanner scnr = new Scanner(System.in);  // Fixed 'System.IN' to 'System.in'
    int a = scnr.nextInt();  // Fixed 'scnr.nextInt' to 'scnr.nextInt()'
    System.out.println(a);


  }
}