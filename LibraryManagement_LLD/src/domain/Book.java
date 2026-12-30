package domain;

import java.util.*;

public class Book {
    private UUID isbn;
    private String title;
    private String author;
    private String publicationYear;

    private List<BookCopy> copyList;
    Queue<BorrowRequest> requestQueue;

    public Book(String title, String author, String publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isbn = UUID.randomUUID();
        this.copyList = new ArrayList<>();
        this.requestQueue = new ArrayDeque<>();
    }

    public  void addBookCopy(BookCopy copy){
        this.copyList.add(copy);
    }

    public void addRequest(BorrowRequest request){
        this.requestQueue.offer(request);
    }

    public UUID getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public Optional<BookCopy> getAvailableCopy() {
        return copyList.stream()
                .filter(Objects::nonNull)
                .filter(copy -> copy.isAvailable())
                .findFirst();
    }

    public Queue<BorrowRequest> getRequestQueue(){
        return  requestQueue;
    }

    public BorrowRequest getIsBookReservedForMember(UUID id) {
        return requestQueue.stream()
                .filter(Objects::nonNull)
                .filter(request -> request.getStatus().equals(RequestStatus.ALLOCATED))
                .findFirst().orElse(null);
    }

    public BookCopy getReservedCopy() {
        return copyList.stream().filter(Objects::nonNull)
                .filter(copy -> copy.isReserved())
                .findAny().orElse(null);
    }

    public BorrowRequest getActivePendingRequestInQeuue(UUID id) {
        return requestQueue.stream().filter(Objects::nonNull)
                .filter(request -> request.getMemberId().equals(id)).findAny().orElse(null);
    }

    public  void
    getPendingRequestCount(){
        System.out.println("Total pending request count is ___________"+requestQueue.size());
    }
}
