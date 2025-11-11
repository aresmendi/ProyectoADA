package dao;

import java.util.List;
import java.util.Optional;

public interface Dao<T, K> {
	K create(T t);

	Optional<T> findById(K id);

	List<T> findAll();

	boolean update(T t);

	boolean delete(K id);
}
