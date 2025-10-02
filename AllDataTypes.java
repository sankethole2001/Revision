//Write a java program to input all basic data types and print its output.

import java.util.*;
public class AllDataTypes{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the Byte value : ");
		byte Byte=sc.nextByte();
		System.out.println("Byte Value : "+Byte);
		
		System.out.println("Enter the Integer value : ");
		int Integer=sc.nextInt();
		System.out.println("Integer Value : "+Integer);
		
		System.out.println("Enter the short value : ");
		short Short=sc.nextShort();
		System.out.println("Short Value : "+Short);
		
		System.out.println("Enter the Long value : ");
		long Long=sc.nextLong();
		System.out.println("Long Value : "+Long);
		
		System.out.println("Enter the Float value : ");
		float Float=sc.nextFloat();
		System.out.println("Float Value : "+Float);
		
		System.out.println("Enter the Double value : ");
		double Double=sc.nextDouble();
		System.out.println("Double Value : "+Double);
		
	}
}