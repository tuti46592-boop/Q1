import java.util.Scanner;
public class SimpleCaesarCipher{

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Text: ");
        String text = scanner.nextLine();

        System.out.print("Enter The Shift: ");
        int shift = scanner.nextInt();

        System.out.println("Encrypted Text:" + encrypt(text,shift));

        scanner.close();
    }

    public static String encrypt(String text,int shift){
        String result = "";

        for(char ch: text.toCharArray()){
            if(Character.isLetter(ch)){
                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                ch = (char) ((ch - base + shift) %26 + base);
            }
            result += ch;
        }

        return result;


    }
}