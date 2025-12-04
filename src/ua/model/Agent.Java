package ua.model;

public class Agent {
    private String name;
    private String phone; // Це буде наш ID

    public Agent(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getPhone() { return phone; }

    @Override
    public String toString() { return "Agent " + name + " (" + phone + ")"; }
}