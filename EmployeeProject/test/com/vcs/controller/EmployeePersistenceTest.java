package com.vcs.controller;

import com.vcs.hibernate.Workstationlov;
import com.vcs.model.Employee;
import com.vcs.service.EmployeeService;
import com.vcs.service.WorkStationService;
import java.util.Properties;
import org.junit.Test;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import static org.junit.Assert.*;

public class EmployeePersistenceTest {
    @Test
    public void readsLookupValuesAndPersistsEmployeeInAnIsolatedDatabase() {
        GenericApplicationContext context = new GenericApplicationContext();
        new XmlBeanDefinitionReader(context).loadBeanDefinitions(
                new FileSystemResource("WebRoot/WEB-INF/DispatcherServlet-servlet.xml"));
        context.removeBeanDefinition("dataSource");
        DriverManagerDataSource db = new DriverManagerDataSource(
                "jdbc:h2:mem:employeeTest;MODE=Oracle;DB_CLOSE_DELAY=-1", "sa", "");
        context.getBeanFactory().registerSingleton("dataSource", db);
        Properties options = new Properties();
        options.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        options.setProperty("hibernate.hbm2ddl.auto", "create-drop");
        context.getBeanDefinition("sessionFactory").getPropertyValues()
                .add("hibernateProperties", options);
        JdbcTemplate jdbc = new JdbcTemplate(db);
        jdbc.execute("create schema if not exists SYSTEM");
        try {
            context.refresh();
            jdbc.update("insert into SYSTEM.WORKSTATIONLOV (ID, KEY, VALUE, TYPE) values (1,'Y','Yes','YN')");
            WorkStationService lookups = context.getBean(WorkStationService.class);
            assertEquals(1, lookups.getCommonList(new Workstationlov()).size());
            assertTrue(lookups.getTypeList(new Workstationlov()).isEmpty());
            EmployeeService employees = context.getBean("employeeService", EmployeeService.class);
            Employee employee = new Employee();
            employee.setEmployeeId(101);
            employee.setFirstName("Test");
            employees.create(employee);
            Employee result = (Employee) employees.searchEmployee(101).get(0);
            assertEquals("Test", result.getFirstName());
        } finally {
            context.close();
            jdbc.execute("shutdown");
        }
    }
}
