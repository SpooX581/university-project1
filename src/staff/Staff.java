package staff;

// School
import school.University;

// Exceptions
import exceptions.TooManyInstancesException;

// Main
import main.Main;

abstract public class Staff {
  // Instance Constants
  private static int TOTAL_PROFESSOR_INSTANCES = 0;
  private static int TOTAL_DEPARTMENT_HEAD_INSTANCES = 0;
  private static int TOTAL_PRESIDENT_INSTANCES = 0;

  // Instance Variables
  private String staffID;
  private String name;
  private int role; // 1 = Professor, 2 = Department Head, 3 = President
  private University university;

  // Constructor
  public Staff(String name, int role, String staffID) throws TooManyInstancesException {
    if (getTotalInstances(role) >= Main.MAX_INSTANCES) {
      throw new TooManyInstancesException(
          "Too many instances of Professor. Maximum allowed is " + Main.MAX_INSTANCES);
    } else {
      incTotalInstances(role);
    }

    this.name = name;
    this.role = role;
    this.staffID = staffID;
  }

  // overloaded constructor
  public Staff(String name, int role) throws TooManyInstancesException {
    if (getTotalInstances(role) >= Main.MAX_INSTANCES) {
      throw new TooManyInstancesException(
          "Too many instances of Professor. Maximum allowed is " + Main.MAX_INSTANCES);
    } else {
      incTotalInstances(role);
    }

    this.name = name;
    this.role = role;
    this.staffID = randomStaffIDGen(university, role);
  }

  public Staff(String name, int role, University university) throws TooManyInstancesException {
    if (getTotalInstances(role) >= Main.MAX_INSTANCES) {
      throw new TooManyInstancesException(
          "Too many instances of Professor. Maximum allowed is " + Main.MAX_INSTANCES);
    } else {
      incTotalInstances(role);
    }

    this.name = name;
    this.role = role;
    this.staffID = randomStaffIDGen(university, role);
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

  private static String randomStaffIDGen(University university, int role) {
    return String.valueOf(100_000_000 + (int) (Math.random() * 900_000_000));
  }

  private static void incTotalInstances(int role) {
    if (role == 1) {
      TOTAL_PROFESSOR_INSTANCES++;
    } else if (role == 2) {
      TOTAL_DEPARTMENT_HEAD_INSTANCES++;
    } else if (role == 3) {
      TOTAL_PRESIDENT_INSTANCES++;
    }
  }

  public static int getTotalInstances(int role) {
    if (role == 1) {
      return TOTAL_PROFESSOR_INSTANCES;
    } else if (role == 2) {
      return TOTAL_DEPARTMENT_HEAD_INSTANCES;
    } else if (role == 3) {
      return TOTAL_PRESIDENT_INSTANCES;
    }

    return 0;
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