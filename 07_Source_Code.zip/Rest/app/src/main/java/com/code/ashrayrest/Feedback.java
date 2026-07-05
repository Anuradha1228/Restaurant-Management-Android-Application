package com.code.ashrayrest;

public class Feedback {
    private String userName;
    private int rating;
    private String comment;

    public Feedback(String userName, int rating, String comment) {
        this.userName = userName;
        this.rating = rating;
        this.comment = comment;
    }

    public String getUserName() { return userName; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}