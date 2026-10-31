package Questions;
import java.util.Random;

public class VectorQuestions {
    private static Random random = new Random();

    public Questions generate(String subtopic) {
        switch (subtopic) {
            case "Vector Notation":
                return VectorNotationQuestion();
            /*case "Magnitude & Direction":
                return MagnitudeDirectionQuestion();
            case "Vector Geometry":
                return VectorGeometryQuestion();*/
            default:
                return new Questions(
                        "No questions available for this subtopic.", 1);
        }
    }
    private Questions VectorNotationQuestion() {
        int template = random.nextInt(4);
        int ax = randomNonZero(-8, 8);
        int ay = randomNonZero(-8, 8);
        int bx = randomNonZero(-8, 8);
        int by = randomNonZero(-8, 8);
//TODO: for question requiring validation, have a list of preset questions run through solver, solver solves them but validation not needed.
        switch (template) {
            case 0:
                String q1 = "Given a = (" + ax + ", " + ay + ") and b = (" + bx + ", " + by + "), " +
                        "find a + b.";
                return new Questions(q1, 1);
            case 1:
                int k = randomNonZero(2, 5);
                int m = randomNonZero(2, 5);
                String q2 = "Given a = (" + ax + "," + ay + ") and b = (" + bx + "," + by + "), " +
                        "find " + k + "a - " + m + "b.";
                return new Questions(q2, 1);
            case 2:
                String q3 = "Given OA = (" + ax + ", " + ay + ") and OB = (" +
                        bx + ", " + by + "), find vector AB.";
                return new Questions(q3, 1);
            default:
                String q4 = "Given a = (" + ax + ", " + ay +
                        "), find the magnitude of vector a.";
                return new Questions(q4, 1);
        }
    }
    private int randomNonZero(int min, int max) {
        int value;
        do {
            value = random.nextInt(max - min + 1) + min;
        }
        while (value == 0);
        return value;
    }
}