package automationbatch72;
//equals(),length(),charAt(),toUpperCase(),toLowerCase(),equalsIgnoreCase(),concat()
public class StringFunction1 
{
	public static void main(String[] args) 
	{
		//equals()
		String a="This";
		System.out.println("String a: "+a);
		String b="THIS";
		System.out.println("String b: "+b);
		System.out.println(a.equals(b));      //way one of equal method
		boolean c=a.equals(b);                //2nd way of equal method
		System.out.println("Result: "+c);
		//length()
		System.out.println(a.length());      //way one of length method
		int d=a.length();
		System.out.println("Result: "+d);    //2nd way of length method
		//charAt()
		char a1=a.charAt(2);                //way one of charAt method
		System.out.println(a1);
		System.out.println(a.charAt(3));      //2nd way of charAt method
		//toUpperCase()
		String b1=a.toUpperCase();          //way one of toUpperCase method
		System.out.println(b1);
		System.out.println(a.toUpperCase());  //2nd way of toUpperCase method
		//toLowerCase()
		String b2=a.toLowerCase();             //way one of toLowerCase method
		System.out.println(b2);
		System.out.println(b.toLowerCase());   //2nd way of toUpperCase method
		//equalsIgnoreCase()
		boolean d1=a.equalsIgnoreCase(b);      //way one of equalsIgnoreCase method
		System.out.println(d1);    
		System.out.println(a.equalsIgnoreCase(b));    //2nd way of equalsIgnoreCase method
		//concat()
		String e=a.concat(" is beautiful");         //way one of concat method
		System.out.println(e);
		String g=" is beautiful";
		System.out.println("String g: "+g);      
		System.out.println(a.concat(g));          //2nd way of concat method
		
	}

}
