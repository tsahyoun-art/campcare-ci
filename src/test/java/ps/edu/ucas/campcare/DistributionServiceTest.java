package ps.edu.ucas.campcare;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DistributionServiceTest {

    private DistributionService foodBaskets;
    private Family eligibleFamily;
    private Family otherFamily;
    private final LocalDateTime now = LocalDateTime.of(2026, 12, 5, 10, 30);

    @BeforeEach
    void setUp() {
        foodBaskets = new DistributionService("Food basket");
        eligibleFamily = new Family("401234567", "Ahmad Saleh", "0599111222", 6, true);
        otherFamily = new Family("402345678", "Mona Khalil", "0597333444", 4, false);
        foodBaskets.addEligible(eligibleFamily);
    }

    @Test
    void recordsReceivedAid() {
        foodBaskets.markReceived(eligibleFamily, now);
        assertTrue(foodBaskets.hasReceived(eligibleFamily));
        assertEquals(1, foodBaskets.receivedCount());
        assertEquals(0, foodBaskets.waitingCount());
    }

    @Test
    void preventsDoubleAid() {
        foodBaskets.markReceived(eligibleFamily, now);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> foodBaskets.markReceived(eligibleFamily, now.plusHours(1)));
        assertTrue(e.getMessage().startsWith("This family already received this aid"));
        assertEquals(1, foodBaskets.receivedCount());
    }

    @Test
    void rejectsFamilyThatIsNotEligible() {
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> foodBaskets.markReceived(otherFamily, now));
        assertEquals("Not eligible for this distribution", e.getMessage());
        assertFalse(foodBaskets.hasReceived(otherFamily));
    }

    @Test
    void countsWaitingFamilies() {
        foodBaskets.addEligible(otherFamily);
        assertEquals(2, foodBaskets.waitingCount());
        assertEquals("Food basket", foodBaskets.getAidType());
    }

    @Test
    void requiresAidType() {
        assertThrows(IllegalArgumentException.class, () -> new DistributionService(" "));
        assertThrows(IllegalArgumentException.class, () -> new DistributionService(null));
    }
}
