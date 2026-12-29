package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;

public class B4 implements Iterator<String> {
    private String[] strings;
    private int k;
    private int index = 0;      // how many strings we already gave

    public B4(String[] strings, int k) {
        // keep both in the fields
        this.strings = strings;
        this.k = k;
    }

    @Override
    public boolean hasNext() {
        // is there still something to give?
        return index < strings.length * k;
    }

    @Override
    public String next() {
        // 1. find the current string
        int currentIndex = index % strings.length;
        // 2. move index forward
        index++;
        // 3. return the string
        return strings[currentIndex];
    }
}