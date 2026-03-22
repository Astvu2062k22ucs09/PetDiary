package PetDiary07.service;

import PetDiary07.dao.HealthRecordDAO;
import PetDiary07.entity.HealthRecord;

public class HealthRecordService {

    HealthRecordDAO dao = new HealthRecordDAO();

    public void addRecord(int pid, String status, String lastVisit, String notes) {
        HealthRecord h = new HealthRecord(pid, status, lastVisit, notes);
        dao.addRecord(h);
    }

    public void viewRecords() {
        dao.viewRecords();
    }
}