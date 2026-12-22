package domain;

import java.util.*;

public class Book {

    private UUID isbn;
    private String title;
    private String author;
    private int publicationYear;

    private List<BookCopy> copies;
    private Queue<BorrowRequest> waitingList;

    public Book(String author, int publicationYear, String title) {
        this.isbn = UUID.randomUUID();
        this.author = author;
        this.publicationYear = publicationYear;
        this.title = title;
        this.copies = new ArrayList<>();
        this.waitingList = new ArrayDeque<>();
    }

    public  void addCopy(BookCopy bookCopy){
        copies.add(bookCopy);
    }

    public  void getCopies(){
        Collections.unmodifiableList(copies);
    }

    public  Queue<BorrowRequest> getWaitingList(){
        return waitingList;
    }

    public UUID getIsbn() {
        return isbn;
    }

    public BookCopy isBookCopyAvailable() {
        BookCopy copy = copies.stream().filter(bookCopy -> bookCopy.getBookStatus().equals(BookStatus.AVAILABLE))
                .findFirst().orElse(null);
        return copy;

    }

    public void addRequestToWaitingList(BorrowRequest request) {
        this.waitingList.offer(request);
    }

    public BorrowRequest isPendingRequest() {
        BorrowRequest request = waitingList.stream().filter(borrowRequest ->
                borrowRequest.getBorrowStatus().equals(BorrowStatus.WAITING)).findFirst().orElse(null);
        return request;
    }

    public BookCopy getAvailableCopy() {
        BookCopy copy = copies.stream().filter(bookCopy -> bookCopy.getBookStatus().equals(BookStatus.AVAILABLE))
                .findFirst().orElse(null);
        return copy;
    }
}
