package automationbatch72;

public class NonStatic_Overloading 
{
	void areaOfCircle(int r)
    {
    	double pi=3.14;
    	double area=pi*r*r;
    	System.out.println(area);
    }
    void areaOfCircle(double r)
    {
    	double pi=3.14;
    	double area=pi*r*r;
    	System.out.println(area);
    }

	public static void main(String[] args) 
	{
		NonStatic_Overloading ns=new NonStatic_Overloading();
		ns.areaOfCircle(10);
		ns.areaOfCircle(10.5);
	}

}
