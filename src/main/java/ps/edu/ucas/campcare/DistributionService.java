package ps.edu.ucas.campcare;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/** One aid distribution: eligible families and who already received (User Stories #9, #10). */
public class DistributionService {

    private final String aidType;
    private final Set<String> eligible = new HashSet<>();
    private final Map<String, LocalDateTime> received = new LinkedHashMap<>();

    public DistributionService(String aidType) {
        if (aidType == null || aidType.isBlank()) {
            throw new IllegalArgumentException("Aid type is required");
        }
        this.aidType = aidType;
    }

    public String getAidType() {
        return aidType;
    }

    public void addEligible(Family family) {
        eligible.add(family.getHeadIdNumber());
    }

    /** Marks a family as received; prevents double aid and aid for non-eligible families. */
    public void markReceived(Family family, LocalDateTime when) {
        String id = family.getHeadIdNumber();
        if (!eligible.contains(id)) {
            throw new IllegalStateException("Not eligible for this distribution");
        }
        if (received.containsKey(id)) {
            throw new IllegalStateException("This family already received this aid on " + received.get(id));
        }
        received.put(id, when);
    }

    public boolean hasReceived(Family family) {
        return received.containsKey(family.getHeadIdNumber());
    }

    public int receivedCount() {
        return received.size();
    }

    public int waitingCount() {
        return eligible.size() - received.size();
    }
}
