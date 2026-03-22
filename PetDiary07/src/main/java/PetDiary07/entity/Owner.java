package PetDiary07.entity;

public class Owner {

    private String name;
    private String phone;
    private String address;

    public Owner(String name, String phone, String address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}