package instance;

public class Ques9 {

	String b="hello world";
	public String getStringvalue()
	{
		
		return b;
	}
	public static void main(String [] args)
	{
		Ques9 obj=new Ques9();
		String result=obj.getStringvalue();
		System.out.println(result);
	}

}
