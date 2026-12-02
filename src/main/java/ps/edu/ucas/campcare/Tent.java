package ps.edu.ucas.campcare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A tent in a camp block with a maximum number of people. */
public class Tent {

    private final String code;
    private final int capacity;
    private final List<Family> families = new ArrayList<>();

    public Tent(String code, int capacity) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Tent code is required");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.code = code;
        this.capacity = capacity;
    }

    public String getCode() {
        return code;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupants() {
        int total = 0;
        for (Family f : families) {
            total += f.getMembers();
        }
        return total;
    }

    public int getFreePlaces() {
        return capacity - getOccupants();
    }

    public boolean isEmpty() {
        return families.isEmpty();
    }

    public List<Family> getFamilies() {
        return Collections.unmodifiableList(families);
    }

    void add(Family family) {
        families.add(family);
    }
}
