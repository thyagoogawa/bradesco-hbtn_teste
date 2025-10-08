package src;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest {

    Person person;

    @BeforeEach
    void setup() {
        person = new Person("Paul", "McCartney", new Date(getDateYear(2000), Calendar.JANUARY, 1),
                true, true, true, 0);
    }

    @Test
    void show_full_name() {
        assertEquals("Paul McCartney", person.fullName());
    }

    @Test
    void test_calculateYearlySalary() {
        person.setSalary(1200);
        assertEquals(14400, person.calculateYearlySalary());
    }

    @Test
    void person_is_MEI() {
        person.setAnotherCompanyOwner(false);
        person.setPensioner(false);
        person.setPublicServer(false);
        person.setBirthDate(new Date(getDateYear(1990), Calendar.JANUARY, 1));
        assertTrue(person.isMEI());
    }

    @Test
    void person_is_not_MEI() {
        person.setAnotherCompanyOwner(true);
        assertFalse(person.isMEI());
    }

    int getDateYear(int year) {
        return year - 1900;
    }

}
