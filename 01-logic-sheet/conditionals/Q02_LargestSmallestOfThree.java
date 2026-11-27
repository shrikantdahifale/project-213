import java.util.Scanner;
public class Q02_LargestSmallestOfThree {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three integers: ");
       int a = sc.nextInt();
       int b = sc.nextInt();
       int c = sc.nextInt();

        int largest,smallest;
        //largest check
        if (a >= b && a >= c){
            largest = a ;
        }
        else if (b >= c){
            largest = b;
        }
        else {
            largest = c;
        }
        //smallest check
        if(a <=b && a <= c){
            smallest = a;
        }
        else if (b <= c){
            smallest = b;
        }
        else {smallest = c;
        }
        System.out.println("largest :" + largest);
        System.out.println("smallest:" +smallest);
        sc.close();
    }
} 