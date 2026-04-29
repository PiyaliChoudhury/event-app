package com.event;

public class Event {
    private String name;
    private String date;
    private String location;
    private String image;

    public Event(String name, String date, String location, String image) {
        this.name = name;
        this.date = date;
        this.location = location;
        this.image = image;
    }

    public String getName() { return name; }
    public String getDate() { return date; }
    public String getLocation() { return location; }
    public String getImage() { return image; }
}
