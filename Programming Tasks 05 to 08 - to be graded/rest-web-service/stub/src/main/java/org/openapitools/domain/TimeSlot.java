package org.openapitools.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Domain entity representing a time slot for a meeting.
 */
public class TimeSlot {
    private Long id;
    private String start;
    private String end;
    private List<Vote> votes;

    public TimeSlot() {
        this.votes = new ArrayList<>();
    }

    public TimeSlot(Long id, String start, String end) {
        this();
        this.id = id;
        this.start = start;
        this.end = end;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }

    public String getEnd() { return end; }
    public void setEnd(String end) { this.end = end; }

    public List<Vote> getVotes() { return votes; }
    public void setVotes(List<Vote> votes) { this.votes = votes; }

    public void addVote(Vote vote) { this.votes.add(vote); }

    /**
     * Check if this slot overlaps with another slot.
     */
    public boolean overlaps(TimeSlot other) {
        int thisStart = parseTime(this.start);
        int thisEnd = parseTime(this.end);
        int otherStart = parseTime(other.start);
        int otherEnd = parseTime(other.end);
        return thisStart < otherEnd && thisEnd > otherStart;
    }

    private int parseTime(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }
}
