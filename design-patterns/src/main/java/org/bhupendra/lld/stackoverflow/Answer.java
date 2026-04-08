package org.bhupendra.lld.stackoverflow;

import lombok.Getter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Answer implements Votable, Commentable {
    private static int counter = 0;
    private int id;
    private String content;
    private Question question;
    private User author;
    private boolean isAccepted;
    private List<Comment> comments;
    private List<Vote> votes;
    private Timestamp createdAt;

    public Answer(String content, Question question, User author) {
        this.id = counter++;
        this.content = content;
        this.question = question;
        this.author = author;
        this.isAccepted = false;
        this.comments = new ArrayList<>();
        this.votes = new ArrayList<>();
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

    @Override
    public void comment(Comment comment) {
        comments.add(comment);
    }

    @Override
    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public void vote(User user, VoteType voteType) {
        votes.add(new Vote(user, voteType));
        author.updateReputation(VoteType.UPVOTE.equals(voteType) ? 10 : -2);
    }

    @Override
    public int getVoteCount() {
        return (int) (votes.stream().filter(vote -> vote.getVoteType().equals(VoteType.UPVOTE)).count()
                        - votes.stream().filter(vote -> vote.getVoteType().equals(VoteType.DOWNVOTE)).count());
    }

    public void markAccepted(){
        isAccepted = true;
        author.updateReputation(15); // reputation gain for accepted answer
    }
}
