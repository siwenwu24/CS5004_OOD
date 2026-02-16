package questions;

/**
 * Represents a Likert scale question, a specialized form of question that asks
 * respondents to rate the level of their agreement to a statement on a scale of 1 to 5.
 * This class extends {@link AbstractQuestion} to provide specific functionality for Likert scale questions.
 * <p>
 * A Likert scale question does not have a 'correct' or 'incorrect' answer in the traditional sense,
 * but for the purpose of this implementation, it accepts answers in the range of 1 to 5 (inclusive).
 * Any response outside of this range is considered 'incorrect'.
 */
public class Likert extends AbstractQuestion {

    /**
     * Constructs a new Likert question with the specified question text.
     *
     * @param questionText The text of the Likert scale question.
     */
    public Likert(String questionText) {
        super(questionText);
    }

    /**
     * Evaluates the given answer to determine if it falls within the valid range for Likert scale responses.
     *
     * @param answer The user's answer to the question, expected to be a numeric string between "1" and "5".
     * @return Correct if the answer is within the valid range, Incorrect otherwise.
     */
    @Override
    public String answer(String answer){
        try{
            int answerIndex = Integer.parseInt(answer);
            return (answerIndex >= 1 && answerIndex <= 5) ? CORRECT : INCORRECT;
        } catch (NumberFormatException e){
            return INCORRECT;
        }
    }


    /**
     * Provides a string representation of this Likert question.
     *
     * @return A string that includes the question text.
     */
    @Override
    public String toString() {
        return "Likert: " + getText();
    }
}
