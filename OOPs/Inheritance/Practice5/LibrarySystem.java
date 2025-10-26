package OOPs.Inheritance.Practice5;

class Book{
    String title;
    String author;

    Book (String title, String author){
        this.title = title;
        this.author = author;
    }

    void displayInfo(){
        System.out.println("Book title is: " + title);
        System.out.println(author + " is the author of the Book.");
    }
}

class EBook extends Book{
    int fileSize;

    EBook (String title, String author, int fileSize){
        super (title, author);
        this.fileSize = fileSize;
    }

    @Override
    void displayInfo(){
        super.displayInfo();
        System.out.println("Book Details are Printed.");
        System.out.println("File size is: " + fileSize);
    }
}

class AudioBook extends Book{
    int duration;

    AudioBook(String title, String author, int duration){
        super (title, author);
        this.duration = duration;
    }

    @Override
    void displayInfo(){
        super.displayInfo();
        System.out.println("Duration of the AudioBook in minutes: " + duration);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        EBook pustak = new EBook("Java'OOPs", "Ritesh", 200);

        pustak.displayInfo();

        AudioBook boli = new AudioBook("DSA", "Ritesh", 30);

        boli.displayInfo();
    }
}
