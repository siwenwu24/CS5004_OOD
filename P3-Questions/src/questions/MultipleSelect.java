package questions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a Multiple Select question where respondents can select multiple answers from a list of options.
 * This class extends {@link AbstractQuestion} to provide specific functionality for multiple correct answers.
 * <p>
 * A Multiple Select question has a text statement and a set of options.
 * The correct answer is represented as a set of selected options.
 * The answer method evaluates a user's response against the set of correct answers and returns correctness.
 */
public class MultipleSelect extends AbstractQuestion {

    /** The set of correct answers for the question. Stored as a string of space-separated option indices. */
    private final String correctAnswer;

    /** The list of options for the question. */
    private final String[] options;

    /**
     * Constructs a new MultipleSelect question with the specified question text, correct answers and a variable number of options.
     *
     * @param questionText The text of the question.
     * @param correctAnswer The correct answers to the question, expected to be a space-separated string containing the indices of the correct options.
     * @param options A variable number of strings representing the answer options.
     * @throws IllegalArgumentException if the number of options is less than 3 or more than 8.
     */
    public MultipleSelect(String questionText, String correctAnswer, String... options){
        super(questionText);
        if (options.length < 3 || options.length > 8) {
            throw new IllegalArgumentException("Number of options must be between 3 and 8.");
        }
        this.correctAnswer = correctAnswer;
        this.options = options;
    }

    /**
     * Evaluates the given answers to determine if they exactly match the correct answer set.
     * This method expects a string of space-separated answers, each representing an index of the selected options.
     * It converts both the provided answer and the correct answer into sets for comparison.
     *
     * @param answer The user's answers to the question, expected to be a space-separated string containing the indices of the selected options.
     * @return "Correct" if the provided answers exactly match the correct answer set, "Incorrect" otherwise.
     */
    @Override
    public String answer(String answer) {
        Set<String> answerSet = new HashSet<>(Arrays.asList(answer.split("\\s+")));
        Set<String> correctAnswerSet = new HashSet<>(Arrays.asList(correctAnswer.split("\\s+")));

        return answerSet.equals(correctAnswerSet) ? CORRECT : INCORRECT;
    }


    /**
     * Provides a string representation of this MultipleSelect question.
     *
     * @return A string that includes the question text, options and correct answer.
     */
    @Override
    public String toString() {
        return "MultipleSelect: " + getText()
                + "\nOptions: " + Arrays.toString(options)
                + "\nCorrect Answer: " + correctAnswer;
    }

}

