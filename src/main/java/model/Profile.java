package model;

public class Profile {

    //-------ATTRIBUTES--------

    private String description;
    private String interests;
    private int age;
    // дублировать ли тут уде существующую инф. по типу Имя, Фамилия?
    private String distanceBetweenYou;

    //------GETTERS/SETTERS----

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInterests() {
        return interests;
    }

    public void setInterests(String interests) {
        this.interests = interests;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDistanceBetweenYou() {
        return distanceBetweenYou;
    }

    public void setDistanceBetweenYou(String distanceBetweenYou) {
        this.distanceBetweenYou = distanceBetweenYou;
    }
}
