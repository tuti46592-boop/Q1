import java.security.KeyPair;
import java.security.KeyPairGenerator;
import javax.crypto.Cipher;
import java.util.Scanner;

public class Encrypt {
    public static void main(String args[]) throws Exception {

        //icreating keypair generator object

        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");

        //Initializing the keypair generator
        keyPairGen.initialize(2048);

        //Generating the pair of keys
        KeyPair pair = keyPairGen.generateKeyPair();

        //Creating a cipher object
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");

        //Initializing a cipher object
        cipher.init(Cipher.ENCRYPT_MODE, pair.getPublic());

        //Getting input from the user
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text to be encrypted:");
        String inputText = scanner.nextLine();

        //Add data to the cipher
        byte[] input = inputText.getBytes();
        cipher.update(input);

        //Encryption the data
        byte[] cipherText = cipher.doFinal();
        System.out.println(new String(cipherText, "UTF8"));




    }
}