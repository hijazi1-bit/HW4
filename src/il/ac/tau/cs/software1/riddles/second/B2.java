package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    public static int x=0;
	public A2 getA(int num){
        x=num;
        return new B2();
        
    }
    public String foo(String str){
        int b=str.length()/(x+1);
        return str.substring(0,b);
    }
}
