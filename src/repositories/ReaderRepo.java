package repositories;

import modals.Reader;
import repositories.impl.ReaderRepoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface ReaderRepo {

//    public static final ReaderRepo INSTANCE = new ReaderRepo();
    ReaderRepo INSTANCE = new ReaderRepoImpl();
    Reader findReaderByTicket(String libraryCardNumber);


//    public Reader findReaderByTicket(String libraryCardNumber){
//        Reader reader = new Reader();
//        Connection conn = DbHelper.connect();
//        String sql = "select * from readers where libraryCardNumber = ?";
//        try {
//            PreparedStatement preparedStatement =conn.prepareStatement(sql);
//            preparedStatement.setString(1, libraryCardNumber);
//
//            ResultSet resultSet = preparedStatement.executeQuery();
//            while(resultSet.next()){
//                reader.setId(resultSet.getInt("id"));
//
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Reader Not Found.");
//        }
//
//        return reader;
//    }
}
