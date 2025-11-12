package lab6;

public class Driver {

	public static void main(String[] args) {
		EmailStore email=new EmailStore();
		
		email.addEmail("anishtandukar3@gmail.com");
		email.addEmail("anishtandukar3@gmail.com");
		email.addEmail("kumar3@gmail.com");
		email.displayEmails();
		
		WordCounter wc= new WordCounter();
		
		wc.addSentence("This sentence has the word has in it twice");
		wc.outputResults();
	}

}
