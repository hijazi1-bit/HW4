package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
	C1 c= new C1();
    protected  String foo(){
        String x=c.foo();
        return x.substring(0,x.length()-1);
    }
}
