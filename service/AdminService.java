package service;

import model.Admin;
import model.Complaint;
import java.util.*;

public class AdminService {

    private Admin admin = new Admin();

    public boolean login(String u, String p){
        return admin.login(u, p);
    }

    public void assignStaff(Complaint c,
                            String staff){
        c.setAssignedStaff(staff);
        c.setStatus("In Progress");
    }

    public void resolveComplaint(Complaint c,
                                 String resolution){
        c.setResolution(resolution);
        c.setStatus("Resolved");
    }

    public void generateReport(Collection<Complaint> list){

        StringBuilder sb = new StringBuilder();
        sb.append("\n--- REPORT ---\n");

        for(Complaint c : list){
            sb.append("ID: ")
              .append(c.getComplaintId())
              .append(" Status: ")
              .append(c.getStatus())
              .append("\n");
        }

        System.out.println(sb.toString());
    }
}