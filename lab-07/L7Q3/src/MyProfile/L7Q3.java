package MyProfile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;

public class L7Q3 {
    public static void main(String[] args) {
        try{
            Scanner inputStream = new Scanner(new FileInputStream("order.txt"));
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("reverse.txt"));
            while(inputStream.hasNextLine()){
                String test = inputStream.nextLine();
                int holder = test.length();
                char [] reverser = new char [holder];
                for(int i = 0; i < holder; i++){
                    reverser[i] = test.charAt(i);
                }
                for(int i = (holder - 1); i>=0; i--){
                    outputStream.print(reverser[i]);
                }
                outputStream.println("");
            }
            outputStream.close();
            inputStream.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        catch(IOException e){
            System.out.println("Problem with file output");
        }
    }
    
}
