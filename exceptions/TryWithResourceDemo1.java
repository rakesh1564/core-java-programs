package exceptions;

 class TryWithResource implements AutoCloseable {

    public void doSomething() {
        System.out.println("Doing something with resource");
      
    }
    public void close() throws java.io.IOException {
        System.out.println("Closing resource");
          throw new java.io.IOException("Error while closing resource");
    }
    
}
public class TryWithResourceDemo1 {
    public static void main(String[] args) throws Exception {
      try(TryWithResource resource = new TryWithResource()) {

            resource.doSomething();
            System.out.println("Resource is being used");
            throw new ArithmeticException("this is a test exception");
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
                } catch (java.io.IOException e) {
            System.out.println("Caught exception while closing resource: " + e.getMessage());
                }

}
}