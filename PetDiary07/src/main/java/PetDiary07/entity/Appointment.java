package PetDiary07.entity;

public class Appointment {

    private int petId;
    private String petName;
    private String visitDate;
    private String reason;
    private String treatment;

    public Appointment(int petId, String petName, String visitDate, String reason, String treatment) {
        this.petId = petId;
        this.petName = petName;
        this.visitDate = visitDate;
        this.reason = reason;
        this.treatment = treatment;
    }

    public int getPetId() { return petId; }
    public String getPetName() { return petName; }
    public String getVisitDate() { return visitDate; }
    public String getReason() { return reason; }
    public String getTreatment() { return treatment; }
}