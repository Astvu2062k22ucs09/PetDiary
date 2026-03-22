package PetDiary07.service;

import PetDiary07.dao.AppointmentDAO;
import PetDiary07.entity.Appointment;

public class AppointmentService {

    AppointmentDAO dao = new AppointmentDAO();

    public void addAppointment(int pid, String pname, String date, String reason, String treatment) {
        Appointment a = new Appointment(pid, pname, date, reason, treatment);
        dao.addAppointment(a);
    }

    public void viewAppointments() {
        dao.viewAppointments();
    }

    public void vaccinationAlert() {
        dao.vaccinationAlert();
    }
}