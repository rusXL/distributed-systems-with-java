package org.openapitools.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MeetingService {

  private final Map<Long, Meeting> meetings = new ConcurrentHashMap<>();
  private final AtomicLong meetingIdGen = new AtomicLong(1);
  private final AtomicLong slotIdGen = new AtomicLong(1);

  // === Meeting Operations ===

  public Long createMeeting(String title, LocalDate date, String description) {
    Long id = meetingIdGen.getAndIncrement();
    meetings.put(id, new Meeting(id, title, date, description));
    return id;
  }

  public List<Long> getAllMeetingIds() {
    return new ArrayList<>(meetings.keySet());
  }

  public Meeting getMeeting(Long id) {
    Meeting m = meetings.get(id);
    if (m == null)
      throw new NotFoundException("Meeting not found");
    return m;
  }

  // === Slot Operations ===

  public Long addSlot(Long meetingId, String start, String end) {
    Meeting m = getMeeting(meetingId);
    if (m.published)
      throw new ConflictException("Cannot add slot: meeting published");
    if (!isValidTime(start, end))
      throw new BadRequestException("Start must be before end");

    Slot newSlot = new Slot(null, start, end);
    for (Slot s : m.slots) {
      if (newSlot.overlaps(s))
        throw new ConflictException("Slot overlaps existing");
    }

    Long id = slotIdGen.getAndIncrement();
    newSlot.id = id;
    m.slots.add(newSlot);
    return id;
  }

  public void deleteSlot(Long meetingId, Long slotId) {
    Meeting m = getMeeting(meetingId);
    if (m.published)
      throw new ConflictException("Cannot delete: meeting published");
    boolean removed = m.slots.removeIf(s -> s.id.equals(slotId));
    if (!removed)
      throw new NotFoundException("Slot not found");
  }

  // === Publish & Vote ===

  public void publish(Long meetingId) {
    getMeeting(meetingId).published = true;
  }

  public void submitVotes(Long meetingId, String guestName, List<VoteInput> votes) {
    Meeting m = getMeeting(meetingId);
    if (!m.published)
      throw new ConflictException("Meeting not published");

    for (VoteInput v : votes) {
      Slot slot = m.slots.stream().filter(s -> s.id.equals(v.slotId)).findFirst()
          .orElseThrow(() -> new NotFoundException("Slot " + v.slotId + " not found"));
      slot.votes.add(new Vote(guestName, v.status));
    }
  }

  // === Helper ===

  private boolean isValidTime(String start, String end) {
    String[] s = start.split(":"), e = end.split(":");
    return Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]) < Integer.parseInt(e[0]) * 60 + Integer.parseInt(e[1]);
  }

  // === Inner Classes ===

  public static class Meeting {
    public Long id;
    public String title;
    public LocalDate date;
    public String description;
    public boolean published;
    public List<Slot> slots = new ArrayList<>();

    public Meeting(Long id, String title, LocalDate date, String description) {
      this.id = id;
      this.title = title;
      this.date = date;
      this.description = description;
    }
  }

  public static class Slot {
    public Long id;
    public String start, end;
    public List<Vote> votes = new ArrayList<>();

    public Slot(Long id, String start, String end) {
      this.id = id;
      this.start = start;
      this.end = end;
    }

    boolean overlaps(Slot o) {
      int ts = toMin(start), te = toMin(end), os = toMin(o.start), oe = toMin(o.end);
      return ts < oe && te > os;
    }

    int toMin(String t) {
      String[] p = t.split(":");
      return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
    }
  }

  public static class Vote {
    public String guestName, status;

    public Vote(String g, String s) {
      guestName = g;
      status = s;
    }
  }

  public static class VoteInput {
    public Long slotId;
    public String status;

    public VoteInput(Long s, String st) {
      slotId = s;
      status = st;
    }
  }

  // === Exceptions ===
  public static class NotFoundException extends RuntimeException {
    public NotFoundException(String m) {
      super(m);
    }
  }

  public static class ConflictException extends RuntimeException {
    public ConflictException(String m) {
      super(m);
    }
  }

  public static class BadRequestException extends RuntimeException {
    public BadRequestException(String m) {
      super(m);
    }
  }
}
