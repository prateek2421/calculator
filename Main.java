import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a=sc.nextInt();

        System.out.println("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Choose Operations: + - * /");
        char operations = sc.next().charAt(0);

        if(operations=='+'){
            System.out.println("Result = " + (a+b));
        }
        else if(operations=='-'){
            System.out.println("Results = " + (a-b));
        }
        else if (operations == '*') {
            System.out.println("Results = " + (a * b));
        }
        else if (operations == '/') {
            System.out.println("Results = " + (a / b));
        }
        else{
            System.out.println("wrong operation");
        }


    }
}
