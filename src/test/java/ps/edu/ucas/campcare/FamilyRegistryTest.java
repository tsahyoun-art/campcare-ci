package ps.edu.ucas.campcare;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FamilyRegistryTest {

    private FamilyRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new FamilyRegistry();
        registry.register(new Family("401234567", "Ahmad Saleh", "0599111222", 6, true));
        registry.register(new Family("402345678", "Mona Khalil", "0597333444", 4, false));
    }

    @Test
    void registersNewFamily() {
        registry.register(new Family("403456789", "Omar Nasser", "0598555666", 3, false));
        assertEquals(3, registry.count());
    }

    @Test
    void rejectsDuplicateIdNumber() {
        Family duplicate = new Family("401234567", "Someone Else", "0590000000", 2, false);
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> registry.register(duplicate));
        assertEquals("A family with this ID number already exists", e.getMessage());
        assertEquals(2, registry.count());
    }

    @Test
    void rejectsInvalidIdNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Family("12345", "Ali", "059", 2, false));
        assertThrows(IllegalArgumentException.class, () -> new Family(null, "Ali", "059", 2, false));
    }

    @Test
    void rejectsMissingNameOrMembers() {
        assertThrows(IllegalArgumentException.class, () -> new Family("404567890", " ", "059", 2, false));
        assertThrows(IllegalArgumentException.class, () -> new Family("404567890", "Ali", "059", 0, false));
    }

    @Test
    void searchesByNameIdAndPhone() {
        assertEquals(1, registry.search("mona").size());
        assertEquals(1, registry.search("4012").size());
        assertEquals(1, registry.search("0597").size());
        assertTrue(registry.search("zzz").isEmpty());
    }

    @Test
    void searchNeedsAtLeastThreeCharacters() {
        assertThrows(IllegalArgumentException.class, () -> registry.search("ab"));
        assertThrows(IllegalArgumentException.class, () -> registry.search(null));
    }

    @Test
    void findsAndEditsFamily() {
        Family f = registry.findById("402345678").orElseThrow();
        f.setMembers(5);
        f.setSpecialNeeds(true);
        assertEquals(5, registry.findById("402345678").orElseThrow().getMembers());
        assertFalse(registry.findById("999999999").isPresent());
        assertThrows(IllegalArgumentException.class, () -> f.setMembers(0));
    }

    @Test
    void computesStatistics() {
        assertEquals(10, registry.totalMembers());
        assertEquals(1, registry.countWithSpecialNeeds());
    }

    @Test
    void familiesAreEqualByIdNumber() {
        Family a = new Family("405678901", "A", "1", 1, false);
        Family b = new Family("405678901", "B", "2", 2, true);
        Family c = new Family("406789012", "A", "1", 1, false);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertEquals("A", a.getHeadName());
        assertEquals("1", a.getPhone());
    }
}
