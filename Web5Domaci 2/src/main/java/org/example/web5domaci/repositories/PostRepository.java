package org.example.web5domaci.repositories;


import org.example.web5domaci.entites.Post;

import java.util.List;

public interface PostRepository {
    Post addPost(Post post);
    List<Post> allPosts();
    Post findPost(Integer id);
    void deletePost(Integer id);
}
