import service.*;
import model.*;
import exception.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService =
                new StudentService();

        ComplaintService complaintService =
                new ComplaintService();

        AdminService adminService =
                new AdminService();

        AutoSaveThread auto =
                new AutoSaveThread(complaintService);

        auto.setPriority(Thread.MIN_PRIORITY);
        auto.start();

        while(true){

            System.out.println("\n1.Student 2.Admin 3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){

                System.out.println("1.Register 2.Login");
                int sChoice = sc.nextInt();
                sc.nextLine();

                if(sChoice == 1){

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Room: ");
                    String room = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    studentService.register(
                            name, room,
                            email, phone, pass);
                }

                else {

                    try {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Password: ");
                        String pass = sc.nextLine();

                        studentService.login(id, pass);

                        System.out.println("Login Success!");

                        System.out.print("Type: ");
                        String type = sc.nextLine();

                        System.out.print("Description: ");
                        String desc = sc.nextLine();

                        complaintService.addComplaint(
                                id, type, desc);

                    } catch(InvalidLoginException e){
                        System.out.println(e.getMessage());
                    }
                }
            }

           else if(choice == 2){

    System.out.print("Admin user: ");
    String u = sc.nextLine();

    System.out.print("Admin pass: ");
    String p = sc.nextLine();

    if(adminService.login(u,p)){
        System.out.println("Admin Login Successful!");

        boolean adminExit = false;

        while(!adminExit){
            System.out.println("\n----- ADMIN MENU -----");
            System.out.println("1. View All Complaints");
            System.out.println("2. Assign Complaint");
            System.out.println("3. Resolve Complaint");
            System.out.println("4. Generate Report");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            int aChoice = sc.nextInt();
            sc.nextLine();

            switch(aChoice){

                case 1:
                    // View all complaints
                    Collection<Complaint> complaints = complaintService.getAllComplaints();
                    for(Complaint c : complaints){
                        System.out.println("ID: " + c.getComplaintId() +
                                           " | Student ID: " + c.getStudentId() +
                                           " | Type: " + c.getType() +
                                           " | Status: " + c.getStatus() +
                                           " | Date: " + c.getDate());
                    }
                    break;

                case 2:
                    // Assign complaint
                    System.out.print("Enter Complaint ID: ");
                    int compIdAssign = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Staff Name: ");
                    String staff = sc.nextLine();

                    Complaint cAssign = complaintService.getComplaintById(compIdAssign);
                    if(cAssign != null){
                        adminService.assignStaff(cAssign, staff);
                        System.out.println("Complaint assigned successfully! Status: " + cAssign.getStatus());
                        complaintService.saveNow();  // FIX: persist the change
                    } else {
                        System.out.println("Complaint not found.");
                    }
                    break;

                case 3:
                    // Resolve complaint
                    System.out.print("Enter Complaint ID: ");
                    int compIdResolve = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Resolution Details: ");
                    String resolution = sc.nextLine();

                    Complaint cResolve = complaintService.getComplaintById(compIdResolve);
                    if(cResolve != null){
                        adminService.resolveComplaint(cResolve, resolution);
                        System.out.println("Complaint resolved successfully! Status: " + cResolve.getStatus());
                        complaintService.saveNow();  // FIX: persist the change
                    } else {
                        System.out.println("Complaint not found.");
                    }
                    break;

                case 4:
                    // Generate report
                    adminService.generateReport(complaintService.getAllComplaints());
                    break;

                case 5:
                    // Logout
                    adminExit = true;
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    else {
        System.out.println("Invalid Admin credentials.");
    }
           }

           else if(choice == 3){
               // FIX: proper exit — flush both files before leaving
               try {
                   FileService.save(complaintService.getAllComplaints());
               } catch(Exception e){
                   System.out.println("Could not save complaints: " + e.getMessage());
               }
               try {
                   FileService.saveStudents(studentService.getAllStudents());
               } catch(Exception e){
                   System.out.println("Could not save students: " + e.getMessage());
               }
               System.out.println("Exiting... data saved.");
               auto.stopAutoSave();
               sc.close();
               System.exit(0);
           }

           else {
               System.out.println("Invalid choice.");
           }
        }
    }
}
