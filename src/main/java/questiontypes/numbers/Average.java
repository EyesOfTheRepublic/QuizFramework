package questiontypes.numbers;

import questiontypes.numbers.utils.CoreData;
import quizframework.Answer;
import quizframework.McqQuestion;
import quizframework.utils.ArrayFormatter;
import quizframework.utils.CodeUtils;
import quizframework.utils.QuizUtils;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Checking how many numbers in a list have a specific number as a factor - version that is suitable for use with
 * autograder.
 * This is an MCQ version of the question - there is also a version that does not provide a list of possible answers
 * @see Factors
 * Code suitable for checking correctness on autograder:
 <pre>
import java.util.stream.IntStream;

public class Test {
    public static int[] numbers = {
                        904247591, 963023295, 707956470, 1319534347, 1173670849, 1056508856, 987162072,
                        802606510, 1081104480, 798923814, 1404298695, 995500506, 1214500238, 1190311850,
                        1187079138, 1208454658, 1060922226, 946823631, 1391650636, 1129199656,
                        1178824086, 1134604522, 741918096, 1429934816, 1410499091, 1169035995,
                        813065868, 744620069, 1269555133, 742961589, 760489642, 1159348537, 1049265737,
                        666055416, 1114635535, 684383882, 933038340, 717255243, 913808264, 965048253,
                        742276912, 891207431, 1317889406, 1338863725, 1290489412, 1059831864, 1043995654,
                        956161626, 673713911, 815175400, 1079899717, 938957448, 1394427680, 604268236,
                        1088795335, 918367631, 733500703, 1178395751, 922670083, 1166406084, 1016844437,
                        1048538829, 1171905501, 1137507176, 1043891810, 839696461
                };
    public static int factor = 25961;

    public static void main(String[] args) {
        Factors.numbers = numbers;
        Factors.factor = factor;

        long count = IntStream.of(Factors.numbers)
        .filter(x -> (x % Factors.factor) == 0).count();

        System.exit(count == Factors.answer() ? 0 : 1);
    }
}
 </pre>
 */

public class Average extends McqQuestion {

    private final ArrayList<Integer> listToAverage = new ArrayList<>();

    private int numToAverage;
    private double average;

    private static final double DELTA = 5.0;

    @Override
    public String createQuestionTitle() {
        return "Average?";
    }

    @Override
    public String createQuestionText() {
        final StringBuilder builder = new StringBuilder("**Average.** What is the average of the numbers  have"
                + "in the array in the code below?").append(QuizUtils.CODE_QUESTION_BOILERPLATE);

        final ArrayFormatter<Integer> formatter =
                new ArrayFormatter<>("public static int[] numbers", listToAverage);
        final StringBuilder code = CodeUtils.questionCode( "Average",
                formatter.format(2), "double");
        return builder.append(CodeUtils.toCodeBlock(new StringBuilder(code))).toString();
    }

    @Override
    public void createCalcData() {
        numToAverage = QuizUtils.genRandomInt(CoreData.MIN_NUM, CoreData.MAX_NUM);
        int runningTotal = 0;
        for (int i = 0; i < numToAverage; i++) {
            int value = QuizUtils.genRandomInt(CoreData.MULT_LIM, CoreData.MULT_LIM * 2);
            listToAverage.add(value);
            runningTotal += value;
        }
        Collections.shuffle(listToAverage);
        average = (double)runningTotal / numToAverage;
    }

    @Override
    public Answer createCorrectAnswer() {
        return Answer.makeCorrectAnswer(Double.toString(average));
    }

    public Answer createIncorrectAnswer() {
        return Answer.makeIncorrectAnswer(Double.toString(QuizUtils.genRandomDouble(average - DELTA, average + DELTA, 0)));
    }

    @Override
    public boolean checkAnswer(final Answer answer) {
        int runningTotal = 0;
        for(int elt: listToAverage) {
            runningTotal += elt;
        }

        return (double)runningTotal/listToAverage.size() == Double.parseDouble(answer.getQuestionAnswer());
    }
}
