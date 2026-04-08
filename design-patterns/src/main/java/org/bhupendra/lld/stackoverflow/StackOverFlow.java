package org.bhupendra.lld.stackoverflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StackOverFlow {
    private Map<Integer, Question> questions;
    private Map<Integer, User> users;

    private static volatile StackOverFlow instance;

    private StackOverFlow() {
        questions =  new HashMap<>();
        users = new HashMap<>();
    }

    public static StackOverFlow getInstance() {
        if (instance == null) {
            synchronized (StackOverFlow.class) {
                if (instance == null) {
                    instance = new StackOverFlow();
                }
            }
        }
        return instance;
    }

    public User registerUser(String alice) {
        User user = new User(alice);
        if (users.containsKey(alice)) {
            user = users.get(alice);
        }else{
            users.put(user.getId(),user);
        }
        return user;
    }

    public Question postQuestion(User author, String title, String questionText, List<String> tags) {
        Question question = new Question(title,questionText,author,tags);
        questions.put(question.getId(), question);
        return question;
    }

    public Answer answerQuestion(User author, Question question, String answerText) {
        Answer answer = new Answer(answerText,question,author);
        question.addAnswer(answer);
        return answer;
    }

    public void voteOnQuestion(User user, Question q, VoteType voteType) {
        q.vote(user, voteType);
    }
    public void voteOnAnswer(User user, Answer answer, VoteType voteType) {
        answer.vote(user, voteType);
    }

    public void commentOnQuestion(User user, Question q, String content) {
        Comment comment = new Comment(user,content);
        q.comment(comment);
    }

    public void commentOnAnswer(User user, Answer answer, String content) {
        Comment comment = new Comment(user,content);
        answer.comment(comment);
    }

    public void acceptAnswer(User questionOwner, Question q, Answer a) {
        if(q.getAuthor().equals(questionOwner)) {
            q.acceptAnswer(a);
        }
    }
}
