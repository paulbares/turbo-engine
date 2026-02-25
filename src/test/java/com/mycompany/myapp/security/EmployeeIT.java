package com.mycompany.myapp.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Employee;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.EmployeeRepository;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integrations tests for {@link DomainUserDetailsService}.
 */
@Transactional
@IntegrationTest
class EmployeeIT {

    private static final String USER_ONE_LOGIN = "test-user-one";
    private static final String USER_ONE_EMAIL = "test-user-one@localhost";
    private static final String USER_TWO_LOGIN = "test-user-two";
    private static final String USER_TWO_EMAIL = "test-user-two@localhost";
    private static final String USER_THREE_LOGIN = "test-user-three";
    private static final String USER_THREE_EMAIL = "test-user-three@localhost";

    @Autowired
    private EmployeeRepository repository;

    @BeforeEach
    public void init() {
        Employee paul = new Employee();
        paul.setFirstName("paul");

        Employee jack = new Employee();
        jack.setFirstName("jack");
        //        jack.setManager(paul);
        //        repository.save(jack);

        Employee peter = new Employee();
        peter.setFirstName("peter");
        //        peter.setManager(paul);
        //        repository.save(peter);

        paul.addSubordinate(jack);
        paul.addSubordinate(peter);
        repository.save(paul);

        List<Employee> all = repository.findAll();
        System.out.println(all);

        Optional<Employee> paulOpt = repository.findByFirstName("paul");
        System.out.println(paulOpt.get());
        System.out.println("Subordinates: ");
        System.out.println(paulOpt.get().getSubordinates());
        System.out.println("Manager: ");
        System.out.println(repository.findByFirstName("jack").get().getManager());

        System.out.println("Subordinates Alice (CEO): ");
        System.out.println(repository.findByFirstName("Alice (CEO)").get().getSubordinates());
        System.out.println("Subordinates Bob (VP of Sales): ");
        System.out.println(repository.findByFirstName("Bob (VP of Sales)").get().getSubordinates());
    }

    @Test
    void hello() {
        System.out.println("done");
    }
}
