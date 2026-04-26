package service;

import model.Complaint;
import model.Student;
import java.io.*;
import java.util.*;

public class FileService {

    // synchronized so the auto-save thread and the main thread
    // can never write the file at the same time (was causing
    // empty / partial complaints.txt)
    public static synchronized void save(Collection<Complaint> list)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter("complaints.txt"));

        for(Complaint c : list){

            bw.write(c.getComplaintId() + "," +
                     c.getStudentId() + "," +
                     c.getType() + "," +
                     c.getDescription() + "," +
                     c.getStatus());

            bw.newLine();
        }

        bw.flush();
        bw.close();
    }

    // NEW: persist students to students.txt
    public static synchronized void saveStudents(Collection<Student> list)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter("students.txt"));

        for(Student s : list){

            bw.write(s.getStudentId() + "," +
                     s.getName() + "," +
                     s.getRoomNo() + "," +
                     s.getEmail() + "," +
                     s.getPhone() + "," +
                     s.getPassword());

            bw.newLine();
        }

        bw.flush();
        bw.close();
    }
}
