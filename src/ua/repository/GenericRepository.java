package ua.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenericRepository<T> {
    // Колекція для збереження: Ключ = ID (String), Значення = Об'єкт (T)
    private final Map<String, T> storage = new HashMap<>();
    private final IdentityExtractor<T> extractor;

    // Конструктор приймає "правило", як витягувати ID
    public GenericRepository(IdentityExtractor<T> extractor) {
        this.extractor = extractor;
    }

    public void add(T entity) {
        String id = extractor.extract(entity);
        if (storage.containsKey(id)) {
            System.out.println("ПОМИЛКА: Об'єкт з ID '" + id + "' вже існує! Дублікат пропущено.");
        } else {
            storage.put(id, entity);
            System.out.println("Додано об'єкт з ID: " + id);
        }
    }

    public void remove(String id) {
        if (storage.containsKey(id)) {
            storage.remove(id);
            System.out.println("Видалено об'єкт з ID: " + id);
        } else {
            System.out.println("Не знайдено об'єкта для видалення з ID: " + id);
        }
    }

    public T findByIdentity(String id) {
        return storage.get(id);
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }
}