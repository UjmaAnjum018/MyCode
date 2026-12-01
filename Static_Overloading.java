package automationbatch72;

public class Static_Overloading 
{
    static void areaOfCircle(int r)
    {
    	double pi=3.14;
    	double area=pi*r*r;
    	System.out.println(area);
    }
    static void areaOfCircle(double r)
    {
    	double pi=3.14;
    	double area=pi*r*r;
    	System.out.println(area);
    }
	public static void main(String[] args) 
	{
		areaOfCircle(12);
		areaOfCircle(10.5);
	}

}
