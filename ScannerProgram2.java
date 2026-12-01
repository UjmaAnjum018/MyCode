package automationbatch72;

import java.util.Scanner;

public class ScannerProgram2 
{
	public static void main(String[] args) 
	{		
	Scanner s1=new Scanner(System.in);
	
	System.out.println("Pls enter the value of a:");
	int a=  s1.nextInt();
	
	System.out.println("Pls enter the value of b:");
	int b= s1.nextInt();
		
	int sum= a+b;
	System.out.println("Final output is:");
	System.out.println(sum);
	s1.close();
	}
}
