
package fxlibrary;

import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.Objects;

public class Book implements Serializable {
    private final String path;
    private String title;
    private String author;
    private String genre;
    private WordsList wordsList;

    public Book(String path, String title, String author, String genre) throws FileNotFoundException {
        this.path = path;
        this.title = title;
        this.author = author;
        this.genre = genre;
        wordsList = WordsList.readWordsFromTxtFile(path);
    }

    public String getPath() {
        return path;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }
    
    public WordsList getWordsList() {
        return wordsList;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.path);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Book other = (Book) obj;
        return Objects.equals(this.path, other.path);
    }

    @Override
    public String toString() {
        return "Book{" + "path=" + path + ", title=" + title + ", author=" + author + ", genre=" + genre + '}';
    }
    
    
}
