package questions;

/**
 * Represents a True/False question. This class extends {@link AbstractQuestion} and
 * provides a specific implementation for True/False type questions.
 * <p>
 * Each True/False question has a text statement and a correct answer, which is either true or false.
 * The answer method evaluates a user's response against the correct answer and returns correctness.
 */
public class TrueFalse extends AbstractQuestion{

    /**
     The correct answer to the question.
     */
    private final String correctAnswer;


    /**
     * Constructs a new TrueFalse question with the specified question text and correct answer.
     *
     * @param questionText The text of the question.
     * @param correctAnswer The correct answer to the question (true or false).
     */
    public TrueFalse(String questionText, String correctAnswer){
        super(questionText);
        this.correctAnswer = correctAnswer.trim().toLowerCase();
    }


    /**
     * Evaluates the given answer to determine if it is correct.
     *
     * @param answer The user's answer to the question, expected to be "true" or "false".
     * @return "Correct" if the provided answer matches the correct answer, "Incorrect" otherwise.
     * @throws IllegalArgumentException if the provided answer is not "true" or "false".
     */
    @Override
    public String answer(String answer){
        String answerLowerCase = answer.trim().toLowerCase();
        return (answerLowerCase.equals(correctAnswer)) ? CORRECT : INCORRECT;
    }


    /**
     * Provides a string representation of this True/False question.
     *
     * @return A string that includes the question text and correct answer.
     */
    @Override
    public String toString() {
        return "TrueFalse: " + getText()
               + "\nCorrect Answer: " + correctAnswer;
    }


}



