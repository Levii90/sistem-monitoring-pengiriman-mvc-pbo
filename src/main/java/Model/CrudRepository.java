package Model;

import java.util.List;

public interface CrudRepository<T> {
    boolean insert(T data);
    boolean update(T data);
    boolean delete(int id);
    List<T> getAll();
    List<T> search(String keyword);
}
