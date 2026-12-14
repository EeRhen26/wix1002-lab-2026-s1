package MyProfile;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class L7Q6 {
    public static void main(String[] args) {
        try{
            Scanner inputStream1 = new Scanner(new FileInputStream("product.txt"));
            Scanner inputStream2 = new Scanner(new FileInputStream("order.txt"));
            int test = inputStream2.nextInt();
            String [] products = new String [7];
            for(int i = 0; i<7; i++){
                products[i] = inputStream1.nextLine();
            }
            inputStream1.close();
            inputStream2.close();
        }
        //if use char[] to compare code then it will exceed everything and is dumb
        //forgot if there is a way to solve break line
        //can't fix error
        //i give up
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    }
}
