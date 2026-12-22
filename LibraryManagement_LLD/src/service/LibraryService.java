package service;

import domain.Book;
import domain.BookCopy;
import domain.LoanConfig;
import domain.Member;
import repo.LibraryRepository;
import repo.LoanRepository;

public class LibraryService {

    private LoanConfig loanConfig;
    private LibraryRepository libraryRepository;
    private LoanRepository loanRepository;

    public LibraryService(LibraryRepository libraryRepository, LoanConfig loanConfig) {
        this.libraryRepository = libraryRepository;
        this.loanConfig = loanConfig;
    }

    public void addBook(Book book) {
        libraryRepository.save(book);
    }

    public void addBookCopies(BookCopy bookCopy) {
        libraryRepository.saveBookCopies(bookCopy);
    }


    public void addMember(Member member) {
        System.out.println("adding member to the repository");
        libraryRepository.saveMember(member);
    }

    public Book findBookByIsbn(String bookIsbn) {
        return libraryRepository.findBookByIsbn(bookIsbn);
    }

    public boolean isValidMember(String memberId) {
        Member member = libraryRepository.findMemberById(memberId);
        if(member == null){
            System.out.println("No member is been found with this id");
            return false;
        }
        int acitveLoan = loanRepository.findActiveLoanCount(memberId);
        if(acitveLoan < loanConfig.getMaxActiveLoan()){
            return true;
        }else{
            System.out.println("member already have more than max active loan");
            return false;
        }
    }

    public Book getBookByIsbn(String bookIsbn) {
        return libraryRepository.getBookByIsbn(bookIsbn);
    }

    public BookCopy findBookCopyByBarcode(String barcode) {
        return libraryRepository.getBookCopyByBarcode(barcode);
    }
}
