import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    static void main(String[] args) {
        System.out.println("Welcome to Number Guessing Program");
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        int Num = 0;
        do{
             Num = sc.nextInt();
            if(Num == number){
                System.out.println("your absolutely Correct");
            }else if(Num < number){
                System.out.println("Your Number is too Short");

            }else{
                System.out.println("Your number is too Greater ");
            }
        }while(Num != number);


    }
}
