package dao;
import java.util.*;
public interface Idao<T> {
		T findById(int id);
		List<T> getAll();
		void update(T object);
		void add(T object);
		void delete(T object);
}
