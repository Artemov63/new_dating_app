package model;

public class SearchSettings {

    //-------ATTRIBUTES--------

    private String maxDistanceFromYou;
    private String gender;
    private String location;
    private int minAge;
    private int maxAge;


    //------GETTERS/SETTERS----

    public String getMaxDistanceFromYou() {
        return maxDistanceFromYou;
    }

    public void setMaxDistanceFromYou(String maxDistanceFromYou) {
        this.maxDistanceFromYou = maxDistanceFromYou;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public int getMaxAge() {
        return maxAge;
    }

    public void setMaxAge(int maxAge) {
        this.maxAge = maxAge;
    }
}
