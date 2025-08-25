package fxlibrary;

import java.io.Serializable;

public class WordNode implements Serializable {
	private final String word;
	private WordNode next;
        int instances;
	
	public WordNode(String word) {
            this.word = word;
            next = null;
            instances = 1;
	}

	public String getWord() {
            return word;
	}

	public WordNode getNext() {
            return next;
	}
	
        public int getInstances() {
            return instances;
        }
        
	public void setNext(WordNode next) {
            this.next = next;
	}
        
        public void incrementInstances() {
            instances++;
        }

	@Override
	public String toString() {
            String nextNode = (next != null)? next.getWord():"null";
            return "Node [word=" + word + ", next=" + nextNode + "instances= " + instances;
	}
	
}