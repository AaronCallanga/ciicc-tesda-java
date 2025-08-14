package base;

import java.util.List;
import java.util.Optional;

/* T in base.Repository<T> now means “the type of the object this repository manages.”
Acts as a base interface for all the other repository
The <T> means this interface is generic.
T is just a placeholder for a type — you decide what the actual type will be when you use it.  */
public interface Repository<T> {
    T add (T t);
    Optional<T> getById(String id);
    void deleteById (String id);
    List<T> findAll();
    int getId();
}

