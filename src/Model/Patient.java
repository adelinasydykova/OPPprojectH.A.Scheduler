package model;

public class Patient extends Person {
    private String email;
    private String phone;
    private int age;

    public Patient(int id, String name, String email, String phone, int age) {
        super(id, name);
        this.email = email;
        this.phone = phone;
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String getInfo() {
        return "Patient: " + getName() + ", Age: " + age + ", Email: " + email;
    }
}