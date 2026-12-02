package ps.edu.ucas.campcare;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TentAllocatorTest {

    private TentAllocator allocator;
    private Family bigFamily;
    private Family smallFamily;

    @BeforeEach
    void setUp() {
        allocator = new TentAllocator();
        allocator.addTent(new Tent("B-12", 8));
        allocator.addTent(new Tent("B-13", 6));
        allocator.addTent(new Tent("B-14", 4));
        bigFamily = new Family("401234567", "Ahmad Saleh", "0599111222", 6, false);
        smallFamily = new Family("402345678", "Mona Khalil", "0597333444", 2, false);
    }

    @Test
    void assignsFamilyToFreeTent() {
        allocator.assign(bigFamily, "B-12");
        assertEquals("B-12", allocator.tentOf(bigFamily).getCode());
        assertEquals(2, allocator.tentOf(bigFamily).getFreePlaces());
    }

    @Test
    void rejectsFamilyWhenTentIsFull() {
        allocator.assign(bigFamily, "B-13");
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> allocator.assign(smallFamily, "B-13"));
        assertEquals("This tent is full", e.getMessage());
    }

    @Test
    void rejectsSecondTentForSameFamily() {
        allocator.assign(smallFamily, "B-12");
        assertThrows(IllegalStateException.class, () -> allocator.assign(smallFamily, "B-14"));
    }

    @Test
    void rejectsUnknownOrDuplicateTent() {
        assertThrows(IllegalArgumentException.class, () -> allocator.assign(smallFamily, "Z-99"));
        assertThrows(IllegalStateException.class, () -> allocator.addTent(new Tent("B-12", 5)));
        assertThrows(IllegalArgumentException.class, () -> new Tent("", 5));
        assertThrows(IllegalArgumentException.class, () -> new Tent("C-1", 0));
    }

    @Test
    void reportsOccupancy() {
        allocator.assign(bigFamily, "B-13");
        allocator.assign(smallFamily, "B-12");
        Map<String, Integer> occupancy = allocator.occupancy();
        assertEquals(1, occupancy.get("free"));
        assertEquals(1, occupancy.get("occupied"));
        assertEquals(1, occupancy.get("full"));
        assertEquals(8, allocator.tentOf(smallFamily).getCapacity());
        assertEquals(1, allocator.tentOf(smallFamily).getFamilies().size());
    }
}
