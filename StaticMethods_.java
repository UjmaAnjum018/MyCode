package automationbatch72;
//Static method inside any other static methods in same class.
public class StaticMethods_ 
{

	static void fetchingValue()
	{
		add();
		System.out.println("Static Method 1");   
	}
	static void sub()
	{
		System.out.println("Static Method 2");   
	}
   public static void main(String[] args) 
   {
	   System.out.println("Main Method ");
	   add();
	   fetchingValue();
	   sub();
	   login();
   }
   static void add()
   {
	   System.out.println("Static Method 3");
	   login();
   }
   static void login()
   {
	   System.out.println("Static Method 4");
   }
}
