
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );
    }

    @Test
    public void testAddContact() {
        service.addContact(contact);

        assertSame(contact, service.getContact("12345"));
    }

    @Test
    public void testDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "12345", "Jane", "Brown",
            "9876543210", "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(duplicate));
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null));
    }

    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");

        assertNull(service.getContact("12345"));
    }

    @Test
    public void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("99999"));
    }

    @Test
    public void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("12345", "James");

        assertEquals("James",
            service.getContact("12345").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("12345", "Brown");

        assertEquals("Brown",
            service.getContact("12345").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("12345", "9876543210");

        assertEquals("9876543210",
            service.getContact("12345").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street",
            service.getContact("12345").getAddress());
    }

    @Test
    public void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("99999", "James"));
    }

    @Test
    public void testInvalidServiceUpdate() {
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("12345", "123"));

        assertEquals("1234567890",
            service.getContact("12345").getPhone());
    }
}
