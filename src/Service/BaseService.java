package Service;

import java.util.ArrayList;
import java.util.List;
import Exception.EntityNotFoundException;
import Exception.EntityAlreadyExistException;

public abstract class BaseService<T , U , K>{
public List<T> items = new ArrayList<>();
    public void add(T t) {
        if (!items.contains(t)) {
            items.add(t);
        } else {
            throw new EntityAlreadyExistException("Entity already exists");
        }
    }
    public void remove(T t) {
        if (items.contains(t)) {
        items.remove(t);
    } else {
            throw new EntityNotFoundException("Entity not found");
        }
}
    public List<T> getAll() {
        if (!items.isEmpty()) {
            return items;
        }
        throw new EntityNotFoundException("Entity not found");
}
    public abstract void updateName(T t , K k);
    public abstract T findByID(U id);
    public abstract T findByName(K name);
}
