package lab6;

import java.util.Set;
import java.util.HashSet;

public class EmailStore {
	
	Set<String> emailAddresses = new HashSet<String>();
	
	boolean addEmail(String email) {
		if(hasEmail(email)) {
			System.out.println("Email already exists!");
			return false;
		}
		else {
		emailAddresses.add(email);
		System.out.println("Email added.");
		return true;
		}
	}
	
	boolean hasEmail(String email) {
		return emailAddresses.contains(email);
	}
	
	void displayEmails() {
		System.out.println("Displaying Emails stored in set:");
		for(String email : emailAddresses) {
			System.out.println(email);
		}
	}
	
}
