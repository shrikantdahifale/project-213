import java.util.Scanner;
public class Q01_EvenOdd{
public static void main(String[]args){
Scanner sc = new Scanner (System.in);
System.out.print("Enter an integer: ");
int n = sc.nextInt();
if (n% 2==0){System.out.println("Even");}
else{
    System.out.print("Odd");
}
sc.close();
}
}

