import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class bufferinputandscanner
{
    public static void main(String[] args) throws IOException
    {
        // -------- Using BufferedReader --------
        System.out.println("Enter a number (BufferedReader):");

        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);

        int num1 = Integer.parseInt(bf.readLine());
        System.out.println("You entered: " + num1);

        // -------- Using Scanner --------
        System.out.println("Enter a number (Scanner):");

        Scanner sc = new Scanner(System.in);
        int num2 = sc.nextInt();

        System.out.println("You entered: " + num2);
    }
}
