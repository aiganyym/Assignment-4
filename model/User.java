package model;

public abstract class User {
    protected String name;
    protected String phone;

    public User(String name, String phone) {
        setName(name);
        setPhone(phone);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }
        this.phone = phone.trim();
    }


    public void displayBasic() {
        System.out.println("Name: " + name + " | Phone: " + phone);
    }


    public abstract String getRole();

    public void displayInfo() {
        System.out.print("[" + getRole() + "] ");
        displayBasic();
    }
}
