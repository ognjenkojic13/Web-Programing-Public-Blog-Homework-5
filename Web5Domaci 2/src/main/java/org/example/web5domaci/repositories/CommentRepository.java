package org.example.web5domaci.repositories;


import org.example.web5domaci.entites.Comment;

import java.util.List;

public interface CommentRepository {
    Comment addComment(Comment comment);
    List<Comment> allComments();
    Comment findComment(Integer id);
    void deleteComment(Integer id);
}
