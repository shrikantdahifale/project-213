import java.util.Scanner;

public class Q05_ValidTriangle{
   public static void main(String[]args){
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter three angles of the triangle: ");
      double angle1 = sc.nextDouble();
      double angle2 = sc.nextDouble();
      double angle3 = sc.nextDouble();

      if ((angle1 > 0 && angle2 > 0 && angle3 > 0) && (angle1 + angle2 + angle3 ==180)){
        System.out.println("Valid Triangle");
      }else {
        System.out.println("Invalid Triangle");
      }
      sc.close();
    }

}