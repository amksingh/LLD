package repo;

import domain.Book;
import domain.BookCopy;
import domain.Member;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LibraryRepository {

    private Map<String, Book> map = new ConcurrentHashMap<>();
    private Map<String, BookCopy> bookCopyMap = new ConcurrentHashMap<>();
    private Map<String, Member> memberMap = new ConcurrentHashMap<>();

    public void save(Book book){
        map.put(book.getIsbn(), book);
    }

    public void saveBookCopies(BookCopy bookCopy) {
        bookCopyMap.put(bookCopy.getBarcode(), bookCopy);
    }

    public void saveMember(Member member) {
        memberMap.put(member.getMemberId(), member);
    }

    public Book findBookByIsbn(String bookIsbn) {
        return map.get(bookIsbn);
    }

    public Member findMemberById(String memberId) {
        return memberMap.get(memberId);
    }

    public Book getBookByIsbn(String bookIsbn) {
        return map.get(bookIsbn);
    }

    public BookCopy getBookCopyByBarcode(String barcode) {
        return bookCopyMap.get(barcode);
    }
}
