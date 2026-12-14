package l7q4;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class L7Q4 {
    public static void main(String[] args) {
        int line = 0, word = 0, character = 0;
        try{
            Scanner inputStream=  new Scanner(new FileInputStream("product.txt"));
            while(inputStream.hasNextLine()){
                line = line + 1;
                String test = inputStream.nextLine();
                char [] tester = new char [test.length()];
                for(int i = 0; i<test.length(); i++){
                    tester[i] = test.charAt(i);
                    if(tester[i] == ',' || tester[i]==' '){
                        word = word + 1;
                    }
                    else{
                        character ++;
                    }
                }
            }
            inputStream.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File was not found");
        }
        System.out.println("Lines: "+line);
        System.out.println("Words: "+word);
        System.out.println("Characters: "+character);
    }
    
}
