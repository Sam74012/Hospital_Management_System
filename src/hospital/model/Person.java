package hospital.model;

/** Common parent class for people managed by the hospital. */
public abstract class Person {
    private final int id;
    private String name;
    private int age;
    private String phone;

    protected Person(int id, String name, int age, String phone) {
        this.id = id;
        setName(name);
        setAge(age);
        setPhoneNumber(phone);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phone;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age must be a non-negative integer.");
        }
        this.age = age;
    }

    public void setPhoneNumber(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits.");
        }
        this.phone = phone;
    }

    public abstract String getRole();

    public String summary() {
        return getRole() + " | ID: " + id + " | Name: " + name + " | Age: " + age + " | Phone: " + phone;
    }
}