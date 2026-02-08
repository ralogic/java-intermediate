import java.util.Scanner;
public class Calculator {
    static void main(String[] args) {
        System.out.println("Hello Rahul Saini ");
        Scanner sc = new Scanner(System.in);
        System.out.println("what you want to do in calculator?");
        String op = sc.nextLine();
        System.out.println("Enter your first digit");
        int FirstDigit = sc.nextInt();
        System.out.println("Enter your second digit");
        int SecondDigit = sc.nextInt();
        Calculator(op,FirstDigit,SecondDigit);
//        System.out.println(Calculator(op,FirstDigit,SecondDigit));

    }
    static void Calculator(String op, int FirstDigit, int SecondDigit){
        switch (op){
            case "addition":
                System.out.println(FirstDigit + SecondDigit);
                break;
            case "subtraction":
                System.out.println(FirstDigit - SecondDigit);
                break;
            case "multiplication":
                System.out.println(FirstDigit * SecondDigit);
                break;
            case "divide":
                System.out.println(FirstDigit / SecondDigit);
                break;
            default:
                System.out.println("Sorry you entered something wrong ");
        }
    }
}
