package modals;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Setter
@Getter

public class Rental {
    Integer id;
    Integer readerId;
    Integer bookId;
    LocalDate issueDate;
    LocalDate returnDate;
}



























