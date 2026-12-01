package automationbatch72;
//trim(),subString(start index,end index),subString(start index)
public class StringFunction3 
{
	public static void main(String[] args) 
	{
		//trim()
		String str="         My name is Uzma        ";
		System.out.println("String a: "+str);
		String a=str.trim();                               //1st way
		System.out.println("Result 1: "+a);
		System.out.println("Result 2: "+str.trim());      //2nd way
		
		//subString(start index)
		String b="Uzma Anjum Khan";
		System.out.println("String b: "+b);
		String b1=b.substring(0);                           //1st way
		System.out.println("String b1: "+b1);
		System.out.println("String b2: "+b.substring(5));   //2nd way
		
		//subString(start index,end index)
		System.out.println("String b3: "+b.substring(0, 15));     //1st way
		System.out.println("String b4: "+b.substring(b.length()-15,b.length()));  //2nd way
		String c=b.substring(0, 10);
		System.out.println("String c: "+c);      //3rd way
	}

}
