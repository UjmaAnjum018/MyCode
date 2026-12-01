package automationbatch72;

public class CombOf_Methods 
{
    static void login()
    {
    	System.out.println("Static Method");
    }
    void logout()
    {
    	System.out.println("Non Static Method");
    }
    CombOf_Methods()
    {
    	System.out.println("Constructor");
    }
	public static void main(String[] args) 
	{
		login();
		CombOf_Methods c1=new CombOf_Methods();
		c1.logout();
		
	}

}
