package org.example.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Driver {
    private int id;
    private String name;
    private String team;
    private DriverStatus status;
    int skillLevel;

    public Driver() {

    }
    public Driver(int id, String name, String team, DriverStatus status, int skillLevel) {
        this.id = id;
        this.name = name;
        this.team = team;
        this.status = status;
        this.skillLevel = skillLevel;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getTeam() {
        return team;
    }
    public DriverStatus getStatus() {
        return status;
    }
    public int getSkillLevel() {
        return skillLevel;
    }
    @Override
    public String toString() {
        return "["+ id +"]"+ " " + name + "  " + "("+ team + ")" + "-"+ status + " , skill=" + skillLevel;
    }
}
