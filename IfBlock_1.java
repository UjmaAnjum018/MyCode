package automationbatch72;

public class IfBlock_1 
{
	public static void main(String[] args) 
	{
		int a=100;
		System.out.println("Start of the Block");
		if(a<290)          //True,so execute
		{
			System.out.println("Statement 1");
		}
		if(a>290)        //False,so not execute 
		{
			System.out.println("Statement 2");
		}
		if(a<=290)          //True,so execute
		{
			System.out.println("Statement 3");
		}
		if(a>=290)      //False,so not execute 
		{
			System.out.println("Statement 4");
		}
		if(a==290)       //False,so not execute 
		{
			System.out.println("Statement 5");
		}
		if(a!=290)        //True,so execute
		{
			System.out.println("Statement 6");
		}
		if(a<290 || a>290)      //True,so execute
		{
			System.out.println("Statement 7");
		}
        System.out.println("Outside the Block");
	}

}
