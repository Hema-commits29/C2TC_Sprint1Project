package com.placement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.placement.Entity.Admin_Entity;
import com.placement.Entity.Student_Entity;
import com.placement.Repository.Admin_Repo;
import com.placement.Repository.Student_Repo;

import jakarta.annotation.PostConstruct;

@Service
public class Adm_Service {

    @Autowired
    private Student_Repo studentRepository;

    public Student_Entity addStudent(Student_Entity student) {
        return studentRepository.save(student);
    }

    public List<Student_Entity> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student_Entity updateStudent(Long id, Student_Entity student) {

        Student_Entity existingStudent =
                studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setCgpa(student.getCgpa());
        existingStudent.setPlaced(student.isPlaced());

        return studentRepository.save(existingStudent);
    }

    // DELETE
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @PostConstruct
    public void initStudentDummyData() {
        if (studentRepository.count() == 0) {
            studentRepository.save(new Student_Entity(null, "Anu", "anu@29.gmail.com", "EIE", 8.9, false));
            studentRepository.save(new Student_Entity(null, "Vishh", "vishh@13.gmail.com", "ECE", 9.0, true));
            studentRepository.save(new Student_Entity(null, "Sachh", "sachh@16.gmail.com", "EEE", 7.8, false));
        }
    }

    @Autowired
    private Admin_Repo adminRepository;

    // POST
    public Admin_Entity addAdmin(Admin_Entity adm) {
        return adminRepository.save(adm);
    }

    // GET
    public List<Admin_Entity> getAllAdmins() {
        return adminRepository.findAll();
    }
    
    //DELETE
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    @PostConstruct
    public void initAdminDummyData() {
        if (adminRepository.count() == 0) {
            adminRepository.save(new Admin_Entity(null, "Tara12", "Arat@2192"));
            adminRepository.save(new Admin_Entity(null, "saraa", "290754"));
        }
    }

}

