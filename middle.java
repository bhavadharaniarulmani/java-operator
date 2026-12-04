import java.util.Scanner;
public class middle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-digit Number:");
        int num = sc.nextInt();
        int middledigit = (num /10) %10;
        System.out.println("middle digit of " + num + " is : " + middledigit);
    }
}