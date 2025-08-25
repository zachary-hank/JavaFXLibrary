
package fxlibrary;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Library implements Serializable {
    private static Library library;
    private ArrayList<Book> booksList;
    
    private Library() {
        booksList = new ArrayList();
    }
    
    public static Library getLibrary() throws IOException, FileNotFoundException, ClassNotFoundException {
        if (library == null) {
            if (new File("lib.dat").exists()) {
                load();
            }
            else library = new Library();
        }
        return library;
    }
    
    public static void save() throws FileNotFoundException, IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("lib.dat"));
        oos.writeObject(library);
    }
    
    public static void load() throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("lib.dat"));
        library = (Library)ois.readObject();
    }
    
    public boolean addBook(Book b) {
        return booksList.add(b);
    }
    
    public boolean removeBook(Book b) {
        return booksList.remove(b);
    }
    
    public Book findBookByPath(String path) {
        for (Book b : booksList) if (b.getPath().equals(path)) return b;
        return null;
    }
    
    public ArrayList getBooksList() {
        return booksList;
    }
}
