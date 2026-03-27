package org.example;

public class Image {

    private int id;
    private String fileName;
    private int sizeInKb;

    private static final int MAX_SIZE_KB = 5000;

    public Image(int id, String fileName, int sizeInKb){
        this.id = id;
        this.fileName = fileName;
        this.sizeInKb = sizeInKb;

        validateSize();
    }

    public void validateSize(){
        if(sizeInKb > MAX_SIZE_KB){
            throw new IllegalArgumentException("Image size cannot exceed 5000 KB");
        }
    }

}
