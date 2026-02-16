package questions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MultipleSelectTest {


    @Test
    void testAnswers() {
        Question question = new MultipleSelect("Choose the prime numbers", "2 3", "1", "2", "3", "4", "5");
        assertEquals("Correct", question.answer("2 3"), "Answering with all correct options should return 'Correct'.");
        assertEquals("Correct", question.answer("3 2"), "Order of answers should not matter, should return 'Correct'.");
        assertEquals("Incorrect", question.answer("1 2"), "Including incorrect options should return 'Incorrect'.");
        assertEquals("Incorrect", question.answer("2"), "Partial correct answer should return 'Incorrect'.");
        assertEquals("Incorrect", question.answer("2 3 4"), "Including extra options should return 'Incorrect'.");
        assertEquals("Incorrect", question.answer(""), "Empty answer should return 'Incorrect'.");
        assertEquals("Incorrect", question.answer("abc"), "Non-numeric answer should return 'Incorrect'.");
    }

    @Test
    void testExceptionThrownForInvalidOptions() {
        assertThrows(IllegalArgumentException.class, () -> {
            new MultipleSelect("Choose the prime numbers", "2 3", "1", "2", "3", "4", "5", "6", "7", "8", "9");
        }, "Creating a MultipleChoice question with more than eight options should throw IllegalArgumentException.");
    }


    @Test
    void testToString() {
        Question question = new MultipleSelect("Choose the prime numbers", "2 3", "1", "2", "3", "4", "5");
        assertEquals("MultipleSelect: Choose the prime numbers\nOptions: [1, 2, 3, 4, 5]\nCorrect Answer: 2 3", question.toString());
    }


}
