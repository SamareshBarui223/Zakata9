package Basic_Cheze;

import java.util.Scanner;

public class ProfitLoss {
    void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cp: ");
        int cp =  sc.nextInt();
        System.out.print("Enter sp: ");
        int sp =  sc.nextInt();

        if(sp > cp) System.out.println("Profit is " + (sp - cp));
       if(cp > sp) System.out.println("Loss is " + (cp - sp));
       if(cp == sp) System.out.println("No profit no loss");
    }
}
