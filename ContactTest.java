
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Smith",
                        "1234567890", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Smith",
                        "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Smith",
                        "1234567890", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Christopher", "Smith",
                        "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", null,
                        "1234567890", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Longlastname",
                        "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        null, "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "12345", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "abcdefghij", "123 Main Street");
        });
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "1234567890", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "1234567890",
                        "123 Very Long Street Address That Exceeds Limit");
        });
    }

    @Test
    public void testUpdateContactFields() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );

        contact.setFirstName("James");
        contact.setLastName("Brown");
        contact.setPhone("9876543210");
        contact.setAddress("456 Oak Street");

        assertEquals("James", contact.getFirstName());
        assertEquals("Brown", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
        assertEquals("12345", contact.getContactId());
    }

    @Test
    public void testInvalidUpdates() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("Longlastname"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));
    }
}
