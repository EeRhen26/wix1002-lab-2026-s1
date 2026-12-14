import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileNotFoundException;

public class MyProfileL7Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try{
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            outputStream.writeUTF("WXES1116");
            outputStream.writeUTF("Programming I");
            outputStream.writeUTF("WXES1115");
            outputStream.writeUTF("Data Structure");
            outputStream.writeUTF("WXES1110");
            outputStream.writeUTF("Operating System");
            outputStream.writeUTF("WXES1112");
            outputStream.writeUTF("Computing Mathematics I");
            outputStream.close();
        }
        catch(IOException e){
            System.out.println("Problem with file input.");
        }
        System.out.print("Enter course code: ");
        String user = input.next();
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try{
                while(true){
                    String check = inputStream.readUTF();
                    if (check.equals(user)){
                        String answer = inputStream.readUTF();
                        System.out.println(answer);
                    }
                }
            }
            catch(EOFException e){
            //End of file
            }
            inputStream.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
            return;
        }
        catch(IOException e){
            System.out.println("Problem with file input.");
            return;
        }
    }
    
}
