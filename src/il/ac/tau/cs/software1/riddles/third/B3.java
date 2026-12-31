package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
    private String x;
    public B3(String s){
        super(s);
        this.x=s;
    }

    public void foo(String s)throws B3{
        throw new B3(s);
        
    }
	public String getMessage(){
        return this.x;
    }
}