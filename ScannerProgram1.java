package automationbatch72;

import java.util.Scanner;

public class ScannerProgram1 
{

	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		 System.out.println("Pls enter a:");
		  String a= s1.next();		  
		  System.out.println("Pls enter b:");
		  byte b= s1.nextByte();
		  System.out.println("Pls enter c:");
		  int c= s1.nextInt();
		  System.out.println("Pls enter d:");
		   short d= s1.nextShort();
		   System.out.println("Pls enter l:");
		   long l =s1.nextLong();
		   System.out.println("Pls enter f:");
		  float f= s1.nextFloat();
		  System.out.println("Pls enter s:");
		   double s=s1.nextDouble();
		   System.out.println("Pls enter n:");
		  boolean n= s1.nextBoolean();
		  System.out.println("Pls enter z:");
		   String z=s1.nextLine();
		   s1.close();		
	}

}
