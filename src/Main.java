import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // 1. Подготовка данных (хардкод, >= 10 элементов)
        List<Repair> repairs = List.of(
                new Repair(1, "Toyota", 15000.0, LocalDateTime.of(2023, 10, 1, 10, 0), LocalDateTime.of(2023, 10, 1, 18, 0)),
                new Repair(2, "BMW", 25000.0, LocalDateTime.of(2023, 10, 2, 9, 0), LocalDateTime.of(2023, 10, 3, 12, 0)),
                new Repair(3, "Toyota", 5000.0, LocalDateTime.of(2023, 10, 3, 8, 0), LocalDateTime.of(2023, 10, 3, 10, 0)),
                new Repair(4, "Audi", 120000.0, LocalDateTime.of(2023, 10, 4, 14, 0), LocalDateTime.of(2023, 10, 5, 14, 0)),
                new Repair(5, "Kia", 8000.0, LocalDateTime.of(2023, 10, 5, 11, 0), LocalDateTime.of(2023, 10, 5, 15, 30)),
                new Repair(6, "BMW", 28000.0, LocalDateTime.of(2023, 10, 6, 10, 0), LocalDateTime.of(2023, 10, 6, 20, 0)),
                new Repair(7, "Audi", 150000.0, LocalDateTime.of(2023, 10, 7, 8, 0), LocalDateTime.of(2023, 10, 9, 18, 0)),
                new Repair(8, "Ford", 9500.0, LocalDateTime.of(2023, 10, 8, 12, 0), LocalDateTime.of(2023, 10, 8, 16, 0)),
                new Repair(9, "Toyota", 12000.0, LocalDateTime.of(2023, 10, 9, 9, 0), LocalDateTime.of(2023, 10, 9, 13, 0)),
                new Repair(10, "Lada", 6000.0, LocalDateTime.of(2023, 10, 10, 15, 0), LocalDateTime.of(2023, 10, 10, 17, 0))
        );

        RepairService service = new RepairService();

        System.out.println("=== 2. Конвейеры Stream ===");
        System.out.println("Фильтр (cost >= 10000) + сортировка по id:");
        service.pipelineFilterSort(repairs).forEach(System.out::println);
        System.out.println("Средняя стоимость: " + service.pipelineAverageCost(repairs));
        System.out.println("Есть ли ремонт дороже 100000? " + service.pipelineAnyMatch(repairs));

        System.out.println("\n=== 3. Группировка по модели ===");
        service.groupByModel(repairs).forEach((model, list) ->
                System.out.println(model + ": " + list.size() + " шт.")
        );

        System.out.println("\n=== 4. Optional<Repair> ===");
        Optional<Repair> best = service.findBest(repairs);

        // 4.1 Через map + orElse (для отчета)
        String report = best.map(r -> "Лучший ремонт: " + r).orElse("Нет данных");
        System.out.println(report);

        // 4.2 Через orElseThrow (для пустого списка)
        try {
            Repair bestObj = best.orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
            System.out.println("Успешно получен объект: " + bestObj.getModel());
        } catch (NoSuchElementException e) {
            System.out.println("Исключение: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        // 4.3 Проверка на пустом списке
        System.out.println("\n--- Проверка на пустом списке ---");
        Optional<Repair> emptyBest = service.findBest(new ArrayList<>());
        System.out.println(emptyBest.map(r -> "Найден").orElse("Нет данных"));
        try {
            emptyBest.orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
        } catch (NoSuchElementException e) {
            System.out.println("Исключение (пустой список): " + e.getMessage());
        }

        System.out.println("\n=== 5. java.time: Duration ремонта ===");
        service.getDurations(repairs).forEach(System.out::println);

        System.out.println("\n=== 6. Files.lines ===");
        // Для теста создадим файл data.txt вручную или раскомментируйте:
        // List<Repair> fromFile = service.readFromFile("data.txt");
        // fromFile.forEach(System.out::println);
    }
}