import java.util.Scanner;
public class cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int cube = num * num*num;
        System.out.println("cube of " + num + " is: " + cube);
    }
}