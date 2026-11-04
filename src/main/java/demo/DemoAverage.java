package demo;

import questiontypes.basic.Collatz;
import questiontypes.basic.EvenSumRange;
import questiontypes.basic.HalfToZero;
import questiontypes.basic.ProductOddRange;
import questiontypes.basic.Progression;
import questiontypes.basic.SumMultiplesFour;
import questiontypes.basic.SumThreeFiveQuestion;
import questiontypes.checksum.BitwiseChecksum;
import questiontypes.checksum.CheckSumString;
import questiontypes.checksum.CheckSumValue;
import questiontypes.crypto.Decryption;
import questiontypes.crypto.DoubleEncrypt;
import questiontypes.crypto.Encryption;
import questiontypes.crypto.NumCols;
import questiontypes.location.DistanceTwoPoints;
import questiontypes.location.TotalDistance;
import questiontypes.numbers.AddPairs;
import questiontypes.numbers.Average;
import questiontypes.numbers.Factors;
import questiontypes.numbers.Fibonacci;
import questiontypes.numbers.Primes;
import questiontypes.numbers.PythTriplets;
import questiontypes.numbers.SophieGermain;
import questiontypes.termrewriting.AltRewriting;
import questiontypes.termrewriting.ReducesToX;
import questiontypes.termrewriting.RewritingNSteps;
import questiontypes.termrewriting.RewritingToCompletion;
import questiontypes.time.ClosestDateTime;
import questiontypes.time.DiffMills;
import questiontypes.time.TimeTraveller;
import questiontypes.verybasic.NextBiggestEven;
import quizframework.McqQuestion;
import quizframework.NumericQuestion;
import quizframework.Quiz;

import java.io.FileNotFoundException;
import java.io.PrintStream;

public class DemoAverage {

    public static final int NUM_ANSWERS = 6; //Total number of answers, correct and incorrect

    /*Single Question quiz to demo in lectures */
    public static void main(String[] args) {

        Quiz quiz = new Quiz("Demo Quiz", "Single question quiz to demo in lectures.");

        McqQuestion average = new Average();
        average.createQuestion(NUM_ANSWERS);
        quiz.addQuestion(average);

        if (quiz.hasFaults()) {
            System.out.println("Quiz has Errors:");
            System.out.println(quiz);
        } else {
            final String fileName = "DemoAverage";
            try {
                PrintStream stream = new PrintStream(fileName + ".txt");
                quiz.generateText2Qti(stream);
                stream.close();
            } catch (FileNotFoundException fne) {
                System.out.println("Cannot open " + fileName);
            }
        }
    }
}
