package hospital.model;

public class Doctor extends Person {
    private String specialization, roomNumber;

    public Doctor(int id, String name, int age, String phone, String specialization, String roomNumber) {
        super(id, name, age, phone);
        setSpecialization(specialization);
        setRoomNumber(roomNumber);
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException("Specialization cannot be blank.");
        }
        this.specialization = specialization.trim();
    }

    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.isBlank()) {
            throw new IllegalArgumentException("Room cannot be blank.");
        }
        this.roomNumber = roomNumber.trim();
    }

    @Override
    public String getRole() {
        return "DOCTOR";
    }

    @Override
    public String summary() {
        return super.summary() + " | Specialization: " + specialization + " | Room: " + roomNumber;
    }
}