import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Ticket {
    String title;
    int impact;
    int urgency;
    String priority;

    Ticket(String title, int impact, int urgency) {
        this.title = title;
        this.impact = impact;
        this.urgency = urgency;
        this.priority = calculatePriority();
    }

    private String calculatePriority() {
        int score = impact + urgency;
        if (score >= 9) return "P1 Critical";
        if (score >= 7) return "P2 High";
        if (score >= 5) return "P3 Medium";
        return "P4 Low";
    }

    String toCsv() {
        return title + "," + impact + "," + urgency + "," + priority + "\n";
    }
}

public class IncidentPrioritizer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Ticket> tickets = new ArrayList<>();

        while (true) {
            System.out.println("\nIncident Ticket Prioritizer");
            System.out.println("1. Add ticket");
            System.out.println("2. List tickets");
            System.out.println("3. Export CSV");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Ticket title: ");
                String title = scanner.nextLine();

                System.out.print("Impact 1-5: ");
                int impact = Integer.parseInt(scanner.nextLine());

                System.out.print("Urgency 1-5: ");
                int urgency = Integer.parseInt(scanner.nextLine());

                tickets.add(new Ticket(title, impact, urgency));
                System.out.println("Ticket added.");
            } else if (choice.equals("2")) {
                for (Ticket t : tickets) {
                    System.out.println(t.title + " | Impact: " + t.impact + " | Urgency: " + t.urgency + " | " + t.priority);
                }
            } else if (choice.equals("3")) {
                exportCsv(tickets);
            } else if (choice.equals("0")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    private static void exportCsv(List<Ticket> tickets) {
        try (FileWriter writer = new FileWriter("incident_report.csv")) {
            writer.write("title,impact,urgency,priority\n");
            for (Ticket t : tickets) {
                writer.write(t.toCsv());
            }
            System.out.println("Exported incident_report.csv");
        } catch (IOException e) {
            System.out.println("Error exporting CSV.");
        }
    }
}
