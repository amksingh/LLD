package service;

import domain.Book;
import domain.BookCopy;
import domain.LoanConfig;
import domain.Member;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class LibraryService {

    Map<UUID, Book> bookMap = new ConcurrentHashMap<>();
    Map<UUID, BookCopy> bookCopyMap = new ConcurrentHashMap<>();
    Map<UUID, Member> memberMap = new ConcurrentHashMap<>();

    public void addBook(Book book){
        System.out.println("adding book to the libaray catalog");
        bookMap.put(book.getIsbn(), book);
    }

    public  void addBookCopies(BookCopy bookCopy){
        System.out.println("adding book copies");
        bookCopyMap.put(bookCopy.getBarcode(), bookCopy);
    }

    public  void addMember(Member member){
        System.out.println("adding member to the library system");
        memberMap.put(member.getMemberId(), member);
    }

    public  boolean isMemberValid(UUID memberId){
        return memberMap.containsKey(memberId);
    }

    public  boolean isValidBookCopy(UUID barcode){
        return bookCopyMap.containsKey(barcode);
    }

    public Book getBookDetails(UUID bookIstb) {
        return bookMap.get(bookIstb);
    }

    public BookCopy getBookCopy(UUID barcode) {
        return bookCopyMap.get(barcode);
    }

    public Member getMember(UUID memberId) {
       return  memberMap.get(memberId);
    }
}
