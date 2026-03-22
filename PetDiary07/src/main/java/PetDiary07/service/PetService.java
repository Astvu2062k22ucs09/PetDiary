package PetDiary07.service;

import PetDiary07.dao.PetDAO;
import PetDiary07.entity.Pet;

public class PetService {

    PetDAO dao = new PetDAO();

    public void addPet(Pet p) {
        dao.addPet(p);
    }

    public void viewPets() {
        dao.viewPets();
    }

    public void updatePet(int id, String name, int age) {
        dao.updatePet(id, name, age);
    }

    public void deletePet(int id) {
        dao.deletePet(id);
    }

    public void searchById(int id) {
        dao.searchById(id);
    }

    public void searchByName(String name) {
        dao.searchByName(name);
    }

    public void viewFullPetDetails(int id) {
        dao.viewFullPetDetails(id);
    }
}