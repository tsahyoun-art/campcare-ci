package ps.edu.ucas.campcare;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/** Stores families and rejects duplicate registrations by ID number (User Stories #4, #5, #6). */
public class FamilyRegistry {

    private final Map<String, Family> families = new LinkedHashMap<>();

    /** Registers a family; throws if a family with the same ID number already exists. */
    public void register(Family family) {
        if (families.containsKey(family.getHeadIdNumber())) {
            throw new IllegalStateException("A family with this ID number already exists");
        }
        families.put(family.getHeadIdNumber(), family);
    }

    public Optional<Family> findById(String idNumber) {
        return Optional.ofNullable(families.get(idNumber));
    }

    /** Searches by ID, name or phone; the query must have at least 3 characters. */
    public List<Family> search(String query) {
        if (query == null || query.trim().length() < 3) {
            throw new IllegalArgumentException("Type at least 3 characters to search");
        }
        String q = query.trim().toLowerCase(Locale.ROOT);
        List<Family> result = new ArrayList<>();
        for (Family f : families.values()) {
            boolean matches = f.getHeadIdNumber().contains(q)
                    || f.getHeadName().toLowerCase(Locale.ROOT).contains(q)
                    || (f.getPhone() != null && f.getPhone().contains(q));
            if (matches) {
                result.add(f);
            }
        }
        return result;
    }

    public int count() {
        return families.size();
    }

    public int totalMembers() {
        int total = 0;
        for (Family f : families.values()) {
            total += f.getMembers();
        }
        return total;
    }

    public long countWithSpecialNeeds() {
        return families.values().stream().filter(Family::hasSpecialNeeds).count();
    }
}
