package org.openapitools.domain;

/**
 * Domain entity representing a vote on a time slot.
 */
public class Vote {
    private String guestName;
    private String status; // "true", "false", "maybe"

    public Vote() {}

    public Vote(String guestName, String status) {
        this.guestName = guestName;
        this.status = status;
    }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
