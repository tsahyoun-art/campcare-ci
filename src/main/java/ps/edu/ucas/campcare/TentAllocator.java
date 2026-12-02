package ps.edu.ucas.campcare;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/** Assigns families to tents without exceeding capacity (User Stories #7, #8). */
public class TentAllocator {

    private final Map<String, Tent> tents = new LinkedHashMap<>();
    private final Map<String, Tent> tentOfFamily = new HashMap<>();

    public void addTent(Tent tent) {
        if (tents.containsKey(tent.getCode())) {
            throw new IllegalStateException("Tent " + tent.getCode() + " already exists");
        }
        tents.put(tent.getCode(), tent);
    }

    /** Assigns a family to a tent; fails if the tent is unknown, full, or the family already has a tent. */
    public void assign(Family family, String tentCode) {
        Tent tent = tents.get(tentCode);
        if (tent == null) {
            throw new IllegalArgumentException("Unknown tent " + tentCode);
        }
        if (tentOfFamily.containsKey(family.getHeadIdNumber())) {
            throw new IllegalStateException("This family is already assigned to tent "
                    + tentOfFamily.get(family.getHeadIdNumber()).getCode());
        }
        if (family.getMembers() > tent.getFreePlaces()) {
            throw new IllegalStateException("This tent is full");
        }
        tent.add(family);
        tentOfFamily.put(family.getHeadIdNumber(), tent);
    }

    public Tent tentOf(Family family) {
        return tentOfFamily.get(family.getHeadIdNumber());
    }

    /** Returns counts of free, occupied (not full) and full tents. */
    public Map<String, Integer> occupancy() {
        int free = 0;
        int occupied = 0;
        int full = 0;
        for (Tent t : tents.values()) {
            if (t.isEmpty()) {
                free++;
            } else if (t.getFreePlaces() == 0) {
                full++;
            } else {
                occupied++;
            }
        }
        Map<String, Integer> result = new LinkedHashMap<>();
        result.put("free", free);
        result.put("occupied", occupied);
        result.put("full", full);
        return result;
    }
}
