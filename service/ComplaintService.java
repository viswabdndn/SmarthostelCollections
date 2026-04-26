package service;

import model.Complaint;
import java.util.*;

public class ComplaintService {

    private Map<Integer, Complaint> complaintMap =
            Collections.synchronizedMap(
                    new LinkedHashMap<>());

    private int idCounter = 1;

    public synchronized void addComplaint(int studentId,
                                          String type,
                                          String description) {

        Complaint c = new Complaint(idCounter,
                                    studentId,
                                    type,
                                    description);

        complaintMap.put(idCounter, c);
        idCounter++;

        // FIX: write to file right now, don't wait 20s for auto-save
        try {
            FileService.save(complaintMap.values());
            System.out.println("Complaint saved to complaints.txt");
        } catch(Exception e){
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    // helper so Main/Admin actions can force a save after edits
    public void saveNow() {
        try {
            FileService.save(complaintMap.values());
        } catch(Exception e){
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    public Collection<Complaint> getAllComplaints() {
        return complaintMap.values();
    }

    public Complaint getComplaintById(int id) {
        return complaintMap.get(id);
    }

    public List<Complaint> sortByStudentId(){

        List<Complaint> list =
                new ArrayList<>(complaintMap.values());

        list.sort(new Comparator<Complaint>() {
            public int compare(Complaint c1,
                               Complaint c2){
                return c1.getStudentId() -
                       c2.getStudentId();
            }
        });

        return list;
    }
}
