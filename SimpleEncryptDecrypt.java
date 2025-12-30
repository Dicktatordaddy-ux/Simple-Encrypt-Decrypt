import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("========== SIMPLE ENCRYPTION SYSTEM =========");
        System.out.println("1: Encrypt ");
        System.out.println("2: Decrypt ");
        System.out.print("Choose your option : ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the secret key (1-255): ");
        int key = sc.nextInt();
        sc.nextLine();

        if(choice ==1){
            System.out.println("============ MSG ENCRYPTION ============");
            System.out.print("Enter the msg to encrypt : ");
            String msg = sc.nextLine();
            String encrypted = encrypt(msg,key);
            System.out.println("Encrypted msg is : "+ encrypted);

        }
        else if ( choice == 2){
            System.out.println("============ MSG DECRYPTION ============");
            System.out.print("Enter the encrypted msg: ");
            String enc = sc.nextLine();
            String decryption = decrypt(enc , key);
            System.out.println("The decrypted msg is : "+ decryption);

        }
        else {
            System.out.println("Invalid choice");
        }
    }

    static String encrypt(String msg, int key){
        char data[] = msg.toCharArray();
        char result[] = new char[data.length];
        for (int i =0; i < data.length; i++){
            result[i]= (char)((data[i] + key));
        }
        return new String(result);
    }
    static String decrypt(String msg, int key){
        char data[]= msg.toCharArray();
        char result[]= new char[data.length];
        for(int i =0; i < data.length; i++){
            result[i]=(char)((data[i]- key));
        }
        return new String(result);
    }
}
