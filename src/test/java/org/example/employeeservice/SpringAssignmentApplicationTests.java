package org.example.employeeservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAssignmentApplicationTests {

    @Test
    void mainMethodStartsApplication() {
        SpringAssignmentApplication.main(new String[] {
                "--spring.profiles.active=test",
                "--server.port=0"
        });
    }

}
