package org.example.web5domaci.services;


import org.example.web5domaci.entites.Comment;
import org.example.web5domaci.repositories.CommentRepository;

import javax.inject.Inject;
import java.util.List;

public class CommentService {

    @Inject
    private CommentRepository commentRepository;

    public CommentService() {
    }

    public Comment addComment(Comment comment) {
        return commentRepository.addComment(comment);
    }

    public List<Comment> allComments() {
        return commentRepository.allComments();
    }

    public Comment findComment(Integer id) {
        return commentRepository.findComment(id);
    }

    public void deleteComment(Integer id) {
        commentRepository.deleteComment(id);
    }


}
