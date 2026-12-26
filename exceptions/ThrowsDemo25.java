
package exceptions;
import java.io.FileReader;
public class ThrowsDemo25 {
  public static void display() throws java.io.FileNotFoundException , java.io.IOException , java.lang.InterruptedException
  {
    FileReader fr = new FileReader("C:\\Users\\RAKESH KUNDE\\OneDrive\\Desktop\\c programs\\test.txt");
    int i=fr.read();
    while(i!=-1)
    {
      System.out.print((char)i);
      i=fr.read();
      Thread.sleep(1000);
    }
    fr.close();
  }
  public static void main(String args[]) throws java.io.FileNotFoundException , java.io.IOException , java.lang.InterruptedException
  {
    display();
  }
}