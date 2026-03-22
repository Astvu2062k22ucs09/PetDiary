package PetDiary07.service;

import PetDiary07.dao.FoodDAO;
import PetDiary07.entity.Food;

public class FoodService {

    FoodDAO dao = new FoodDAO();

    public void addFood(int pid, String pname, String qty, String time, String notes) {
        Food f = new Food(pid, pname, qty, time, notes);
        dao.addFood(f);
    }

    public void viewFood() {
        dao.viewFood();
    }
}