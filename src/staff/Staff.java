package staff;

import java.util.ArrayList;

// Exceptions
import exceptions.TooManyInstancesException;

// Main
import main.Main;

abstract public class Staff {
  // Instance Constants
  private static int TOTAL_PROFESSOR_INSTANCES = 0;
  private static int TOTAL_DEPARTMENT_HEAD_INSTANCES = 0;
  private static int TOTAL_PRESIDENT_INSTANCES = 0;
  private static ArrayList<Integer> STAFF_IDS = new ArrayList<>();

  // Instance Variables
  private String staffID;
  private String name;
  private int role; // 1 = Professor, 2 = Department Head, 3 = President

  // Constructors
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

  public Staff(String name, int role) throws TooManyInstancesException {
    if (getTotalInstances(role) >= Main.MAX_INSTANCES) {
      throw new TooManyInstancesException(
          "Too many instances of Professor. Maximum allowed is " + Main.MAX_INSTANCES);
    } else {
      incTotalInstances(role);
    }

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

  // Methods
  private String randomStaffIDGen() {
    int staffID = 100_000_000 + (int) (Math.random() * 900_000_000);
    if (STAFF_IDS.contains(staffID)) {
      return randomStaffIDGen();
    }

    STAFF_IDS.add(staffID);
    return String.valueOf(staffID);
  }

  private void incTotalInstances(int role) {
    if (role == 1) {
      TOTAL_PROFESSOR_INSTANCES++;
    } else if (role == 2) {
      TOTAL_DEPARTMENT_HEAD_INSTANCES++;
    } else if (role == 3) {
      TOTAL_PRESIDENT_INSTANCES++;
    }
  }

  public int getTotalInstances(int role) {
    if (role == 1) {
      return TOTAL_PROFESSOR_INSTANCES;
    } else if (role == 2) {
      return TOTAL_DEPARTMENT_HEAD_INSTANCES;
    } else if (role == 3) {
      return TOTAL_PRESIDENT_INSTANCES;
    }

    return 0;
  }

  // Override Methods
  @Override
  public String toString() {
    return "Staff{name=" + name + ", staffID=" + staffID + ", role=" + role + "}";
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