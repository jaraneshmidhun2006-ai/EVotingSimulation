import java.util.*;

public class EVotingSimulation {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, Integer> candidates = new LinkedHashMap<>();
    private static final Set<String> voters = new HashSet<>();

    public static void main(String[] args) {
        // Initialize candidates
        candidates.put("Alice", 0);
        candidates.put("Bob", 0);
        candidates.put("Charlie", 0);

        System.out.println("=== E-Voting Simulation App ===");
        boolean running = true;

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Vote");
            System.out.println("2. Show Results");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    vote();
                    break;
                case 2:
                    showResults();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using the E-Voting Simulation App!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void vote() {
        System.out.print("Enter your voter ID: ");
        String voterId = scanner.nextLine().trim();

        if (voters.contains(voterId)) {
            System.out.println("You have already voted. Multiple votes are not allowed.");
            return;
        }

        System.out.println("Candidates:");
        int i = 1;
        for (String candidate : candidates.keySet()) {
            System.out.println(i + ". " + candidate);
            i++;
        }
        System.out.print("Enter the candidate number to vote for: ");
        int candidateNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (candidateNumber < 1 || candidateNumber > candidates.size()) {
            System.out.println("Invalid candidate number.");
            return;
        }

        String candidateName = (new ArrayList<>(candidates.keySet())).get(candidateNumber - 1);
        candidates.put(candidateName, candidates.get(candidateName) + 1);
        voters.add(voterId);
        System.out.println("Thank you! Your vote for " + candidateName + " has been recorded.");
    }

    private static void showResults() {
        System.out.println("\n=== Voting Results ===");
        for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " votes");
        }
    }
}
