package labcodeinspection;
import java.util.logging.Logger;
import java.util.logging.Level;


/** 
 * Clases de Usuario con Email
 */

public class Email { 

	private static final Logger log = Logger.getLogger(Email.class.getName());
	
	/** NOmbre */
	private final String firstName;
	
	/** Apellido */
	private final String lastName;
	
	/** Codigo Privado */
	private String pwdUser;
	
	/** Departamento */
	private String department;
	
	/** Longitud permitida */
	private static final int pwdLength = 8;
	
	/** Email del Usuario */
	private String userEmail;

	/** Email con Nombre y Apellido*/
	public Email(final String firstName, final String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	/** 
	 * Detalles de los usuarios 
	 */
	
	public void showInfo() {
		if (log.isLoggable(Level.INFO)) {
            log.info("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName);
            log.info("DEPARTMENT= " + department + "\nEMAIL= " + userEmail + "\nPASSWORD= ****");
        }
	
	public void setDeparment(int depChoice) {
		switch (depChoice) {
		case 1:
			this.department = "sales";
			break;
		case 2:
			this.department = "dev";
			break;
		case 3:
			this.department = "acct";
			break;
		}
	}

	private String randomPassword(int length) {
		String set = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
		char[] password = new char[length];
		for (int i = 0; i < length; i++) {
			int rand = (int) (Math.random() * set.length());
			password[i] = set.charAt(rand);
		}
		return new String(password);
	}

	public void generateEmail() {
		this.pwdUser = this.randomPassword(this.pwdLength);
		userEmail = this.firstName.toLowerCase() + this.lastName.toLowerCase() + "@" + this.department
				+ ".espol.edu.ec";
	}
}
