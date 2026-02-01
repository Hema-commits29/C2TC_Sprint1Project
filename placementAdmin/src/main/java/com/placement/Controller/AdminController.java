package com.placement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.placement.Entity.Admin_Entity;
import com.placement.Entity.Student_Entity;
import com.placement.Service.Adm_Service;

import java.util.List;

@RestController //JSON response
@RequestMapping("/admin")  //prefix for API
public class AdminController {

    @Autowired
    private Adm_Service adminService;

    

@PostMapping
public Admin_Entity createAdmin(@RequestBody Admin_Entity admin) {
    return adminService.addAdmin(admin);
}

@GetMapping
public List<Admin_Entity> getAllAdmins() {
    return adminService.getAllAdmins();
}

@DeleteMapping("/{id}")
public String deleteAdmin(@PathVariable Long id) {
    adminService.deleteAdmin(id);
    return "Admin deleted successfully";
}


    @GetMapping("/student")
    public List<Student_Entity> getAllStudents() { //return students data in JSON 
        return adminService.getAllStudents();
    }
    
 //POST 
    @PostMapping("/student")
    public Student_Entity addStudent(@RequestBody Student_Entity student) {
        return adminService.addStudent(student);
    }

    //PUT
    @PutMapping("/student/{id}")
    public Student_Entity updateStudent(
            @PathVariable Long id,
            @RequestBody Student_Entity student) {
        return adminService.updateStudent(id, student);
    }

    // DELETE 
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable Long id) {
        adminService.deleteStudent(id);
        return "Student deleted successfully";
    }
    
}
