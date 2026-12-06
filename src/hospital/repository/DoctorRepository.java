package hospital.repository;

import hospital.model.Doctor;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository extends InMemoryRepository<Doctor, Integer> {
    private final Path filePath;
    private int nextId = 1;

    public DoctorRepository() {
        this(Paths.get("data", "doctors.txt"));
    }

    public DoctorRepository(Path filePath) {
        super(Doctor::getId);
        this.filePath = filePath;
        loadFromFile();
    }

    public Doctor create(String name, int age, String phoneNumber, String specialization, String roomNumber) {
        Doctor doctor = new Doctor(nextId, name, age, phoneNumber, specialization, roomNumber);
        save(doctor);
        nextId++;
        return doctor;
    }

    @Override
    public void save(Doctor entity) {
        super.save(entity);
        saveToFile();
    }

    @Override
    public void update(Integer id, Doctor entity) {
        super.update(id, entity);
        saveToFile();
    }

    @Override
    public void delete(Integer id) {
        super.delete(id);
        saveToFile();
    }

    private void loadFromFile() {
        if (!Files.exists(filePath)) {
            return;
        }
        try {
            for (String line : Files.readAllLines(filePath, StandardCharsets.UTF_8)) {
                if (line.isBlank()) {
                    continue;
                }
                List<String> parts = splitEscaped(line);
                if (parts.size() != 6) {
                    continue;
                }
                int id = Integer.parseInt(parts.get(0));
                Doctor doctor = new Doctor(
                        id,
                        parts.get(1),
                        Integer.parseInt(parts.get(2)),
                        parts.get(3),
                        parts.get(4),
                        parts.get(5)
                );
                super.save(doctor);
                nextId = Math.max(nextId, id + 1);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load doctor records from " + filePath, e);
        }
    }

    private void saveToFile() {
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            List<String> lines = new ArrayList<>();
            for (Doctor d : findAll()) {
                lines.add(String.join("|",
                        String.valueOf(d.getId()),
                        escape(d.getName()),
                        String.valueOf(d.getAge()),
                        escape(d.getPhoneNumber()),
                        escape(d.getSpecialization()),
                        escape(d.getRoomNumber())
                ));
            }
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to save doctor records to " + filePath, e);
        }
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\|");
    }

    private List<String> splitEscaped(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escaped = false;
        for (char ch : line.toCharArray()) {
            if (escaped) {
                current.append(ch);
                escaped = false;
            } else if (ch == '\\') {
                escaped = true;
            } else if (ch == '|') {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }
        parts.add(current.toString());
        return parts;
    }
}