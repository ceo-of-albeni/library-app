package services.impl;

import modals.Reader;
import services.LibraryService;
import services.ReaderService;

import java.time.LocalDate;

public class LibraryServiceImpl implements LibraryService {
    @Override
    public void issueBookToReader(String libraryCardNumber, Integer bookId, LocalDate issueDate, LocalDate returnDate) {
        Reader reader = ReaderService.INSTANCE.findReaderByTicket(libraryCardNumber);
    }
}
