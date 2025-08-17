package services.impl;

import exceptions.ReaderNotFoundException;
import modals.Reader;
import repositories.ReaderRepo;
import services.ReaderService;

public class ReaderServiceImpl implements ReaderService {
    private ReaderRepo readerRepo = ReaderRepo.INSTANCE;

    @Override
    public Reader findReaderByTicket(String libraryCardNumber) {
        Reader reader = readerRepo.findReaderByTicket(libraryCardNumber);


        if(reader == null)
            throw new ReaderNotFoundException("Reader not found!");

        return null;
    }
}
