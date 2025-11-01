package instance;

public class Ques{
 byte b=4;
 public byte getbytevalue()
{
	return b;
}
	public static void main(String[] args) {
		
Ques obj=new Ques();
byte result=obj.getbytevalue();
System.out.println(result);

	}
}
