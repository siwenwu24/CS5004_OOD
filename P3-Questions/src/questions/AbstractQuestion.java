package questions;

import java.util.Arrays;
import java.util.List;

/**
 * This abstract class represents a generic question. It serves as the base for all types of questions,
 * providing common attributes and methods. All subclasses derived from this class must implement the
 * {@code answer} and {@code getQuestionIndex} methods.
 * This class also implements the {@link Comparable} interface, allowing instances of questions to be sorted based on the type index and questionText.
 */
public abstract class AbstractQuestion implements Question {

    /** The text description of the question. */
    protected String questionText;
    private final List<String> compareOrder = Arrays.asList("TrueFalse", "MultipleChoice", "MultipleSelect", "Likert");


    /**
     * Constructs a question with a specified text description.
     *
     * @param questionText the text description of the question
     */
    public AbstractQuestion(String questionText) {
        this.questionText = questionText;
    }

    /**
     * Returns the text of the question.
     *
     * @return the question text
     */
    public String getText() {
        return questionText;
    }

    /**
     * Abstract method to be implemented by subclasses to provide the logic for answering the question.
     *
     * @param answer the answer to the question provided by the user
     * @return “Correct" if the answer is correct, "Incorrect" otherwise
     */
    public abstract String answer(String answer);


    /**
     * Compares this question with another question for order. Returns -1, 0, or 1 as this question is less than, equal to, or greater than the specified question.
     *
     * @param o the question to be compared
     * @return a negative integer, zero, or a positive integer
     * @throws IllegalArgumentException if the specified object's type prevents it from being compared to this question
     */
    @Override
    public int compareTo(Question o) {

        String thisClass = this.getClass().getSimpleName();
        String otherClass = o.getClass().getSimpleName();

        if (thisClass.equals(otherClass)){
            return this.getText().compareTo(o.getText());
        } else {
            return Integer.compare(compareOrder.indexOf(thisClass),compareOrder.indexOf(otherClass));
        }
    }

}

