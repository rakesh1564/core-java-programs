package exceptions;
class Parent {
    void m1() throws java.io.IOException { }
}
class Child extends Parent {
    @Override
    void m1() throws java.io.IOException { }
}
public class Demo1 {
    public static void main(String[] args) throws java.io.IOException {
        Parent p = new Child();
        p.m1(); // marked invocation
    }
}