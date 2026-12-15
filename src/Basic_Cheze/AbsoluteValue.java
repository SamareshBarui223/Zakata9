package Basic_Cheze;

import java.util.Scanner;

public class AbsoluteValue {
    void main(){
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sb.nextInt();
        if(n < 0)n = -n;
        System.out.println(n);
    }
}
