package Funtional_Interface.Streams.IntermediateOperation;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateDemo {
    public static void main(String[] args) {
        final List<Book> bookList = Arrays.asList(
                new Book("The Silent Patient", 2019, 499.99, "Thriller"),
                new Book("Atomic Habits", 2018, 350.50, "Self-Help"),
                new Book("Clean Code", 2008, 720.00, "Programming"),
                new Book("The Alchemist", 1988, 299.00, "Fiction"),
                new Book("Educated", 2018, 450.00, "Biography"),
                new Book("Deep Work", 2016, 399.00, "Productivity"),
                new Book("Sapiens", 2014, 599.00, "History"),
                new Book("The Pragmatic Programmer", 1999, 650.00, "Programming"),
                new Book("The Psychology of Money", 2020, 480.00, "Finance"),
                new Book("Rich Dad Poor Dad", 1997, 300.00, "Finance")
        );

        // -----------> print data using enhanced for loop

//        for (Book book : bookList) {
//            System.out.println(book.title +" "+ book.publicationYear +" "+ book.price +" "+ book.category);
//        }


        System.out.println("-----------------------------------------------");
        // --------> 1) Filtering : Books cheaper than $470
        List<Book> filterAmount = bookList.stream()
                .filter(book -> book.price < 470)
                .toList();

        filterAmount.forEach(book -> System.out.println(book.title + " - " + book.price));
        System.out.println("-----------------------------------------------");


        // ---------> 2) Mapping : Convert book titles to uppercase

        Stream<String> titleUpperCase = bookList.stream()
                .map(book -> book.title.toUpperCase());

        titleUpperCase.forEach(System.out::println);
        System.out.println("-----------------------------------------------");


        // ----------> 3) Sorting : Books by publishing date

        Stream<Book> sortedBooks = bookList.stream()
                .sorted(Comparator.comparingInt(book -> book.publicationYear));

        sortedBooks.forEach(book -> System.out.println(book.title + " - " + book.publicationYear));
        System.out.println("-----------------------------------------------");


        // ------------> 4) Skip : skip first 3 books

        Stream<Book> afterSkippingThree = bookList.stream()
                .skip(3);

        afterSkippingThree.forEach(book -> System.out.println(book.title + " - " + book.publicationYear));
        System.out.println("-----------------------------------------------");


        // -------------> 5) Limit : Display first three books only

        Stream<Book> limitOnBook = bookList.stream()
                .limit(3);

        limitOnBook.forEach(book -> System.out.println(book.title + " - " + book.publicationYear));
        System.out.println("-----------------------------------------------");
    }
}
