package pl.edu.atar.clinic;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Long id;
    private String firstName;
    private String lastName;
    private Sex sex;
    private Double temperature = null;
    private Boolean isHealthy = null;
    private transient StringBuilder diagnosis = new StringBuilder();
    private transient StringBuilder logger = new StringBuilder();

    private static final double MIN_TEMP = 0.0;
    private static final double MAX_TEMP = 45.0;

    public Patient(Long id) {
        if (id == null)
            throw new IllegalArgumentException("Patient ID cannot be null.");
        this.id = id;
    }

    public Patient(Long id, String firstName,
                   String lastName, Sex sex, Double temperature) {
        this(id);
        setFirstName(firstName);
        setLastName(lastName);
        setSex(sex);
        setTemperature(temperature);
    }

    public Long getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name is required.");
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required.");
        }
        this.lastName = lastName;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        if (sex == null) throw new IllegalArgumentException("Sex is required.");
        this.sex = sex;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        if (temperature != null && (temperature < MIN_TEMP || temperature > MAX_TEMP)) {
            throw new IllegalArgumentException(
                    String.format("Temperature must be between %.1f°C and %.1f°C", MIN_TEMP, MAX_TEMP));
        }
        this.temperature = temperature;
    }

    public Boolean isHealthy() {
        return this.isHealthy;
    }

    public void setHealthy(Boolean isHealthy) {
        this.isHealthy = isHealthy;
    }

    public synchronized void appendLogger(String message) {
        if (message != null && !message.isBlank()) {
            this.logger.append(message).append('\n');
        }
    }

    public synchronized String getLogger() {
        return this.logger.toString();
    }

    public synchronized void setLogger(String message) {
        this.logger = (message == null)
                ? new StringBuilder()
                : new StringBuilder(message);
    }

    public synchronized String getDiagnosis() {
        return this.diagnosis.toString();
    }

    public synchronized void setDiagnosis(String diagnosis) {
        this.diagnosis = (diagnosis == null)
                ? new StringBuilder()
                : new StringBuilder(diagnosis);
    }

    @Override
    public String toString() {
        String reasoningLogger = (this.logger.isEmpty()) ? "\n" : "\n\nRULES FIRED WITH THE FOLLOWING EXECUTION ORDER:\n" + this.logger;
        String healthy = (this.isHealthy == null) ? "UNKNOWN" : this.isHealthy.toString();
        String diagnosis = (this.diagnosis.isEmpty()) ? "None" : this.diagnosis.toString();

        return "First & last name & sex: " + this.firstName + " " + this.lastName + " (" + this.sex + ")" +
                "\n⮕ Healthy: " + healthy +
                "\n⮕ Diagnosis: " + diagnosis +
                "\nObject reference: " + Integer.toHexString(System.identityHashCode(this)) +
                reasoningLogger;
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.diagnosis = new StringBuilder();
        this.logger = new StringBuilder();

        if (this.firstName != null) setFirstName(this.firstName);
        if (this.lastName != null) setLastName(this.lastName);
        if (this.sex != null) setSex(this.sex);
        if (this.temperature != null) setTemperature(this.temperature);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}