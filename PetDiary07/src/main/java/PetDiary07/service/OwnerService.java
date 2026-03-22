package PetDiary07.service;

import PetDiary07.dao.OwnerDAO;
import PetDiary07.entity.Owner;

public class OwnerService {

    OwnerDAO dao = new OwnerDAO();

    public void addOwner(String name, String phone, String address) {
        Owner o = new Owner(name, phone, address);
        dao.addOwner(o);
    }

    public void viewOwners() {
        dao.viewOwners();
    }

    public void updateOwner(int id, String phone) {
        dao.updateOwner(id, phone);
    }
}