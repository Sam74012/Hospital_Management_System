package hospital.model;

public class Patient extends Person {
    private String ailment, bloodGroup;

    public Patient(int id, String name, int age, String phone, String ailment, String bloodGroup) {
        super(id, name, age, phone);
        setAilment(ailment);
        setBloodGroup(bloodGroup);
    }

    public String getAilment() {
        return ailment;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setAilment(String ailment) {
        if (ailment == null || ailment.isBlank()) {
            throw new IllegalArgumentException("Ailment cannot be blank.");
        }
        this.ailment = ailment.trim();
    }

    public void setBloodGroup(String bloodGroup) {
        if (bloodGroup == null || !bloodGroup.matches("(?i)(A|B|AB|O)[+-]")) {
            throw new IllegalArgumentException("Enter a valid blood group (A+, A-, B+, B-, AB+, AB-, O+, O-).");
        }
        this.bloodGroup = bloodGroup.toUpperCase();
    }

    @Override
    public String getRole() {
        return "PATIENT";
    }

    @Override
    public String summary() {
        return super.summary() + " | Ailment: " + ailment + " | Blood Group: " + bloodGroup;
    }
}