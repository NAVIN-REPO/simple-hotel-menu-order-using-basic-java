package navin;

import java.util.Scanner;
public class pattern {
	
	
/*public static void main(String [] args) {
	Scanner s =new Scanner(System.in);
	System.out.println("+,-,*,/");
	System.out.println("enter the choice:");
	char choice=s.next().charAt(0); ;
	
	int a =s.nextInt();
	int b =s.nextInt();
	
	switch(choice) {
	
	case '+':
	{
		System.out.println(a+b);
		
	}
	break;
	
	
	default:
		System.out.println("no input operator ois matched");
	}

	
}*/
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float num1, num2, result;
        char operator;

       
        System.out.print("Enter the first number: ");
        num1 = input.nextFloat();
        System.out.print("Choose an operator +, -, *, /: ");
        operator = input.next().charAt(0);

        
        System.out.print("Enter the second number: ");
        num2 = input.nextFloat();

      
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println( result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println( result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println( + result);
                break;
            case '/':
                if (num2 != 0) { 
                    result = num1 / num2;
                    System.out.println( result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }

        
    }
}	  

 
