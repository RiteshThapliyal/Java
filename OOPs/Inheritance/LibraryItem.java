package OOPs.Inheritance;

public class LibraryItem {

    private int itemId;
    private String title;
    private String author;

    public void checkout(){
        System.out.println("CheckOut");
    }

    public void returnItem(){
        System.out.println("Return Item");
    }
}
