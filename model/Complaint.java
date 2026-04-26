package model;

import java.time.LocalDate;

public class Complaint {

    private int complaintId;
    private int studentId;
    private String type;
    private String description;
    private String status;
    private String resolution;
    private String assignedStaff;
    private LocalDate date;

    public Complaint(int complaintId, int studentId,
                     String type, String description) {

        this.complaintId = complaintId;
        this.studentId = studentId;
        this.type = type;
        this.description = description;
        this.status = "Pending";
        this.resolution = "";
        this.assignedStaff = "";
        this.date = LocalDate.now();
    }

    public int getComplaintId() { return complaintId; }
    public int getStudentId() { return studentId; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getResolution() { return resolution; }
    public String getAssignedStaff() { return assignedStaff; }
    public LocalDate getDate() { return date; }

    public void setStatus(String status) { this.status = status; }
    public void setResolution(String resolution) { this.resolution = resolution; }
    public void setAssignedStaff(String staff) { this.assignedStaff = staff; }
    public void setDescription(String description) { this.description = description; }
}