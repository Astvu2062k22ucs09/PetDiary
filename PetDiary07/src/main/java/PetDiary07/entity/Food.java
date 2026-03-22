package PetDiary07.entity;

public class Food {

    private int petId;
    private String petName;
    private String quantity;
    private String feedingTime;
    private String notes;

    public Food(int petId, String petName, String quantity, String feedingTime, String notes) {
        this.petId = petId;
        this.petName = petName;
        this.quantity = quantity;
        this.feedingTime = feedingTime;
        this.notes = notes;
    }

    public int getPetId() { return petId; }
    public String getPetName() { return petName; }
    public String getQuantity() { return quantity; }
    public String getFeedingTime() { return feedingTime; }
    public String getNotes() { return notes; }
}