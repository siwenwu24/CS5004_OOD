package questions;

import org.junit.jupiter.api.*;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class AbstractQuestionTest {
    private Question a;
    private Question b;
    private Question c;
    private Question d;
    private Question e;
    private Question f;
    private Question g;
    private Question h;



    @BeforeEach
    void setUp() {
        this.a = new TrueFalse("Is the sky blue?", "true"); // Index 1
        this.b = new MultipleChoice("What is 1 + 1?", "2", "1", "2", "3", "4"); // Index 2
        this.c = new MultipleSelect("Select even numbers", "2 4", "1", "2", "3", "4"); // Index 3
        this.d = new Likert("Rate your happiness on a scale of 1 to 5"); // Index 4
        this.e = new TrueFalse("Does the sun rise from the east?", "true"); // Index 1, different text
        this.f = new MultipleChoice("What is 2 * 2?", "4", "1", "2", "3", "4"); // Index 2, different text
        this.g = new MultipleSelect("Select prime numbers", "2 3", "1", "2", "3", "4"); // Index 3, different text
        this.h = new Likert("Rate your satisfaction on a scale of 1 to 5"); // Index 4, different text

    }

    @Test
    void testGetText() {
        assertEquals("Is the sky blue?", a.getText());
        assertEquals("What is 1 + 1?", b.getText());
        assertEquals("Select even numbers",c.getText());
        assertEquals("Rate your happiness on a scale of 1 to 5", d.getText());
        assertEquals("Does the sun rise from the east?", e.getText());
        assertEquals("What is 2 * 2?", f.getText());
        assertEquals("Select prime numbers", g.getText());
        assertEquals("Rate your satisfaction on a scale of 1 to 5", h.getText());
    }


    @Test
    void testCompareTo() {
        assertEquals(-1, a.compareTo(b),"True/False comes before MultipleChoice");
        assertEquals(-1, a.compareTo(c),"True/False comes before MultipleSelect");
        assertEquals(-1, a.compareTo(d),"True/False comes before Likert");
        assertEquals(-1, b.compareTo(c),"MultipleChoice comes before MultipleSelect");
        assertEquals(-1, b.compareTo(d),"MultipleChoice comes before Likert");
        assertEquals(-1, c.compareTo(d),"MultipleSelect comes before Likert");
    }


    /**
     Test that verifies that an array or collection that contains question objects is sorted correctly.
     */
    @Test
    void testRightOrder() {
        Question[] questionnaire = {h, g, f, e, d, c, b, a};
        Arrays.sort(questionnaire);

        assertSame(questionnaire[0], e,"True/False questions come before any of the other questions types in their absolute ordering");
        assertSame(questionnaire[1], a,"True/False questions come before any of the other questions types in their absolute ordering");
        assertSame(questionnaire[2], b,"multiple choice questions come before multiple select and Likert questions but that they come after True/False questions in their absolute ordering");
        assertSame(questionnaire[3], f,"multiple choice questions come before multiple select and Likert questions but that they come after True/False questions in their absolute ordering");
        assertSame(questionnaire[4], c,"multiple select questions come before Likert questions but that they come after True/False and multiple choice questions in their absolute ordering");
        assertSame(questionnaire[5], g,"multiple select questions come before Likert questions but that they come after True/False and multiple choice questions in their absolute ordering");
        assertSame(questionnaire[6], d,"Likert questions come after any of the other questions types in their absolute ordering");
        assertSame(questionnaire[7], h,"Likert questions come after any of the other questions types in their absolute ordering");
    }
}