package repositories;

import modals.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRepo {

    public static final BookRepo INSTANCE = new BookRepo();

    public Book findBookById(Integer bookId){
        Book book = new Book();
        Connection conn = DbHelper.connect();
        String sql = "select * from books where bookId = ?";
        try {
            PreparedStatement preparedStatement =conn.prepareStatement(sql);
            preparedStatement.setInt(1, bookId);

            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthorId(resultSet.getInt("authorId"));
                book.setPrice(resultSet.getDouble("price"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Book Not Found.");
        }

        return book;
    }
}
