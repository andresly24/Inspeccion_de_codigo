package labcodeinspection;
import java.util.Scanner;
import java.util.logging.Logger;

import java.util.Scanner;

/**
 * Aplicacion de email 
*/
public class EmailApp {
	
	private static final Logger log = Logger.getLogger(EmailApp.class.getName());

	/**
	 * Funcion para el ingreso de nombre y apellido
	 * 	*/
	public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your first name: ");
            final String firstName = scanner.nextLine();
            
            System.out.print("Enter your last name: ");
            final String lastName = scanner.nextLine();
            
            System.out.print("\nDEPARTMENT CODE\n1. for sales\n2. for Development\n3. for accounting\nEnter code: ");
            final int depChoice = scanner.nextInt();
            
            final Email email = new Email(firstName, lastName);
            email.setDeparment(depChoice);
            email.generateEmail();
            email.showInfo();
        }
}
