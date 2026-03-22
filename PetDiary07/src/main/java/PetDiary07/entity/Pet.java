package PetDiary07.entity;

public class Pet {

    private int id;
    private String name;
    private String type;
    private String breed;
    private int age;
    private int ownerId;

    public Pet(int id, String name, String type, String breed, int age, int ownerId) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.ownerId = ownerId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getBreed() { return breed; }
    public int getAge() { return age; }
    public int getOwnerId() { return ownerId; }
}