package repositories;

import java.time.LocalDate;

public class LibraryRepo {

    public static final LibraryRepo INSTANCE = new LibraryRepo();

    public void issueBookToReader(String libraryCardNumber, Integer bookId, LocalDate issueDate, LocalDate returnDate){

    }
}
