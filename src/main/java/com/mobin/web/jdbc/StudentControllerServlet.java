package com.mobin.web.jdbc;

import com.mobin.web.jdbc.util.DBConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/StudentControllerServlet")
public class StudentControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentDbUtil studentDbUtil;
    @Override
    public void init() throws ServletException {
        super.init();
        studentDbUtil = new StudentDbUtil();
    }
    public StudentControllerServlet() {
        super();
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
     try {
         String theCommand=req.getParameter("command");

         if(theCommand==null) theCommand="LIST";

         switch (theCommand) {
             case "LIST":
                 listStudents(req,resp);break;
             case "ADD":
                 addStudent(req,resp);break;
             case "LOAD":
                 loadStudent(req,resp);break;

                 case "UPDATE":
                     updateStudent(req,resp);break;
             default:
                 listStudents(req,resp);
         }


     }catch (Exception e){
         throw new ServletException(e);
     }

    }

    private void updateStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception{
        // read student info from form data
        int id = Integer.parseInt(req.getParameter("studentId"));
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String email = req.getParameter("email");
        // create a new student object
        Student theStudent = new Student(id, firstName, lastName, email);
        // perform update on database
        studentDbUtil.updateStudent(theStudent);
        // send them back to the  "list students" page
        listStudents(req,resp);
    }

    private void loadStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception{
        // read student id from form data
        String theStudentId=req.getParameter("studentId");
        //get the student from the database
        Student theStudent=studentDbUtil.getStudent(theStudentId);
        // place student in the request attribute
        req.setAttribute("the_student",theStudent);
        // send to the jsp page
        RequestDispatcher rd = req.getRequestDispatcher("update-student-form.jsp");
        rd.forward(req,resp);
    }

    private void addStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        // read student info from form data
            String firstName=req.getParameter("firstName");
            String lastName=req.getParameter("lastName");
            String email=req.getParameter("email");
        // create new student object
        Student theStudent= new Student(firstName,lastName,email);
        // add student to the database
        StudentDbUtil.addStudent(theStudent);
        // send back to main page (the student list)
        listStudents(req,resp);
    }

    private void listStudents(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // get the students from db util
        List<Student> students = studentDbUtil.getAllStudents();
        // add students to the request
        req.setAttribute("studentList", students);
        // send to jsp page view

        RequestDispatcher dispatcher = req.getRequestDispatcher("/list-students.jsp");

        dispatcher.forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPut(req, resp);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doDelete(req, resp);
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doOptions(req, resp);
    }
}
