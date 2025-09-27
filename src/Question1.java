import java.util.*;
import java.io.*;

public class Question1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a file name: ");
        String filename = scan.nextLine();
        File file = new File(filename);
        try {
            Scanner inputFile = new Scanner(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        Weighted

    }
}