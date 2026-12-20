# Building the Spring examples

Use Maven 3.9.x with a full JDK. The converted examples retain Java 8 bytecode compatibility. The local checks used JDK 21. Use a disposable checkout because older projects track generated files under target.

Run both commands from the repository root. Each reports failures for independent projects even if another module fails.

    mvn -fae clean verify
    mvn -fae -f verify-existing.xml clean verify

The first command builds the 46 converted projects. The second covers the 30 existing Maven projects, excluding generated POM copies. A model resolution error can prevent Maven from starting a reactor. To isolate one example, use its POM directly.

    mvn -f WhySpring/pom.xml clean verify

The converted projects use src for application sources and resources and test for tests. WAR modules retain WebContent or WebRoot. Use a local javax.servlet container such as Tomcat 9. Some examples need Oracle database schemas and locally configured connections. Review the example configuration before running against a database. Keep the legacy frameworks isolated from public traffic.

## Verification limits

Maven validation passed for the converted reactor. Full dependency resolution and packaging remain unverified. Direct compilation used additional local libraries. The HTTP checks below used manually staged web directories with supplementary libraries, not Maven-packaged WARs. HTTP 200 only establishes that the root page responded.

| Local context | HTTP status |
| --- | --- |
| AbstractWizaredFc | 200 |
| BasicIbatisApp | 200 |
| BasicJPAApp | 200 |
| BasicJSFApp | 200 |
| BasicSFControllerr | 500 |
| BasicSessionFactoryApp | 200 |
| BasicSimpleFormContrlr | 200 |
| BasicSpring.spr | 200 |
| BasicSpringHibrnt | 200 |
| BasicSpringJsfJpaApp | 200 |
| BasicSpringValidator | 200 |
| BasicSpringhbApp | 200 |
| Employee | 200 |
| EmployeePrjt | 200 |
| EmployeeProject | 500 |
| EmployeeProjectAnnot | 200 |
| EmployeeProjectAnnot_SimpleFormConEx | 200 |
| EmployeeProjectAnnot_Struts2SpringHbApp | 404 |
| EmployeeProjectAnnottwo | 200 |
| MultiActionControllerApp | 200 |
| MultiActionEx | 200 |
| SearchComponent | 200 |
| SecurityProject | 404 |
| SimpleForm | 200 |
| SpringHibernateApp | 200 |
| SpringProject | 200 |
| SpringProjectWthOutIntrfc | 200 |
| Struts2SpringApp | 404 |
| Struts2SpringHbWthOutAnnApp | 404 |
| StrutsSpringApp | 200 |
| StrutsSpringHbApp | 404 |
| TilesApp | 200 |
| emp_prjt_EmployeePrjt | 500 |
