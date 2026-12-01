package automationbatch72;

public class Static_NonStatic_Overloading 
{
    static void add(int a,int b)
    {
    	int c=b+a;
    	System.out.println(c);
    }
	void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
       add(298,354);
       Static_NonStatic_Overloading sn=new Static_NonStatic_Overloading();
       sn.add(200, 20.70);
       
	}

}
