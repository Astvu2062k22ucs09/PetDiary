package PetDiary07.controller;

import java.util.Scanner;

import PetDiary07.entity.*;
import PetDiary07.service.*;

public class PetController {

    Scanner sc = new Scanner(System.in);

    PetService ps = new PetService();
    OwnerService os = new OwnerService();
    FoodService fs = new FoodService();
    AppointmentService aps = new AppointmentService();
    HealthRecordService hrs = new HealthRecordService();

    public void start() {

        while (true) {

            System.out.println("\n=================================================");
            System.out.println("   🐾 PetDiary - Pet Health Record Manager");
            System.out.println("=================================================");

            System.out.println("1. Add Details");
            System.out.println("2. View Details");
            System.out.println("3. View Full Pet Details");
            System.out.println("4. Update Details");
            System.out.println("5. Search");
            System.out.println("6. Vaccination Alerts");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {

                case 1: addMenu(); break;
                case 2: viewMenu(); break;
                case 3: fullDetails(); break;
                case 4: updateMenu(); break;
                case 5: searchMenu(); break;
                case 6: aps.vaccinationAlert(); break;
                case 7:
                    System.out.println("Application Closed!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADD MENU =================
    public void addMenu() {

        System.out.println("\n------------------ ADD MENU ------------------");
        System.out.println("1. Add Pet");
        System.out.println("2. Add Owner");
        System.out.println("3. Add Food");
        System.out.println("4. Add Appointment");
        System.out.println("5. Add Health Record");

        System.out.print("Enter choice: ");
        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {

            case 1: {
                System.out.print("Pet ID: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Type: ");
                String type = sc.nextLine();

                System.out.print("Breed: ");
                String breed = sc.nextLine();

                System.out.print("Age: ");
                int age = Integer.parseInt(sc.nextLine().trim());
                
                System.out.print("Owner ID: ");
                int oid = Integer.parseInt(sc.nextLine());

                ps.addPet(new Pet(id, name, type, breed, age, oid));
                break;
            }

            case 2: {
                System.out.println("\n--- ADD OWNER ---");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Phone: ");
                String phone = sc.nextLine();

                System.out.print("Address: ");
                String addr = sc.nextLine();

                os.addOwner(name, phone, addr);

                System.out.println("[SUCCESS] Owner Added Successfully");
                break;
            }

            case 3: {
                System.out.println("\n--- ADD FOOD ---");

                System.out.print("Pet ID: ");
                int pid = Integer.parseInt(sc.nextLine());

                System.out.print("Pet Name: ");
                String pname = sc.nextLine();

                System.out.print("Quantity: ");
                String qty = sc.nextLine();

                System.out.print("Feeding Time: ");
                String time = sc.nextLine();

                System.out.print("Notes: ");
                String notes = sc.nextLine();

                fs.addFood(pid, pname, qty, time, notes);
                break;
            }

            case 4: {
                System.out.println("\n--- ADD APPOINTMENT ---");

                System.out.print("Pet ID: ");
                int pid = Integer.parseInt(sc.nextLine());

                System.out.print("Pet Name: ");
                String pname = sc.nextLine();

                System.out.print("Visit Date: ");
                String date = sc.nextLine();

                System.out.print("Reason: ");
                String reason = sc.nextLine();

                System.out.print("Treatment: ");
                String treatment = sc.nextLine();

                aps.addAppointment(pid, pname, date, reason, treatment);
                break;
            }

            case 5: {
                System.out.println("\n--- ADD HEALTH RECORD ---");

                System.out.print("Pet ID: ");
                int pid = Integer.parseInt(sc.nextLine());

                System.out.print("Vaccination Status: ");
                String vs = sc.nextLine();

                System.out.print("Last Visit: ");
                String lv = sc.nextLine();

                System.out.print("Notes: ");
                String notes = sc.nextLine();

                hrs.addRecord(pid, vs, lv, notes);
                break;
            }

            default:
                System.out.println("Invalid choice!");
        }
    }

    // ================= VIEW MENU =================
    public void viewMenu() {

        System.out.println("\n--- VIEW MENU ---");
        System.out.println("1. View Pet");
        System.out.println("2. View Owner");
        System.out.println("3. View Food");
        System.out.println("4. View Appointment");
        System.out.println("5. View Health Record");

        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {
            case 1: ps.viewPets(); break;
            case 2: os.viewOwners(); break;
            case 3: fs.viewFood(); break;
            case 4: aps.viewAppointments(); break;
            case 5: hrs.viewRecords(); break;
            default: System.out.println("Invalid!");
        }
    }

    // ================= FULL DETAILS =================
    public void fullDetails() {
        System.out.print("Enter Pet ID: ");
        int id = Integer.parseInt(sc.nextLine());
        ps.viewFullPetDetails(id);
    }

    // ================= UPDATE =================
    public void updateMenu() {

        System.out.print("Enter Pet ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println("1. Update Pet");
        System.out.println("2. Update Owner");

        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {

            case 1: {
                System.out.print("New Name: ");
                String name = sc.nextLine();

                System.out.print("New Age: ");
                int age = Integer.parseInt(sc.nextLine());

                ps.updatePet(id, name, age);
                break;
            }

            case 2: {
                System.out.print("New Phone: ");
                String ph = sc.nextLine();

                os.updateOwner(id, ph);
                break;
            }

            default:
                System.out.println("Invalid!");
        }
    }

    // ================= SEARCH =================
    public void searchMenu() {

        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");

        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {

            case 1: {
                System.out.print("Enter ID: ");
                int id = Integer.parseInt(sc.nextLine());
                ps.searchById(id);
                break;
            }

            case 2: {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                ps.searchByName(name);
                break;
            }

            default:
                System.out.println("Invalid!");
        }
    }
}