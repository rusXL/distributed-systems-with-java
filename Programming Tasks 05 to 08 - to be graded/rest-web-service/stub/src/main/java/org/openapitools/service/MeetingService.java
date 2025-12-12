package org.openapitools.service;

import org.openapitools.domain.Meeting;
import org.openapitools.domain.TimeSlot;
import org.openapitools.domain.Vote;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service for managing meetings, time slots, and votes.
 * Uses in-memory storage.
 */
@Service
public class MeetingService {

    private final Map<Long, Meeting> meetings = new ConcurrentHashMap<>();
    private final AtomicLong meetingIdGenerator = new AtomicLong(1);
    private final AtomicLong slotIdGenerator = new AtomicLong(1);

    public Long createMeeting(String title, LocalDate date, String description) {
        Long id = meetingIdGenerator.getAndIncrement();
        Meeting meeting = new Meeting(id, title, date, description);
        meetings.put(id, meeting);
        return id;
    }

    public List<Long> getAllMeetingIds() {
        return new ArrayList<>(meetings.keySet());
    }

    public Meeting getMeeting(Long meetingId) {
        Meeting meeting = meetings.get(meetingId);
        if (meeting == null) {
            throw new MeetingNotFoundException("Meeting not found");
        }
        return meeting;
    }

    public Long addSlot(Long meetingId, String start, String end) {
        Meeting meeting = getMeeting(meetingId);
        
        // Validate start < end
        if (!isStartBeforeEnd(start, end)) {
            throw new InvalidSlotException("Start time must be before end time");
        }

        TimeSlot newSlot = new TimeSlot(null, start, end);
        
        // Check for overlaps
        for (TimeSlot existing : meeting.getSlots()) {
            if (newSlot.overlaps(existing)) {
                throw new SlotOverlapException("Time slot overlaps with an existing slot");
            }
        }

        Long slotId = slotIdGenerator.getAndIncrement();
        newSlot.setId(slotId);
        meeting.addSlot(newSlot);
        return slotId;
    }

    public List<TimeSlot> getSlots(Long meetingId) {
        return getMeeting(meetingId).getSlots();
    }

    public void deleteSlot(Long meetingId, Long slotId) {
        Meeting meeting = getMeeting(meetingId);
        
        if (meeting.isPublished()) {
            throw new MeetingPublishedException("Cannot delete time slot: meeting already published");
        }

        TimeSlot slot = meeting.findSlotById(slotId);
        if (slot == null) {
            throw new SlotNotFoundException("Time slot not found");
        }

        meeting.removeSlot(slotId);
    }

    public void publishMeeting(Long meetingId) {
        Meeting meeting = getMeeting(meetingId);
        meeting.setPublished(true);
    }

    public void submitVotes(Long meetingId, String guestName, List<VoteRequest> votes) {
        Meeting meeting = getMeeting(meetingId);
        
        if (!meeting.isPublished()) {
            throw new MeetingNotPublishedException("Meeting is not published yet");
        }

        for (VoteRequest voteReq : votes) {
            TimeSlot slot = meeting.findSlotById(voteReq.getSlotId());
            if (slot == null) {
                throw new SlotNotFoundException("Slot with ID '" + voteReq.getSlotId() + "' not found");
            }
            slot.addVote(new Vote(guestName, voteReq.getStatus()));
        }
    }

    private boolean isStartBeforeEnd(String start, String end) {
        String[] startParts = start.split(":");
        String[] endParts = end.split(":");
        int startMinutes = Integer.parseInt(startParts[0]) * 60 + Integer.parseInt(startParts[1]);
        int endMinutes = Integer.parseInt(endParts[0]) * 60 + Integer.parseInt(endParts[1]);
        return startMinutes < endMinutes;
    }

    // Inner class for vote requests
    public static class VoteRequest {
        private Long slotId;
        private String status;

        public VoteRequest(Long slotId, String status) {
            this.slotId = slotId;
            this.status = status;
        }

        public Long getSlotId() { return slotId; }
        public String getStatus() { return status; }
    }

    // Custom exceptions
    public static class MeetingNotFoundException extends RuntimeException {
        public MeetingNotFoundException(String message) { super(message); }
    }

    public static class SlotNotFoundException extends RuntimeException {
        public SlotNotFoundException(String message) { super(message); }
    }

    public static class SlotOverlapException extends RuntimeException {
        public SlotOverlapException(String message) { super(message); }
    }

    public static class InvalidSlotException extends RuntimeException {
        public InvalidSlotException(String message) { super(message); }
    }

    public static class MeetingPublishedException extends RuntimeException {
        public MeetingPublishedException(String message) { super(message); }
    }

    public static class MeetingNotPublishedException extends RuntimeException {
        public MeetingNotPublishedException(String message) { super(message); }
    }
}
