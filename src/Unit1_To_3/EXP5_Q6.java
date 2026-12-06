package Unit1_To_3;
import java.util.Arrays;
import java.util.Scanner;
 public class EXP5_Q6 {
    public static void main(String[] args) {
        PlacementDrive.main(args);
    }
static class Candidate {
    int candidate_Id;
    String name;
    int aptitude;
    int technical;
    int communication;

    public Candidate(int candidate_Id, String name, int aptitude, int technical, int communication) {
        this.candidate_Id = candidate_Id;
        this.name = name;
        this.aptitude = aptitude;
        this.technical = technical;
        this.communication = communication;
    }

    public int getTotalScore() {
        return aptitude + technical + communication;
    }
}

static class PlacementDrive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int N = scanner.nextInt();
        int K = scanner.nextInt();

        Candidate[] candidates = new Candidate[N];
        for (int i = 0; i < N; i++) {
            int id = scanner.nextInt();
            String name = scanner.next();
            int apt = scanner.nextInt();
            int tech = scanner.nextInt();
            int comm = scanner.nextInt();
            candidates[i] = new Candidate(id, name, apt, tech, comm);
        }

        // Sort: Descending by Total Score; Ascending by Candidate_Id if scores are tied
        Arrays.sort(candidates, (a, b) -> {
            int scoreCompare = Integer.compare(b.getTotalScore(), a.getTotalScore());
            if (scoreCompare != 0) {
                return scoreCompare;
            }
            return Integer.compare(a.candidate_Id, b.candidate_Id);
        });

        // Display Top K Candidates
        for (int i = 0; i < K && i < N; i++) {
            System.out.println(candidates[i].candidate_Id + " " + candidates[i].name + " " + candidates[i].getTotalScore());
        }

        scanner.close();
    }
}
 }