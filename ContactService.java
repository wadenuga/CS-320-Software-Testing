
package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact with a unique ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact using its ID
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found");
        }
    }

    // Find a contact using its ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Update a contact's first name
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    // Helper method to find an existing contact
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        return contact;
    }
}
