package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {

    private int id;
    private String username;
    private List<Post> posts;

    private static final int MAX_POSTS = 20;
    private static int postIdCounter = 1;

    public User(int id, String username){
        this.id=id;
        this.username=username;
        this.posts = new ArrayList<>();
    }

    public Post createPost(String title, String description, List<Image> images){
        if(!canCreatePost()){
            throw new IllegalStateException("User cannot have more than 20 posts");
        }

        Post post = new Post(postIdCounter++, title, description);

        for (Image img : images){
            post.addImage(img);
        }

        posts.add(post);

        return post;
    }

    public boolean canCreatePost() {
        return posts.size() < MAX_POSTS;
    }
}
