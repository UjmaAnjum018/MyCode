package automationbatch72;

public class ConstructorProgram
{
	ConstructorProgram()
	{
		System.out.println("non para constructor");
	}
	ConstructorProgram(int a)
	{
		System.out.println("Para constructor");
	}
	public static void main(String[] args) 
	{
		ConstructorProgram c= new ConstructorProgram();
		ConstructorProgram c1=new ConstructorProgram(100);
	}

}
