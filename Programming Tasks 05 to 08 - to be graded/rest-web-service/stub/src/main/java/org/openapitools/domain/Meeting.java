package org.openapitools.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Domain entity representing a meeting poll.
 */
public class Meeting {
    private Long id;
    private String title;
    private LocalDate date;
    private String description;
    private boolean published;
    private List<TimeSlot> slots;

    public Meeting() {
        this.slots = new ArrayList<>();
        this.published = false;
    }

    public Meeting(Long id, String title, LocalDate date, String description) {
        this();
        this.id = id;
        this.title = title;
        this.date = date;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }

    public List<TimeSlot> getSlots() { return slots; }
    public void setSlots(List<TimeSlot> slots) { this.slots = slots; }

    public void addSlot(TimeSlot slot) { this.slots.add(slot); }

    public TimeSlot findSlotById(Long slotId) {
        return slots.stream()
                .filter(s -> s.getId().equals(slotId))
                .findFirst()
                .orElse(null);
    }

    public boolean removeSlot(Long slotId) {
        return slots.removeIf(s -> s.getId().equals(slotId));
    }
}
