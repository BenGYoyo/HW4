package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {

    public B3(String s) {
        // 1. A3 has only a constructor that gets a String. how do we call it?
        super(s);
    }

    @Override
    public void foo(String s) throws Exception {
        // 2. throw a B3
        throw new B3(s);
    }

    @Override
    public String getMessage() {
        // 3. return the string we got in the constructor
        return this.s;
    }
}