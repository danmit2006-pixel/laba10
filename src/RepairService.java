import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RepairService {

    // 2. Три конвейера Stream
    public List<Repair> pipelineFilterSort(List<Repair> repairs) {
        // Фильтр: cost >= 10000, Сортировка: по id
        return repairs.stream()
                .filter(r -> r.getCost() >= 10000)
                .sorted(Comparator.comparingInt(Repair::getId))
                .collect(Collectors.toList());
    }

    public double pipelineAverageCost(List<Repair> repairs) {
        return repairs.stream()
                .mapToDouble(Repair::getCost)
                .average()
                .orElse(0.0);
    }

    public boolean pipelineAnyMatch(List<Repair> repairs) {
        return repairs.stream().anyMatch(r -> r.getCost() > 100000);
    }

    // 3. groupingBy по полю варианта (model)
    public Map<String, List<Repair>> groupByModel(List<Repair> repairs) {
        return repairs.stream().collect(Collectors.groupingBy(Repair::getModel));
    }

    // 4. Optional<Repair> findBest через max(Comparator)
    public Optional<Repair> findBest(List<Repair> repairs) {
        return repairs.stream().max(Comparator.comparingDouble(Repair::getCost));
    }

    // 5. java.time: Duration ремонта (в часах)
    public List<String> getDurations(List<Repair> repairs) {
        return repairs.stream()
                .map(r -> "ID " + r.getId() + ": " + Duration.between(r.getStart(), r.getEnd()).toHours() + " ч.")
                .collect(Collectors.toList());
    }

    // 6. Files.lines + Stream для файла варианта
    // Формат файла: id;model;cost;start;end (даты в ISO: 2023-10-01T10:00)
    public List<Repair> readFromFile(String filename) {
        try (Stream<String> lines = Files.lines(Paths.get(filename))) {
            return lines.map(line -> {
                String[] p = line.split(";");
                return new Repair(
                        Integer.parseInt(p[0].trim()),
                        p[1].trim(),
                        Double.parseDouble(p[2].trim()),
                        LocalDateTime.parse(p[3].trim()),
                        LocalDateTime.parse(p[4].trim())
                );
            }).collect(Collectors.toList());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
