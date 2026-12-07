import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RepairServiceTest {

    private final RepairService service = new RepairService();
    private final List<Repair> repairs = List.of(
            new Repair(1, "Toyota", 15000.0, LocalDateTime.of(2023, 10, 1, 10, 0), LocalDateTime.of(2023, 10, 1, 18, 0)),
            new Repair(2, "BMW", 25000.0, LocalDateTime.of(2023, 10, 2, 9, 0), LocalDateTime.of(2023, 10, 3, 12, 0)),
            new Repair(3, "Audi", 120000.0, LocalDateTime.of(2023, 10, 4, 14, 0), LocalDateTime.of(2023, 10, 5, 14, 0))
    );

    @Test
    void testPipelineFilterSort() {
        List<Repair> result = service.pipelineFilterSort(repairs);
        assertEquals(3, result.size());
        assertEquals(1, result.get(0).getId());
        assertEquals(2, result.get(1).getId());
        assertEquals(3, result.get(2).getId());
    }

    @Test
    void testAverageCostAndAnyMatch() {
        assertEquals(53333.33, service.pipelineAverageCost(repairs), 0.01);
        assertTrue(service.pipelineAnyMatch(repairs));
    }

    @Test
    void testGroupByModel() {
        Map<String, List<Repair>> grouped = service.groupByModel(repairs);
        assertEquals(3, grouped.size());
        assertTrue(grouped.containsKey("Toyota"));
    }

    @Test
    void testFindBest() {
        Optional<Repair> best = service.findBest(repairs);
        assertTrue(best.isPresent());
        assertEquals(120000.0, best.get().getCost());

        assertFalse(service.findBest(new ArrayList<>()).isPresent());
    }

    @Test
    void testDurations() {
        List<String> durations = service.getDurations(repairs);
        assertEquals("ID 1: 8 ч.", durations.get(0));
        assertEquals("ID 2: 27 ч.", durations.get(1));
    }
}
