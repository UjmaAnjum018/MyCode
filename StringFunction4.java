package automationbatch72;

public class StringFunction4 
{
	public static void main(String[] args)
	{
		//replace(old char,new char)
		String a="123hgakDCT 12gTU";
		String a1=a.replace('T', 'S');              //1st way
		System.out.println("Result a1: "+a1);
		System.out.println("Result: "+a.replace('g', 'G'));    //2nd way
		
		//replace(char seq target,char seq replacement)
		String b="My name is Ujma";
		String b1=b.replace("Ujma", "Uzma");        //1st way
		System.out.println("Result: "+b1);
		System.out.println("Result: "+b.replace("Ujma", "Uzma"));   //2nd way
	
		//replaceAll(String regex,string replacement)
		String a2=a.replaceAll("[0-9]", "SU");  //replacing numeric 
		System.out.println("Result: "+a2);
		String a3=a.replaceAll("[A-Z]", "1");  //replacing capital letters
		System.out.println("Result: "+a3);
		String a4=a.replaceAll("[a-z]", "SU");  //replacing smaller letter
		System.out.println("Result: "+a4);
			
		System.out.println("Way 2:"+a.replaceAll("[0-9]", "S"));
		System.out.println("Way 2:"+a.replaceAll("[A-Z]", "0"));
		System.out.println("Way 2:"+a.replaceAll("[a-z]", "9"));
		
	}

}
