package com.mobin.web.jdbc;

import com.mobin.web.jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDbUtil {


    public StudentDbUtil() {
    }

    public static void addStudent(Student theStudent) throws  Exception{
        // Create sql for insert
        String sql = "insert into student(first_name, last_name, email) VALUES (?,?,?)";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ) {

            // set the param values for the student
              stmt.setString(1, theStudent.getFirstName());
              stmt.setString(2, theStudent.getLastName());
              stmt.setString(3, theStudent.getEmail());
            // excute sql insert statement
            stmt.executeUpdate();
        }
        // cleanup jdbc object
    }

    public List<Student> getAllStudents(){
        List<Student> students = new ArrayList<>();

        try(Connection conn = DBConnection.getConnection();//open database connection
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM student ORDER BY last_name limit 10");// Prepare SQL query - fetch all students ordered by last name
            ResultSet rs = stmt.executeQuery();// Execute query and get results

        ){
            // loop through each row in the result set
            while(rs.next()){
                // extract each column from the current row
                int id = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                students.add(new Student(id, firstName, lastName, email));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return students;
    }

    public Student getStudent(String theStudentId) throws Exception {
        Student theStudent = null;

        // find student by id
        String sql = "select * from student where id = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1, Integer.parseInt(theStudentId));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");

                // Create Student object from extracted data
                theStudent = new Student(id, firstName, lastName, email);
            }
        }
       return theStudent;
    }

    public void updateStudent(Student theStudent) throws Exception{
        String sql ="UPDATE student SET first_name = ?, last_name = ?, email = ? WHERE id = ?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);){
            stmt.setString(1, theStudent.getFirstName());
            stmt.setString(2, theStudent.getLastName());
            stmt.setString(3, theStudent.getEmail());
            stmt.setInt(4, theStudent.getId());
            stmt.executeUpdate();
        }

    }
}
