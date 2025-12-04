package ucu.edu.ua.task2_lab12;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class Task2Lab12ApplicationTests {

    @Test
    public void simpleStampingVerificationTest() {
        Signature<Integer> signature = new Signature<>(arg -> { /* Do nothing */ });

        Group<Integer> group = new Group<>();
        group.addTask(signature);

        group.apply(42);
        String expectedGroupId = group.getHeader("group-id");

        assertNotNull(expectedGroupId, "Group must have a 'group-id' set after apply().");
        assertFalse(expectedGroupId.isEmpty(), "Group 'group-id' can't be empty.");
    
        String actualSignatureGroupId = signature.getHeader("group-id");

        assertEquals(
            expectedGroupId, 
            actualSignatureGroupId, 
            "Signature task must inherit the same 'group-id' from the Group."
        );
    }
}