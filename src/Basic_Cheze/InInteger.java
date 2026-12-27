package Basic_Cheze;

import java.util.Scanner;

public class InInteger {
    void main(){
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        double n = sb.nextDouble();
       if(n-(int)n == 0) System.out.println("Is an Integer.");
       else System.out.println("Not an Integer.");
    }
}
