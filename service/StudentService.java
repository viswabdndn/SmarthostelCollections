package service;

import model.Student;
import exception.InvalidLoginException;
import java.util.*;

public class StudentService {

    private Map<Integer, Student> studentMap =
            new HashMap<>();

    private Student loggedInStudent = null;
    private int idCounter = 1;

    public void register(String name, String room,
                         String email, String phone,
                         String password) {

        Student s = new Student(idCounter, name,
                                room, email,
                                phone, password);

        studentMap.put(idCounter, s);
        System.out.println("Registered! ID: " + idCounter);
        idCounter++;

        // FIX: persist students to students.txt immediately
        try {
            FileService.saveStudents(studentMap.values());
            System.out.println("Student saved to students.txt");
        } catch(Exception e){
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    public boolean login(int id, String password)
            throws InvalidLoginException {

        Student s = studentMap.get(id);

        if(s == null)
            throw new InvalidLoginException("Student not found.");

        if(!s.getPassword().equals(password))
            throw new InvalidLoginException("Wrong password.");

        loggedInStudent = s;
        return true;
    }

    public Student getLoggedInStudent() {
        return loggedInStudent;
    }

    public void logout() {
        loggedInStudent = null;
    }

    // helper to flush on exit
    public Collection<Student> getAllStudents() {
        return studentMap.values();
    }
}
