package exceptions;
import java.io.File;
import java.io.IOException;

public class CreateFile {

    public static void main(String[] args) throws IOException {
        File f=new File("C:\\Users\\RAKESH KUNDE\\OneDrive\\Desktop\\javaprograms\\exceptions\\file.txt");
        f.createNewFile();
    }
}
