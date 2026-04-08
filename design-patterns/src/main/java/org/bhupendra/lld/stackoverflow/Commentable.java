package org.bhupendra.lld.stackoverflow;

import java.util.List;

public interface Commentable {
    void comment(Comment comment);
    List<Comment> getComments();
}
