package domain;

import java.util.UUID;

public class BookCopy {

    private UUID barcode;
    private Book book;
    private BookStatus bookStatus;

    public BookCopy(Book book) {
        this.barcode = UUID.randomUUID();
        this.book = book;
        this.bookStatus = BookStatus.AVAILABLE;
    }

    public UUID getBarcode() {
        return barcode;
    }

    public Book getBook() {
        return book;
    }

    public BookStatus getBookStatus() {
        return bookStatus;
    }

    public void setBookStatus(BookStatus bookStatus) {
        this.bookStatus = bookStatus;
    }

    @Override
    public boolean equals(Object other){
      if(other instanceof  BookCopy copy){
          if(copy.getBarcode() == this.getBarcode()){
              return  true;
          }else{
              return false;
          }
      }
        return false;
    }

    @Override
    public int hashCode() {
        return this.getBarcode().hashCode();
    }
}
