import java.util.*;

class Job {
    int id, deadline, profit;

    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class JobSchedulingSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of jobs:");
        int n = sc.nextInt();

        Job[] jobs = new Job[n];

        System.out.println("Enter job details: id deadline profit");
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            int deadline = sc.nextInt();
            int profit = sc.nextInt();
            jobs[i] = new Job(id, deadline, profit);
        }

        // Sort jobs by profit (highest first)
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Find maximum deadline to define time slots
        int maxDeadline = 0;
        for (Job job : jobs) {
            if (job.deadline > maxDeadline) maxDeadline = job.deadline;
        }

        int[] slots = new int[maxDeadline + 1];
        Arrays.fill(slots, -1); // -1 means empty slot

        int totalProfit = 0;
        int countJobs = 0;

        for (Job job : jobs) {
            // Find a free slot from job.deadline to 1
            for (int j = job.deadline; j > 0; j--) {
                if (slots[j] == -1) {
                    slots[j] = job.id;
                    totalProfit += job.profit;
                    countJobs++;
                    break;
                }
            }
        }

        System.out.println("Total Jobs Done: " + countJobs);
        System.out.println("Total Profit: " + totalProfit);
        System.out.print("Job Sequence: ");
        for (int i = 1; i <= maxDeadline; i++) {
            if (slots[i] != -1)
                System.out.print(slots[i] + " ");
        }
    }
}
