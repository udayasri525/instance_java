package instance;

public class Ques2 {
	short b=4;
	public short getshortvalue()
	{
		
		return b;
	}
	public static void main()
	{
		Ques2 obj=new Ques2();
		short result=obj.getshortvalue();
		System.out.println(result);
	}

}
