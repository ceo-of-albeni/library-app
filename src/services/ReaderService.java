package services;

import modals.Reader;
import repositories.ReaderRepo;

public interface ReaderService {
    public static final ReaderRepo INSTANCE = new ReaderRepo() {
        @Override
        public Reader findReaderByTicket(String libraryCardNumber) {
            return null;
        }
    };

    Reader findReaderByTicket(String libraryCardNumber);
}
