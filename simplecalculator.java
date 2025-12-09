import java.util.Scanner; 

public class simplecalculator {

    public static void main(String[] args) {
        double num1;
        double num2; 
        double result = 0.0; 
        char operator; 

        
        Scanner inputScanner = new Scanner(System.in); 

        
        System.out.print("Enter first number: ");
        num1 = inputScanner.nextDouble();

        
        System.out.print("Enter operator (+, -, *, /): ");
        operator = inputScanner.next().charAt(0); 

    
        System.out.print("Enter second number: ");
        num2 = inputScanner.nextDouble(); 

        
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
            
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    return; 
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operator. Please use +, -, *, or /.");
                inputScanner.close(); 
                return; 
        }

    
        System.out.println(num1 + " " + operator + " " + num2 + " = " + result);

        inputScanner.close(); 
    }
}