package com.employee;
 
import java.io.IOException;
import java.util.List;

 
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {
 
    private static final long serialVersionUID = 1L;
 
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();
 
    // LIST + DELETE
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        String action = request.getParameter("action");
 
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            employeeDAO.deleteEmployee(id);
            response.sendRedirect("employee");
            return;
        }
 
        // LIST
        List<Employee> employeeList = employeeDAO.getAllEmployees();
        request.setAttribute("employees", employeeList);
 
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("listEmployee.jsp");
        dispatcher.forward(request, response);
    }
 
    // ADD
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        String action = request.getParameter("action");
 
        if ("add".equals(action)) {
 
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            double salary = Double.parseDouble(request.getParameter("salary"));
 
            Employee emp = new Employee(id, name, salary);
            employeeDAO.addEmployee(emp);
 
            response.sendRedirect("employee");
        }
    }
}
 
 