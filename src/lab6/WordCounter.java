package lab6;

import java.util.Map;
import java.util.HashMap;

public class WordCounter {
	
	/**
	* Maps words to their occurrence count.
	*/
	private final Map<String, Integer> wordMap = new HashMap<String, Integer>();
	
	void addWord(String word) {
		word=word.trim();
		wordMap.put(word, wordMap.getOrDefault(word, 0)+1);
		
	}
	
	void addSentence(String sentence) {
		String[] words=sentence.trim().split("\\s+");
		for(String instance: words) {
			addWord(instance);
		}
	}
	
	void outputResults() {
		for(String key : wordMap.keySet()) {
			System.out.println(key+": "+wordMap.get(key));
		}
	}
	
}
