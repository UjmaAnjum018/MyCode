package automationbatch72;

public class StringFunction5 
{
	public static void main(String[] args) 
	{
		//contains(char seq)
		String a="I love India";
		System.out.println("String a: "+a);
		System.out.println("Way 1 Result: "+a.contains("India"));  //1st way
		boolean a1=a.contains("cricket");      //2nd way
		System.out.println("Way 2 Result: "+a1);
		
		
		//matches(String regex)
		//it starts with I or not/
		boolean b1=a.matches("I(.*)");
		System.out.println("Way 1 Result: "+b1);
		System.out.println("Way 2 Result: "+a.matches("j(.*)"));
		//it ends with a or not?
		boolean b2=a.matches("(.*)a");
		System.out.println("Way 1 Result: "+b2);
		System.out.println("Way 2 Result: "+a.matches("(.*)b"));
		
	}

}
