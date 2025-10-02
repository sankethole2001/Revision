// Write a java program to enter length in centimeter and convert into meter and kilometer.

import java.util.*;
public class ConvertKilometerAndMeter{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter length in centimeter");
		int length=sc.nextInt();
		
		int meter=length/100;
		int kilometer=length/100000;
		
		System.out.println("Centimeter To Meter : "+meter+"\nCentimeter To Kilometer : "+kilometer);
	}
}