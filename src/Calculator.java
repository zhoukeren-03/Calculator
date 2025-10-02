import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        //option, op1, op2
        int option = -1;
        int op1;
        int op2;
        Scanner userInput = new Scanner(System.in);
        while (option != 6) {
            System.out.println("Wählen Sie eine Operation: \n1) + \n2) - \n3) * \n4) / \n5) % \n6) Programm beenden.");
            option = userInput.nextInt();
            if (option >= 1 && option <= 5) {
                System.out.println("Ersten Operanden eingeben:");
                op1 = userInput.nextInt();
                System.out.println("Zweiten Operanden eingeben:");
                op2 = userInput.nextInt();
                switch (option) {
                    case 1:
                        System.out.println(op1 + op2);
                        break;
                    case 2:
                        System.out.println(op1 - op2);
                        break;
                    case 3:
                        System.out.println(op1 * op2);
                        break;
                    case 4:
                        if (op2 == 0) {
                            System.out.println("Fehler: Division durch 0!");
                        } else {
                            System.out.println(op1 / op2);
                        }
                        break;
                    case 5:
                        if (op2 == 0) {
                            System.out.println("Fehler: Division durch 0!");
                        } else {
                            System.out.println(op1 % op2);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }
}
