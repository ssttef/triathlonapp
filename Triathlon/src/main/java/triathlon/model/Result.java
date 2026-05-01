package triathlon.model;

import java.util.Objects;

public class Result extends Entity<Integer> {
    private Integer participantId;
    private Integer raceId;
    private Double points;

    public Result(Integer participantId, Integer raceId, Double points) {
        this.participantId = participantId;
        this.raceId = raceId;
        this.points = points;
    }

    public Integer getParticipantId() {
        return participantId;
    }

    public Integer getRaceId() {
        return raceId;
    }

    public Double getPoints() {
        return points;
    }

    public void setParticipantId(Integer participantId) {
        this.participantId = participantId;
    }

    public void setRaceId(Integer raceId) {
        this.raceId = raceId;
    }

    public void setPoints(Double points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Result{" +
                "id=" + getId() +
                ", participantId=" + participantId +
                ", raceId=" + raceId +
                ", points=" + points +
                '}';
    }
}