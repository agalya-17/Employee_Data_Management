package com.kce.Employees.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.kce.Employees.entity.Employee;
import com.kce.Employees.service.EmployeeService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        EmployeeService service = new EmployeeService();

        String operation = request.getParameter("option");

        if (operation.equalsIgnoreCase("Add")) {

            Employee employee = new Employee();

            employee.setName(request.getParameter("name"));
            employee.setDept(request.getParameter("dept"));
            employee.setDesignation(request.getParameter("designation"));
            employee.setSalary(Double.parseDouble(request.getParameter("salary")));

            out.println(service.insert(employee));
        }

        else if (operation.equalsIgnoreCase("LoadSearch")) {

            request.setAttribute("employees", service.fetchAll());

            RequestDispatcher rd = request.getRequestDispatcher("search.jsp");

            rd.forward(request, response);
        }

        else if (operation.equalsIgnoreCase("fetchbyId")) {

            int id = Integer.parseInt(request.getParameter("id"));

            Employee employee = service.fetchbyid(id);

            request.setAttribute("employee", employee);

            RequestDispatcher rd = request.getRequestDispatcher("display.jsp");

            rd.forward(request, response);
        }

        else if (operation.equalsIgnoreCase("ShowAll")) {

            request.setAttribute("employees", service.fetchAll());

            RequestDispatcher rd = request.getRequestDispatcher("displayAll.jsp");

            rd.forward(request, response);
        }
        else if(operation.equalsIgnoreCase("Edit")) {

            int id = Integer.parseInt(request.getParameter("id"));

            Employee employee = service.fetchbyid(id);

            request.setAttribute("employee", employee);

            RequestDispatcher rd = request.getRequestDispatcher("update.jsp");

            rd.forward(request, response);
        }
        else if(operation.equalsIgnoreCase("Update")){

            int id=Integer.parseInt(request.getParameter("id"));

            Employee employee=new Employee();

            employee.setName(request.getParameter("name"));
            employee.setDept(request.getParameter("dept"));
            employee.setDesignation(request.getParameter("designation"));
            employee.setSalary(Double.parseDouble(request.getParameter("salary")));

            service.update(employee,id);

            request.setAttribute("employees",service.fetchAll());

            RequestDispatcher rd=
                    request.getRequestDispatcher("displayAll.jsp");

            rd.forward(request,response);
        }

        else if (operation.equalsIgnoreCase("Delete")) {

            int id = Integer.parseInt(request.getParameter("id"));

            service.deletebyId(id);

            request.setAttribute("employees", service.fetchAll());

            RequestDispatcher rd = request.getRequestDispatcher("displayAll.jsp");

            rd.forward(request, response);
        }
    }
}