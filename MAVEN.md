# Building the Spring examples

Use Maven 3.9.x with a full JDK. The converted examples retain Java 8 bytecode compatibility. The local checks used JDK 21. Use a disposable checkout because older projects track generated files under target.

Run both commands from the repository root. Each reports failures for independent projects even if another module fails.

    mvn -fae clean verify
    mvn -fae -f verify-existing.xml clean verify

The first command builds the 46 converted projects. The second covers the 30 existing Maven projects, excluding generated POM copies. A model resolution error can prevent Maven from starting a reactor. To isolate one example, use its POM directly.

    mvn -f WhySpring/pom.xml clean verify

The converted projects use src for application sources and resources and test for tests. WAR modules retain WebContent or WebRoot. Use a local javax.servlet container such as Tomcat 9. Some examples need Oracle database schemas and locally configured connections. Review the example configuration before running against a database. Keep the legacy frameworks isolated from public traffic.

## Local smoke checks

These results cover staged Tomcat 9 web directories with supplementary libraries. They do not establish that every Maven WAR or business flow works. The eight previously failing roots were retested after fixes. EmployeeProject used a temporary H2 schema in Oracle compatibility mode for the form and submission checks. The production configuration still uses Oracle. SecurityProject expects an existing database schema and no longer alters it at startup. A blank login redirected to Unauthorized.jsp.

Run the isolated employee tests with `mvn -pl EmployeeProject test`. The persistence test replaces the data source before Spring initializes any beans. Its schema is created only in memory.

| Local context | HTTP status |
| --- | --- |
| AbstractWizaredFc | 200 |
| BasicIbatisApp | 200 |
| BasicJPAApp | 200 |
| BasicJSFApp | 200 |
| BasicSFControllerr | 200 |
| BasicSessionFactoryApp | 200 |
| BasicSimpleFormContrlr | 200 |
| BasicSpring.spr | 200 |
| BasicSpringHibrnt | 200 |
| BasicSpringJsfJpaApp | 200 |
| BasicSpringValidator | 200 |
| BasicSpringhbApp | 200 |
| Employee | 200 |
| EmployeePrjt | 200 |
| EmployeeProject | 200 |
| EmployeeProjectAnnot | 200 |
| EmployeeProjectAnnot_SimpleFormConEx | 200 |
| EmployeeProjectAnnot_Struts2SpringHbApp | 200 |
| EmployeeProjectAnnottwo | 200 |
| MultiActionControllerApp | 200 |
| MultiActionEx | 200 |
| SearchComponent | 200 |
| SecurityProject | 200 |
| SimpleForm | 200 |
| SpringHibernateApp | 200 |
| SpringProject | 200 |
| SpringProjectWthOutIntrfc | 200 |
| Struts2SpringApp | 200 |
| Struts2SpringHbWthOutAnnApp | 200 |
| StrutsSpringApp | 200 |
| StrutsSpringHbApp | 200 |
| TilesApp | 200 |
| emp_prjt_EmployeePrjt | 200 |
