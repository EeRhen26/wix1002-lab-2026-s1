package MyProfile;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;

public class L7Q5 {
    public static void main(String[] args) {
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("person.dat"));
            int record = inputStream.readInt();
            String [] name = new String [record];
            int [] age = new int [record];
            char [] gender = new char [record];
            for(int i = 0; i<record; i++){
                name[i] = inputStream.readUTF();
                age [i] = inputStream.readInt();
                gender [i] = inputStream.readChar();
            }
            for(int pass = 1; pass<name.length; pass++){
                for(int i = 0; i<name.length - 1; i++){
                    if(name[i].charAt(0)>name[i+1].charAt(0)){
                        String nameHold = name[i];
                        int ageHold = age[i];
                        char genHold = gender[i];
                        name [i] = name[i+1];
                        name [i+1] = nameHold;
                        age [i] = age[i+1];
                        age [i+1] = ageHold;
                        gender [i] = gender[i+1];
                        gender [i+1] = genHold;
                    }
                }
            }
            inputStream.close();
            for(int i = 0; i<record; i++){
                System.out.println(name[i] +" "+age[i]+" "+gender[i]);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        catch(IOException e){
           System.out.println("Problem with input");
        }
    }
    
}
