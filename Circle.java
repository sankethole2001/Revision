//Write a java program to enter radius of a circle and find its diameter,area and circumference.

import java.util.*;
public class Circle{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Redius");
		int radius=sc.nextInt();
		
		 int daimeter=2*radius;
		 int cricumference=2*(int)3.14*radius; 
		 int area=(int)3.14*radius*radius;
		 
		 System.out.println("Ciecle Diameter : "+daimeter+"\nCircle Cricumference : "+cricumference+"\nCircle Area : "+area);
	}
}