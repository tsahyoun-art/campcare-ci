package ps.edu.ucas.campcare;

import java.util.Objects;

/** A registered displaced family, identified by the head's 9-digit ID number. */
public final class Family {

    private final String headIdNumber;
    private final String headName;
    private final String phone;
    private int members;
    private boolean specialNeeds;

    public Family(String headIdNumber, String headName, String phone, int members, boolean specialNeeds) {
        if (headIdNumber == null || !headIdNumber.matches("\\d{9}")) {
            throw new IllegalArgumentException("ID number must be exactly 9 digits");
        }
        if (headName == null || headName.isBlank()) {
            throw new IllegalArgumentException("Head name is required");
        }
        if (members < 1) {
            throw new IllegalArgumentException("A family must have at least one member");
        }
        this.headIdNumber = headIdNumber;
        this.headName = headName.trim();
        this.phone = phone;
        this.members = members;
        this.specialNeeds = specialNeeds;
    }

    public String getHeadIdNumber() {
        return headIdNumber;
    }

    public String getHeadName() {
        return headName;
    }

    public String getPhone() {
        return phone;
    }

    public int getMembers() {
        return members;
    }

    public boolean hasSpecialNeeds() {
        return specialNeeds;
    }

    public void setMembers(int members) {
        if (members < 1) {
            throw new IllegalArgumentException("A family must have at least one member");
        }
        this.members = members;
    }

    public void setSpecialNeeds(boolean specialNeeds) {
        this.specialNeeds = specialNeeds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Family)) {
            return false;
        }
        return headIdNumber.equals(((Family) o).headIdNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(headIdNumber);
    }
}
