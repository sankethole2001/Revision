//Write a java program to enter two numbers and perform all arithmetic operations. 

import java.util.*;
public class ArithmeticOperation{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter two Values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("Addition is : "+(a+b));
		System.out.println("Multiplication is : "+(a*b));
		System.out.println("Division is : "+(a/b));
		System.out.println("Modular is : "+(a%b));
		System.out.println("Subtraction is : "+(a-b));
		
	}
} 