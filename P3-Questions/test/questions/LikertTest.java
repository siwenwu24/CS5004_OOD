package questions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LikertTest {

    @Test
    void testValidRange() {
        Question question = new Likert("Rate your satisfaction from 1 to 5");
        assertEquals("Correct", question.answer("1"));
        assertEquals("Correct", question.answer("2"));
        assertEquals("Correct", question.answer("3"));
        assertEquals("Correct", question.answer("4"));
        assertEquals("Correct", question.answer("5"));
        assertEquals("Incorrect", question.answer("6"));
        assertEquals("Incorrect", question.answer("-1"));
        assertEquals("Incorrect", question.answer("good"));
    }

    @Test
    void testToString() {
        Question question = new Likert("Rate your satisfaction from 1 to 5");
        assertEquals("Likert: Rate your satisfaction from 1 to 5", question.toString());
    }
}