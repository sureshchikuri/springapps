package com.vcs.controller;

import com.vcs.dao.EmployeeDao;
import com.vcs.model.Employee;
import com.vcs.model.EmployeeCommand;
import com.vcs.service.EmployeeServiceImpl;
import java.util.Collections;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class EmployeeControllerTest {
    private Employee saved;
    private final EmployeeServiceImpl service = new EmployeeServiceImpl();

    public EmployeeControllerTest() {
        service.setEmployeeDao(new EmployeeDao() {
            public void create(Employee employee) {
                saved = employee;
            }

            public List<Employee> searchEmployee(int id) {
                assertEquals(12, id);
                return Collections.singletonList(saved);
            }
        });
    }

    @Test
    public void savesWithoutInventingAManagerAndReturnsSearchResults() throws Exception {
        submit(null);
        assertNull(saved.getEmployee());
        assertEquals(Integer.valueOf(12), saved.getEmployeeId());
        assertSame(saved, service.searchEmployee(12).get(0));
    }

    @Test
    public void associatesAnExistingManager() throws Exception {
        submit(" 23 ");
        assertEquals(Integer.valueOf(23), saved.getEmployee().getEmployeeId());
    }

    private void submit(String manager) throws Exception {
        EmployeeController controller = new EmployeeController();
        controller.setEmployeeService(service);
        EmployeeCommand form = new EmployeeCommand();
        form.setManager(manager);
        form.setEmployeeId("12");
        assertEquals("success", controller.onSubmit(null, null, form, null).getViewName());
    }
}
