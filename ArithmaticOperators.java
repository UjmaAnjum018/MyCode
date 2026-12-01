package automationbatch72;

public class ArithmaticOperators 
{
    public static void add()
    {
    	int a=100;
    	int b=200;
    	int c= b+a;
    	System.out.println(c);
    }
    protected static void sub()
    {
    	int a=100;
    	int b=200;
    	int c= b-a;
    	System.out.println(c);
    }
    static void mul()
    {
    	int a=100;
    	int b=200;
    	int c= b*a;
    	System.out.println(c);
    }
   private static void div()
    {
    	int a=100;
    	int b=200;
    	int c= b/a;
    	System.out.println(c);
    }
    static void mod()
    {
    	int a=100;
    	int b=200;
    	int c= b%a;
    	System.out.println(c);
    }
	public static void main(String[] args) 
	{
       add();
       sub();
       mul();
       div();
       mod();	
	}

}
