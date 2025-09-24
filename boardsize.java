import java.util.Scanner;

public class boardsize {
  public static void main (String args[]){
    
    float result = 0;
    
    Scanner sc =  new Scanner(System.in);
    System.out.print("Enter the height (inch) of the board: ");
    float h = sc.nextInt();
    System.out.print("Enter the weight (inch) of the board: ");
    float w = sc.nextInt();
    System.out.print("Enter the price per s.feet of the board: ");
    float price = sc.nextInt();
    
    result = (((h * w)/144)*price);
    System.out.println("The price of the board is: " + result);
    
    sc.close();
  }
}