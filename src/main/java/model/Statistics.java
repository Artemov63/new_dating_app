package model;

public class Statistics {

    //-------ATTRIBUTES--------

    private int likesReceived;
    private int likesGiven;
    private int matchesCount;
    private int messagesCount;


    //------GETTERS/SETTERS----

    public int getLikesReceived() {
        return likesReceived;
    }

    public void setLikesReceived(int likesReceived) {
        this.likesReceived = likesReceived;
    }

    public int getLikesGiven() {
        return likesGiven;
    }

    public void setLikesGiven(int likesGiven) {
        this.likesGiven = likesGiven;
    }

    public int getMatchesCount() {
        return matchesCount;
    }

    public void setMatchesCount(int matchesCount) {
        this.matchesCount = matchesCount;
    }

    public int getMessagesCount() {
        return messagesCount;
    }

    public void setMessagesCount(int messagesCount) {
        this.messagesCount = messagesCount;
    }
}
