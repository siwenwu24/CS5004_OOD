package questions;

import java.util.Arrays;

/**
 * Represents a multiple-choice question. This class extends {@link AbstractQuestion} and provides
 * functionality specific to questions where respondents select a single answer from a list of options.
 * <p>
 * A multiple-choice question has a text statement and a set of options, one of which is the correct answer.
 * The answer method evaluates a user's response against the correct answer and returns correctness.
 */
public class MultipleChoice extends AbstractQuestion {

    /** The correct answer to the question. It is stored as the correct option's index as a string. */
    private final String correctAnswer;

    /** The list of options for the question. */
    private final String[] options;

    /**
     * Constructs a new MultipleChoice question with the specified question text, correct answer and a variable number of options.
     *
     * @param questionText The text of the question.
     * @param correctAnswer The correct answer to the question, expected to be the right index of one of the options.
     * @param options A variable number of strings representing the answer options.
     * @throws IllegalArgumentException if the number of options is less than 3 or more than 8.
     */
    public MultipleChoice(String questionText, String correctAnswer, String... options){
        super(questionText);
        if (options.length < 3 || options.length > 8) {
            throw new IllegalArgumentException("Number of options must be between 3 and 8.");
        }
        this.correctAnswer = correctAnswer;
        this.options = options;
    }

    /**
     * Evaluates the given answer to determine if it is correct.
     * The answer should be the index of one of the options (starting from 1).
     *
     * @param answer The user's answer to the question, expected to be the index of one of the options.
     * @return "Correct" if the provided answer matches the correct answer's index, "Incorrect" otherwise.
     */
    @Override
    public String answer(String answer) {
        return (answer.trim().equals(correctAnswer)) ? CORRECT : INCORRECT;
    }


    /**
     * Provides a string representation of this MultipleChoice question.
     *
     * @return A string that includes the question text, options and correct answer.
     */
    @Override
    public String toString() {
        return "MultipleChoice: " + getText()
                + "\nOptions: " + Arrays.toString(options)
                + "\nCorrect Answer: " + correctAnswer;
    }



}


