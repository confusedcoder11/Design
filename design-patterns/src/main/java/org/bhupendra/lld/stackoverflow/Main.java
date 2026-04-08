package org.bhupendra.lld.stackoverflow;

import java.util.Arrays;

public class Main {
        public static void main(String[] args) {
            StackOverFlow system = StackOverFlow.getInstance();

            User alice = system.registerUser("Alice");
            User bob = system.registerUser("Bob");

            Question q = system.postQuestion(alice, "What is Java?", "Explain Java basics.", Arrays.asList("java", "basics"));

            Answer a = system.answerQuestion(bob, q, "Java is a high-level, OOP language.");

            system.voteOnQuestion(bob, q, VoteType.UPVOTE);
            system.voteOnAnswer(alice, a, VoteType.UPVOTE);

            system.acceptAnswer(alice, q, a);

            system.commentOnQuestion(bob, q, "Nice question!");
            system.commentOnAnswer(alice, a, "Great answer!");

            System.out.println("Reputation of Alice: " + alice.getReputation());
            System.out.println("Reputation of Bob: " + bob.getReputation());

        }
}
