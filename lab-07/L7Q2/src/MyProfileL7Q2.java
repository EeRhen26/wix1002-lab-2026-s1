import java.util.Scanner;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileOutputStream;

public class MyProfileL7Q2 {
    public static void main(String[] args) {
        try {
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("index.htm"));
            URL u = new URL("http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            String answer = in.next();
            outputStream.println(answer);
            outputStream.close();
        }
        catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
        //I have no idea what is wrong
    }
    
}
