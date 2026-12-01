package automationbatch72;

public class Demo 
{
	int x = 10;     //Instance Global Variable

    void display()
    {
        int x = 20;    //Local Variable
        System.out.println(x);
    }

    public static void main(String[] args)
    {
        Demo d = new Demo();
        d.display();
    }

}
