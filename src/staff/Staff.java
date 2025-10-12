package staff;

abstract public class Staff {
  private String staffID;
  private String name;
  private int role; // 1 = Professor, 2 = Department Head, 3 = President

  // Constructor
  public Staff(String name, int role, String staffID) {
    this.name = name;
    this.role = role;
    this.staffID = staffID;
  }

  // overloaded constructor
  public Staff(String name, int role) {
    this.name = name;
    this.role = role;
    this.staffID = randomStaffIDGen();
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

  public String getStaffID() {
    return this.staffID;
  }

  private static String randomStaffIDGen() {
    return String.valueOf(100_000_000 + (int)(Math.random() * 900_000_000));
  }

  // Equals & HashCode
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