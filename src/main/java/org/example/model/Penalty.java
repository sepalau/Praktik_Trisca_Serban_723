package org.example.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Penalty {
    private int id;
    private int driverId;
    private PenaltyReason reason;
    private int seconds;
    private int lap;


    public Penalty() {

    }
    public Penalty(int id, int driverId, PenaltyReason reason, int seconds, int lap) {
        this.id = id;
        this.driverId = driverId;
        this.reason = reason;
        this.seconds = seconds;
        this.lap = lap;
    }
    public int getId() {
        return id;
    }
    public int getDriverId() {
        return driverId;
    }
    public PenaltyReason getReason() {
        return reason;
    }
    public int getSeconds() {
        return seconds;
    }
    public int getLap() {
        return lap;
    }

    @Override
    public String toString() {
        return "Penalty [id=" + id + ", driverId=" + driverId + ", reason=" + reason + ", seconds=" + seconds
                + ", lap=" + lap + "]";
    }

}
