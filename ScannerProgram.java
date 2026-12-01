package automationbatch72;

import java.util.Scanner;

public class ScannerProgram 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the OTP:");
		int OTP = s1.nextInt();		
	    System.out.println("Entered OTP is: " + OTP);
		s1.close();		
	}

}
