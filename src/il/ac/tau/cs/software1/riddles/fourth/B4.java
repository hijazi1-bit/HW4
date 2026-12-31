package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String>{
	 private String[] strings;
    private int k;
    private int i = 0;

    public B4(String[] strings, int k) {
        this.strings = strings;
        this.k = k;
    }

    public boolean hasNext() {
        return i < strings.length * k;
    }

    public String next() {
        String word = strings[i % strings.length];
        i++;
        return word;
    }
}
