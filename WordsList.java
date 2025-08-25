package fxlibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.Scanner;

public class WordsList implements Serializable {
	private WordNode head;
	
	public WordsList() {
		head = null;
	}
	
	//method returns true if word added to list, false if not/word already in list
	public boolean addWord(String word) {
		word = word.replaceAll("\\p{P}", "").toLowerCase();
                WordNode search = getWord(word);
		if (search != null) {
                    search.incrementInstances();
                    return false;
                }
		WordNode newNode = new WordNode(word);
		newNode.setNext(head);
		head = newNode;
		return true;
	}
        
        public WordNode getHead() { return head; }
	
	public WordNode getWord(String word) {
		if (head == null) return null;
		word = word.replaceAll("\\p{P}", "").toLowerCase();
		WordNode current = head;
		while (current != null) {
			if (current.getWord().equalsIgnoreCase(word)) return current;
			current = current.getNext();
		}
		return null;
	}
	
	public boolean removeWord(String word) {
		if (head == null) return false;
		word = word.replaceAll("\\p{P}", "").toLowerCase();
		if (head.getWord().equalsIgnoreCase(word)) {
			head = head.getNext();
			return true;
		}
		WordNode current = head;
		while (current.getNext() != null) {
			if (current.getNext().getWord().equalsIgnoreCase(word)) {
				current.setNext(current.getNext().getNext());
				return true;
			}
			current = current.getNext();
		}
		return false;
	}
	
	public void printAllWords() {
            if (head == null) System.out.println("List is empty");
            else {
		WordNode current = head;
		while (current != null) {
                    System.out.print(current.toString() + ", ");
                    current = current.getNext();
		}
                    System.out.println("null");
            }
	}
        
        public static WordsList readWordsFromTxtFile(String path) throws FileNotFoundException {
            WordsList list = new WordsList();
            Scanner fileReader = new Scanner(new File(path));
            String next = null;
            while (fileReader.hasNext()) {
                next = fileReader.next();
                list.addWord(next);
            }
            return list;
        }
}