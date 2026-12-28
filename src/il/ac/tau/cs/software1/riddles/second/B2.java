package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
	public static int numB2 = 0;
    
    public B2(){
    }

    public A2 getA(int num)
    {        
        numB2 = num;
        return new B2();
    }

    @Override
    public String foo(String str)
    {
        return str.substring(0, str.length()/(numB2+1));
    }
}
