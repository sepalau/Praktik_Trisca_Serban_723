package org.example.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Event {
    private int id;
    private int fahrerId;
    private EventType type;
    private int basePoints;
    private int lap;


    public Event() {
    }
    public Event(int id, int fahrerId, EventType type, int basePoints, int lap) {
        this.id = id;
        this.fahrerId = fahrerId;
        this.type = type;
        this.basePoints = basePoints;
        this.lap = lap;
    }
    public int getId() {
        return id;
    }
    public int getFahrerId() {
        return fahrerId;
    }
    public EventType getType() {
        return type;
    }
    public int getBasePoints() {
        return basePoints;
    }
    public int getLap() {
        return lap;
    }
    @Override
    public String toString() {
        return "Event [id=" + id + ", fahrerId=" + fahrerId + ", type=" + type + ", basePoints=" + basePoints
                + ", lap=" + lap + "]";
    }

}
