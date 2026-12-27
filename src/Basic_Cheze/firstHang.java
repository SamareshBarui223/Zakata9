package Basic_Cheze;

import java.util.Scanner;

public class firstHang {
    void main() {
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sb.nextInt();
        if(n%2 == 0) System.out.println("Even Number");
        if(n%2 == 1) System.out.println("Odd Number");
    }
}