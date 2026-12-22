package controller;

import domain.Book;
import domain.BookCopy;
import domain.Member;
import service.LibraryService;

public class LibraryController {
    private LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    public  void addBook(Book book){
        System.out.println("adding the book to the library catalog");
        libraryService.addBook(book);
        System.out.println("book has been added");
    }

    public  void addBookCopies(BookCopy bookCopy){
        System.out.println("adding the copies of the book");
        libraryService.addBookCopies(bookCopy);
    }

    public  void addMember(Member member){
        libraryService.addMember(member);
    }
}
