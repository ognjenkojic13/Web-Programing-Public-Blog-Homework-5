package org.example.web5domaci.repositories;




import org.example.web5domaci.entites.Comment;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemoryCommentRepository implements CommentRepository {
    private static List<Comment> comments = new CopyOnWriteArrayList<>();

    public InMemoryCommentRepository() {
        System.out.println(this);
    }

    @Override
    public synchronized Comment addComment(Comment comment) {
        Integer id = comments.size();
        comment.setId(id);
        comments.add(comment);
        return comment;
    }

    @Override
    public List<Comment> allComments() {
        return new ArrayList<>(comments);
    }

    @Override
    public Comment findComment(Integer id) {
        return comments.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void deleteComment(Integer id) {
        comments.removeIf(c -> c.getId().equals(id));
    }
}
