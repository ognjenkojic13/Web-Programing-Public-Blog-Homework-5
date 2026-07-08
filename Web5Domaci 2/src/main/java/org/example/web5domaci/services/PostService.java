package org.example.web5domaci.services;

import org.example.web5domaci.entites.Comment;
import org.example.web5domaci.entites.Post;
import org.example.web5domaci.repositories.CommentRepository;
import org.example.web5domaci.repositories.PostRepository;

import javax.inject.Inject;
import java.util.List;

public class PostService {

    @Inject
    private PostRepository postRepository;

    @Inject
    private CommentRepository commentRepository;

    public PostService() {
    }

    public Post addPost(Post post) {
        return postRepository.addPost(post);
    }

    public List<Post> allPosts() {
        return postRepository.allPosts();
    }

    public Post findPost(Integer id) {
        return postRepository.findPost(id);
    }

    public void deletePost(Integer id) {
        postRepository.deletePost(id);
    }
    public Comment addCommentToPost(Integer postId, Comment comment) {
        Post post = postRepository.findPost(postId);
        if (post != null) {
            comment.setPostId(postId);
            Comment savedComment = commentRepository.addComment(comment);
            post.addComment(savedComment);
            return savedComment;
        }
        return null;
    }
}
