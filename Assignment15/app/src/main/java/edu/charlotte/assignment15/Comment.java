package edu.charlotte.assignment15;

import java.util.Date;

public class Comment {
    String userID, comment, commentID, userName;
    String date;

    public Comment(){}

    public Comment(String userID, String userName, String comment, String date, String commentID) {
        this.userID = userID;
        this.comment = comment;
        this.date = date;
        this.commentID = commentID;
        this.userName = userName;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCommentID() {
        return commentID;
    }

    public void setCommentID(String commentID) {
        this.commentID = commentID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "userID='" + userID + '\'' +
                ", comment='" + comment + '\'' +
                ", commentID='" + commentID + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
