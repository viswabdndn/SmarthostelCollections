package model;

public class Student {

    private int studentId;
    private String name;
    private String roomNo;
    private String email;
    private String phone;
    private String password;

    public Student(int studentId, String name,
                   String roomNo, String email,
                   String phone, String password) {

        this.studentId = studentId;
        this.name = name;
        this.roomNo = roomNo;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getRoomNo() { return roomNo; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }

    public void setName(String name) { this.name = name; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
}