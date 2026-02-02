package model;

public class Employee extends User {
    private String position;

    public Employee(String name, String phone, String position) {
        super(name, phone);
        setPosition(position);
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        this.position = position.trim();
    }

    @Override
    public String getRole() {
        return "Employee";
    }

    @Override
    public void displayInfo() {
        System.out.print("[Employee] ");
        displayBasic();
        System.out.println(" | Position: " + position);
    }
}
