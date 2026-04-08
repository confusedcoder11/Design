package org.bhupendra.lld.stackoverflow;

import lombok.Getter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Question implements Votable, Commentable {
    private static int counter = 0;
    private int id;
    private String title;
    private String content;
    private User author;
    private List<Comment> comments;
    private List<Answer> answers;
    private List<String> tags;
    private List<Vote> votes;
    private Answer acceptedAnswer;
    private Timestamp createdAt;

    public Question(String title, String content, User author, List<String> tags) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.id = counter++;
        this.comments = new ArrayList<>();
        this.answers  = new ArrayList<>();
        this.tags = tags;
        this.votes = new ArrayList<>();
        this.acceptedAnswer = null;
    }

    @Override
    public void comment(Comment comment) {
        this.comments.add(comment);
    }

    @Override
    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public void vote(User user, VoteType voteType) {
        votes.add(new Vote(user, voteType));
        author.updateReputation(voteType.equals(VoteType.UPVOTE) ? 5 : -2);
    }

    @Override
    public int getVoteCount() {
        return (int) (votes.stream().filter(vote -> vote.getVoteType().equals(VoteType.UPVOTE)).count()
        - votes.stream().filter(vote -> vote.getVoteType().equals(VoteType.DOWNVOTE)).count());
    }

    public void addAnswer(Answer answer) {
        this.answers.add(answer);
    }

    public void acceptAnswer(Answer answer) {
        if (answers.contains(answer)) {
            this.acceptedAnswer = answer;
            author.updateReputation(2); // small reputation for marking accepted
            answer.markAccepted();
        }
    }

}
