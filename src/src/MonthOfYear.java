import java.util.Scanner;

public class MonthOfYear {
    static void main(String[] args) {
        System.out.println("hello Rahul Saini");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of month");
        int num = sc.nextInt();
        Month(num);


    }
    static void Month(int num){
        switch (num){
            case 1:
                System.out.println("Jan");
                break;
            case 2:
                System.out.println("feb");
                break;
            case 3:
                System.out.println("march");
                break;
            case 4:
                System.out.println("april");
        }
    }
}
