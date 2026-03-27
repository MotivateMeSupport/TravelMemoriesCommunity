package org.example;

import java.util.ArrayList;
import java.util.List;

public class Post {

    private int id;
    private String title;
    private String description;
    private List<Image> images;

    private static final int MAX_IMAGES = 5;

    public Post(int id, String title, String description){
        this.id = id;
        this.title = title;
        this.description = description;
        this.images = new ArrayList<>();
    }

    public void addImage(Image image){
        if (!canAddImage()){
            throw new IllegalStateException("A post cannot contain more than 5 images");
        }

        images.add(image);
    }

    public boolean canAddImage(){
        return images.size() < MAX_IMAGES;
    }

    public int getId(){
        return id;
    }
}
