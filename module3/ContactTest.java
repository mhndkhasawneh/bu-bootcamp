import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for Contact.
 */
public class ContactTest {

    private Contact contact;

    // Runs before EVERY test, so each test gets a fresh Contact and
    // no test can be affected by what another test did.
    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_validArguments_createsContact() {
        assertNotNull(contact);
    }

    @Test
    void getName_afterConstruction_returnsName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhone_afterConstruction_returnsPhone() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void toString_always_returnsNamePipePhone() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }

    @Test
    void toString_always_containsNameAndPhone() {
        String text = contact.toString();
        assertTrue(text.contains(contact.getName()));
        assertTrue(text.contains(contact.getPhone()));
    }
}
