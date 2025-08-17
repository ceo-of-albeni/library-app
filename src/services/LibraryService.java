package services;

import java.time.LocalDate;

public interface LibraryService {

    void issueBookToReader(String libraryCardNumber, Integer bookId, LocalDate issueDate, LocalDate returnDate);
}
