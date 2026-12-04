import java.util.Scanner;
public class diiference{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int a = sc.nextInt();
        System.out.println("Enter second Number:");
        int b = sc.nextInt();
        int diff = a - b;
        System.out.println("Sum of " + a + " and " + b + " is: " + diff);
    }
}