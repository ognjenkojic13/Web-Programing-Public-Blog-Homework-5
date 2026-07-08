package org.example.web5domaci.repositories;


import org.example.web5domaci.entites.Post;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemoryPostRepository implements PostRepository {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");

    private static List<Post> posts = new CopyOnWriteArrayList<>();

    public InMemoryPostRepository() {
        System.out.println(this);
    }

    @Override
    public synchronized Post addPost(Post post) {
        Integer id = posts.size();
        post.setId(id);
        post.setDate(LocalDateTime.now().format(DATE_FORMATTER));
        posts.add(post);
        return post;
    }

    @Override
    public List<Post> allPosts() {
        return new ArrayList<>(posts);
    }

    @Override
    public Post findPost(Integer id) {
        return posts.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void deletePost(Integer id) {
        posts.removeIf(p -> p.getId().equals(id));
    }
}
