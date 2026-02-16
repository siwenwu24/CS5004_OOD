package questions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrueFalseTest {

    @Test
    void testAnswer() {
        Question question1 = new TrueFalse("Oakland is in California.", "true");
        assertEquals("Correct", question1.answer("true"));
        assertEquals("Incorrect", question1.answer("false"));

        Question question2 = new TrueFalse("Beijing is in south of Shanghai.", "false");
        assertEquals("Correct", question2.answer("false"));
        assertEquals("Incorrect", question2.answer("true"));
        assertThrows(IllegalArgumentException.class, () -> {
            question2.answer("123");
        });
    }


    @Test
    void testToString() {
        Question question1 = new TrueFalse("Oakland is in California.", "true");
        assertEquals("TrueFalse: Oakland is in California.\nCorrect Answer: true" , question1.toString());
    }
}
