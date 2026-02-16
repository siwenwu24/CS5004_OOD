package questions;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MultipleChoiceTest {

    @Test
    void testAnswer() {
        Question question1 = new MultipleChoice("What is the capital of China?", "2", "London", "Beijing", "Shanghai", "Madrid");
        assertEquals("Correct", question1.answer("2"), "Answering with the correct option should return 'Correct'.");
        assertEquals("Incorrect", question1.answer("1"), "Answering with an incorrect option should return 'Incorrect'.");
        assertEquals("Incorrect", question1.answer("5"), "Answering with an option out of range should return 'Incorrect'.");
        assertEquals("Incorrect", question1.answer("London"), "Answering with a non-numeric option should return 'Incorrect'.");
        assertEquals("Incorrect", question1.answer("-1"), "Answering with a negative index should return 'Incorrect'.");
    }

    @Test
    void testExceptionThrownForInvalidOptions() {
        assertThrows(IllegalArgumentException.class, () -> {
            new MultipleChoice("Is Python dynamically typed?", "Yes", "Yes", "No");
        }, "Creating a MultipleChoice question with less than three options should throw IllegalArgumentException.");
    }


    @Test
    void testToString() {
        Question question1 = new MultipleChoice("What is the capital of China?", "2", "London", "Beijing", "Shanghai", "Madrid");
        assertEquals("MultipleChoice: What is the capital of China?\nOptions: [London, Beijing, Shanghai, Madrid]\nCorrect Answer: 2", question1.toString());
    }





}
