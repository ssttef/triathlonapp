package triathlon.repository;
import triathlon.model.Entity;

public interface Repository<ID, T extends Entity<ID>> {
    void add(T entity);
    void delete(ID id);
    void update(T entity, ID id);
    T findOne(ID id);
    Iterable<T> findAll();
}