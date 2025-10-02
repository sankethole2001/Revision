//Write a java program to enter length and breadth of a rectangle and find its area.
 
import java.util.*;
public class RectangleArea{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter length and breadth");
		float length=sc.nextFloat();
		float breadth=sc.nextFloat();
		
		float area=length*breadth;
		System.out.println("Rectangle Area is : "+area);
	}
}