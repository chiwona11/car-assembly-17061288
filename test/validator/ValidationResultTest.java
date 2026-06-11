import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidationResultTest {

    @Test
    void pass_isPassed_true() {
        ValidationResult result = ValidationResult.pass();
        assertTrue(result.isPassed());
    }

    @Test
    void pass_message_contains_PASS() {
        ValidationResult result = ValidationResult.pass();
        assertTrue(result.getMessage().contains("PASS"));
    }

    @Test
    void fail_isPassed_false() {
        ValidationResult result = ValidationResult.fail("오류 메시지");
        assertFalse(result.isPassed());
    }

    @Test
    void fail_message_equals() {
        String msg = "오류 메시지";
        ValidationResult result = ValidationResult.fail(msg);
        assertEquals(msg, result.getMessage());
    }
}
