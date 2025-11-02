package repository;

import java.sql.SQLException;
import java.util.List;

public interface CrudRepository <T,ID> extends SuperRepository{


    Boolean save(T entity) throws SQLException;
    Boolean update(T entity) throws SQLException;
    Boolean delete(ID id) throws SQLException;
    T search(ID id) throws SQLException;
    List<T>getAll() throws SQLException;
}
