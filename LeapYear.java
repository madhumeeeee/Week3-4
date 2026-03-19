import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year < 1582) {
            System.out.println("Enter year >= 1582");
        } else {
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0)
                        System.out.println("Leap Year (Method 1)");
                    else
                        System.out.println("Not a Leap Year (Method 1)");
                } else
                    System.out.println("Leap Year (Method 1)");
            } else
                System.out.println("Not a Leap Year (Method 1)");
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
                System.out.println("Leap Year (Method 2)");
            else
                System.out.println("Not a Leap Year (Method 2)");
        }
        sc.close();
    }
}
