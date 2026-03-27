package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        User user = new User(1,"akos");

        //Positive case:
        //image count < 5,
        //image size < 5000 KB,
        //less than 20 posts

        List<Image> images = new ArrayList<>();
        images.add(new Image(1,"img1.jpg",1000));
        images.add(new Image(2, "img2.jpg",2000));

        Post post = user.createPost("MyPost", "blablabla", images);

        System.out.println("Post created: " + post.getId());

        //Negative case 1 - too big image
        try {
            Image badImage = new Image(3, "big.jpg", 6000);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        //Negative case 2 - too many images
        try{
            List<Image> tooManyImages = new ArrayList<>();
            for (int i=1; i<=6; i++){
                tooManyImages.add(new Image(i,"img"+i+".jpg",1000));
            }
            user.createPost("Too many images", "asdasd", tooManyImages);
        } catch (IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
