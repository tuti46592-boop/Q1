import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;

public class Decrypt {
    public static void main(String args[]) throws Exception {

        //Creating keypair generator object
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");

        //Initializing the keypair generator
        keyPairGen.initialize(2048);

        //Generating the pair of keys
        KeyPair pair = keyPairGen.generateKeyPair();

        //Creating a cipher object
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");

        //Initializing a cipher object for encryption
        cipher.init(Cipher.ENCRYPT_MODE, PublicKey.class.cast(pair.getPublic()));
        

        //Getting input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text to be decrypted: ");
        String inputText = scanner.nextLine();

        //Add data to the cipher
        byte[] input = inputText.getBytes();
        cipher.update(input);

        //Encryption the data
        byte[] cipherText = cipher.doFinal();

        //Encrypting encrypted data to Base64for printing

        String encryptedText = Base64.getEncoder().encodeToString(cipherText);
        System.out.println("Encrypted Text: " + encryptedText);

        //Initializing the same cipher object for decryption  
        cipher.init(Cipher.DECRYPT_MODE, pair.getPrivate());
        
        //Decoding the Base64 encrypted text
        byte[] decodedCipherText = Base64.getDecoder().decode(encryptedText);

        //Decrypting the text
        byte[] decipheredText = cipher.doFinal(decodedCipherText);
        System.out.println("Decrypted Text: " + new String(decipheredText));

    }
}






    
    
