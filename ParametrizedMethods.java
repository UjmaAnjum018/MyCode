package automationbatch72;

public class ParametrizedMethods 
{
   static void add(int a,int b)    //Static Par Method
   {
	   int c=a+b;
	   System.out.println(c);
   }
   void sub(int a,int b)          //Non static par method
   {
	   int c=b-a;
	   System.out.println(c);
   }
   ParametrizedMethods(int a,int b)    //Constructor par method
   {
	   int c=a*b;
	   System.out.println(c);
   }
	public static void main(String[] args)
	{
     add(100,300);
     ParametrizedMethods p1=new ParametrizedMethods(5,5);
     p1.sub(400, 700);
	}

}
