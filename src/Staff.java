import java.util.UUID;

abstract public class Staff {
  private UUID staffID;
  private String name;
  private int role; // 1 = President, 2 = Department Head, 3 = Professor

  // Constructor
  public Staff(String name, int role) {
    this.name = name;
    this.role = role;
    this.staffID = UUID.randomUUID();
  }

  // Getters & Setters
  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getRole() {
    return this.role;
  }

  public void setRole(int role) {
    this.role = role;
  }

  public UUID getStaffID() {
    return this.staffID;
  }

  @Override
  public boolean equals(Object other) {
    if (other instanceof Staff) {
      Staff otherStaff = (Staff) other;
      if (this.staffID.equals(otherStaff.getStaffID()))
        return true;
    }

    return false;
  }

  @Override
  public int hashCode() {
    return staffID.hashCode();
  }
}
