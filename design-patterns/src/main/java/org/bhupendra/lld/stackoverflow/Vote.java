package org.bhupendra.lld.stackoverflow;


import lombok.Getter;

@Getter
public class Vote {
    private User voter;
    private VoteType voteType;

    public Vote(User voter, VoteType voteType) {
        this.voter = voter;
        this.voteType = voteType;
    }
}
