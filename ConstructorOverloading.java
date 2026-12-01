package automationbatch72;

public class ConstructorOverloading 
{
	ConstructorOverloading()
	{
		System.out.println( "method 1");
	}
	ConstructorOverloading(int a)
	{
		System.out.println( "method 2");
	}
	ConstructorOverloading(double a)
	{
		System.out.println( "method 3");
	}
	public static void main(String[] args) 
	{
		ConstructorOverloading c=new ConstructorOverloading();
		ConstructorOverloading c1=new ConstructorOverloading(100);
		ConstructorOverloading c2=new ConstructorOverloading(10.0);
		
	}

}
