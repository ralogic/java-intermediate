import java.util.Scanner;

public class MultiplicationTable {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Our Program");
        System.out.println("Enter the number which you want to create a table");
        int Table = sc.nextInt();
        for(int i = 1;i <= 100;i++){
            System.out.println(Table + " * " + i + " = " + (Table * i));
        }
    }
}
