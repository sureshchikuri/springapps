package com.gsb.employee.layot.controller;

import com.gsb.employee.model.Employee;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.SessionFactory;
import org.springframework.orm.hibernate3.HibernateTemplate;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

public class BaseLayoutEmployeeController implements Controller {
    private HibernateTemplate template;

    public void setSessionFactory(SessionFactory factory) {
        template = new HibernateTemplate(factory);
    }

    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) {
        ModelAndView view = new ModelAndView("forward:/jsp/common/home.jsp");
        String id = request.getParameter("employeeId");
        if (id == null) {
            return view;
        }
        if (!id.matches("[1-9][0-9]{0,4}")) {
            return view.addObject("message", "Enter a positive employee ID of up to five digits.");
        }
        Employee employee = template.get(Employee.class, Integer.valueOf(id));
        if (employee == null) {
            return view.addObject("message", "No employee found.");
        }
        return view.addObject("employee", employee);
    }
}
