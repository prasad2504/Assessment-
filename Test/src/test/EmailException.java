package test;

public class EmailException extends Exception {

	public EmailException() {
		super("Email should be ends with @gmail.com compulsory");
//		System.out.println();
	}
}
