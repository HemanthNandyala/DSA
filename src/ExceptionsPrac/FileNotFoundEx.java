package ExceptionsPrac;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNotFoundEx {


    public static void readFileWithThrows( ) throws java.io.FileNotFoundException
    {
        File file = new File("random.txt");
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine())
        {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }

    static void main() {

        try
        {
            readFileWithThrows();
        }
        catch (FileNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
        finally {
            System.out.println("Gracefully handled excpetion");
        }
    }
}
