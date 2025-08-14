package com.votingsystem;

import java.util.*;

public class VotingSystem {
    private static Map<String, Voter> voterRegistry = new HashMap<>();
    private static Map<String, Integer> candidates = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Add candidates
        candidates.put("Alice", 0);
        candidates.put("Bob", 0);
        candidates.put("Charlie", 0);

        System.out.println("Welcome to the Online Voting System!");

        while (true) {
            System.out.print("\nEnter your name (or type 'exit' to finish): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            Voter voter = voterRegistry.get(name);
            if (voter == null) {
                voter = new Voter(name);
                voterRegistry.put(name, voter);
            }

            if (voter.hasVoted()) {
                System.out.println("Sorry, you have already voted.");
                continue;
            }

            System.out.println("Candidates:");
            for (String candidate : candidates.keySet()) {
                System.out.println("- " + candidate);
            }

            System.out.print("Enter the candidate you want to vote for: ");
            String vote = scanner.nextLine();

            if (candidates.containsKey(vote)) {
                candidates.put(vote, candidates.get(vote) + 1);
                voter.vote();
                System.out.println("Vote cast successfully!");
            } else {
                System.out.println("Invalid candidate.");
            }
        }

        // Show Results
        System.out.println("\nVoting Results:");
        for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " vote(s)");
        }

        scanner.close();
    }
}
