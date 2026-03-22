package PetDiary07.entity;

public class HealthRecord {

    private int petId;
    private String vaccinationStatus;
    private String lastVisit;
    private String notes;

    public HealthRecord(int petId, String vaccinationStatus, String lastVisit, String notes) {
        this.petId = petId;
        this.vaccinationStatus = vaccinationStatus;
        this.lastVisit = lastVisit;
        this.notes = notes;
    }

    public int getPetId() { return petId; }
    public String getVaccinationStatus() { return vaccinationStatus; }
    public String getLastVisit() { return lastVisit; }
    public String getNotes() { return notes; }
}