import ua.model.Agent;
import ua.model.Property;
import ua.repository.GenericRepository;

public class Main {
    public static void main(String[] args) {
        
        // --- 1. Репозиторій для АГЕНТІВ ---
        // Використовуємо лямбду: (agent -> agent.getPhone()) як IdentityExtractor
        GenericRepository<Agent> agentRepo = new GenericRepository<>(agent -> agent.getPhone());

        System.out.println("=== Робота з Агентами ===");
        Agent a1 = new Agent("Дмитро Ревега", "+380950197503");
        Agent a2 = new Agent("007", "+111222333");
        
        agentRepo.add(a1);
        agentRepo.add(a2);
        
        // Спроба додати дублікат (той самий номер телефону)
        Agent a3_duplicate = new Agent("Клон Дмитра", "+380950197503");
        agentRepo.add(a3_duplicate); // Має видати помилку

        // Пошук
        System.out.println("Знайдено агента: " + agentRepo.findByIdentity("+380950197503"));


        // --- 2. Репозиторій для НЕРУХОМОСТІ ---
        // Тут ID - це адреса. (Оскільки Property з Лаб 3 може не мати getAddress, використаємо toString або поле)
        // Припустимо, у вас Property має метод getAddress() або toString(). 
        // Я використаю toString() для прикладу, якщо у вас немає геттера.
        GenericRepository<Property> propertyRepo = new GenericRepository<>(prop -> prop.toString());

        System.out.println("\n=== Робота з Нерухомістю ===");
        try {
            // Створюємо прості об'єкти (використовуємо конструктор з Лаб 3)
            Property p1 = new Property("Чернівці, Головна", 100000, 50);
            Property p2 = new Property("Київ, Хрещатик", 500000, 100);

            propertyRepo.add(p1);
            propertyRepo.add(p2);

            System.out.println("Усі об'єкти: " + propertyRepo.getAll());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}