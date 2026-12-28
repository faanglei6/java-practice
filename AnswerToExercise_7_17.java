import java.util.Scanner;

public class AnswerToExercise_7_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = input.nextInt();

        String[] names = new String[n];
        double[] scores = new double[n];

        System.out.println("Enter each student's name and score:");
        for (int i = 0; i < n; i++) {
            names[i] = input.next();
            scores[i] = input.nextDouble();
        }

        sortDescending(names, scores);

        System.out.println("Students in descending order of score:");
        for (int i = 0; i < n; i++) {
            System.out.println(names[i]);
        }

        input.close();
    }

    public static void sortDescending(String[] names, double[] scores) {
        for (int i = 0; i < scores.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < scores.length; j++) {
                if (scores[j] > scores[maxIndex]) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                double tempScore = scores[i];
                scores[i] = scores[maxIndex];
                scores[maxIndex] = tempScore;

                String tempName = names[i];
                names[i] = names[maxIndex];
                names[maxIndex] = tempName;
            }
        }
    }
}
