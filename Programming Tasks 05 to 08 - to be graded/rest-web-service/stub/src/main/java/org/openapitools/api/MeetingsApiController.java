package org.openapitools.api;

import org.openapitools.domain.Meeting;
import org.openapitools.domain.TimeSlot;
import org.openapitools.domain.Vote;
import org.openapitools.model.*;
import org.openapitools.service.MeetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;

import javax.annotation.Generated;
import java.util.*;
import java.util.stream.Collectors;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen")
@Controller
@RequestMapping("${openapi.meetingSchedulerMinimal.base-path:}")
public class MeetingsApiController implements MeetingsApi {

    private final NativeWebRequest request;
    private final MeetingService meetingService;

    @Autowired
    public MeetingsApiController(NativeWebRequest request, MeetingService meetingService) {
        this.request = request;
        this.meetingService = meetingService;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

    // POST /meetings - Create a new meeting
    @Override
    public ResponseEntity<MeetingsPost201Response> meetingsPost(MeetingsPostRequest req) {
        Long id = meetingService.createMeeting(req.getTitle(), req.getDate(), req.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new MeetingsPost201Response().id(id));
    }

    // GET /meetings - List all meeting IDs
    @Override
    public ResponseEntity<MeetingsGet200Response> meetingsGet() {
        List<Long> ids = meetingService.getAllMeetingIds();
        return ResponseEntity.ok(new MeetingsGet200Response().ids(ids));
    }

    // GET /meetings/{meetingId} - Get meeting details with HATEOAS links
    @Override
    public ResponseEntity<MeetingsMeetingIdGet200Response> meetingsMeetingIdGet(Long meetingId) {
        Meeting meeting = meetingService.getMeeting(meetingId);
        
        MeetingsMeetingIdGet200Response response = new MeetingsMeetingIdGet200Response()
                .id(meeting.getId())
                .title(meeting.getTitle())
                .date(meeting.getDate())
                .description(meeting.getDescription())
                .published(meeting.isPublished())
                .links(buildMeetingLinks(meetingId));
        
        return ResponseEntity.ok(response);
    }

    // GET /meetings/{meetingId}/poll - Get shareable poll
    @Override
    public ResponseEntity<MeetingsMeetingIdPollGet200Response> meetingsMeetingIdPollGet(Long meetingId) {
        Meeting meeting = meetingService.getMeeting(meetingId);
        
        if (!meeting.isPublished()) {
            throw new MeetingService.MeetingNotPublishedException("Meeting is not published yet. Cannot access poll.");
        }

        List<MeetingsMeetingIdPollGet200ResponseSlotsInner> slots = meeting.getSlots().stream()
                .map(s -> new MeetingsMeetingIdPollGet200ResponseSlotsInner()
                        .id(s.getId())
                        .start(s.getStart())
                        .end(s.getEnd()))
                .collect(Collectors.toList());

        Map<String, Link> links = new HashMap<>();
        links.put("self", new Link("/meetings/" + meetingId + "/poll"));
        links.put("vote", new Link("/meetings/" + meetingId + "/votes"));

        MeetingsMeetingIdPollGet200Response response = new MeetingsMeetingIdPollGet200Response()
                .id(meeting.getId())
                .title(meeting.getTitle())
                .date(meeting.getDate())
                .description(meeting.getDescription())
                .slots(slots)
                .links(links);

        return ResponseEntity.ok(response);
    }

    // POST /meetings/{meetingId}/slots - Add time slot
    @Override
    public ResponseEntity<MeetingsMeetingIdSlotsPost201Response> meetingsMeetingIdSlotsPost(
            Long meetingId, MeetingsMeetingIdSlotsPostRequest req) {
        Long slotId = meetingService.addSlot(meetingId, req.getStart(), req.getEnd());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new MeetingsMeetingIdSlotsPost201Response().id(slotId));
    }

    // GET /meetings/{meetingId}/slots - List slots with HATEOAS links
    @Override
    public ResponseEntity<MeetingsMeetingIdSlotsGet200Response> meetingsMeetingIdSlotsGet(Long meetingId) {
        List<TimeSlot> slots = meetingService.getSlots(meetingId);
        
        List<MeetingsMeetingIdPollGet200ResponseSlotsInner> slotDtos = slots.stream()
                .map(s -> new MeetingsMeetingIdPollGet200ResponseSlotsInner()
                        .id(s.getId())
                        .start(s.getStart())
                        .end(s.getEnd()))
                .collect(Collectors.toList());

        Map<String, Link> links = new HashMap<>();
        links.put("self", new Link("/meetings/" + meetingId + "/slots"));
        links.put("meeting", new Link("/meetings/" + meetingId));

        return ResponseEntity.ok(new MeetingsMeetingIdSlotsGet200Response()
                .slots(slotDtos)
                .links(links));
    }

    // DELETE /meetings/{meetingId}/slots/{slotId} - Remove slot
    @Override
    public ResponseEntity<Void> meetingsMeetingIdSlotsSlotIdDelete(Long meetingId, Long slotId) {
        meetingService.deleteSlot(meetingId, slotId);
        return ResponseEntity.noContent().build();
    }

    // POST /meetings/{meetingId}/publish - Publish meeting
    @Override
    public ResponseEntity<Void> meetingsMeetingIdPublishPost(Long meetingId) {
        meetingService.publishMeeting(meetingId);
        return ResponseEntity.ok().build();
    }

    // POST /meetings/{meetingId}/votes - Submit votes
    @Override
    public ResponseEntity<Void> meetingsMeetingIdVotesPost(
            Long meetingId, MeetingsMeetingIdVotesPostRequest req) {
        
        List<MeetingService.VoteRequest> votes = req.getVotes().stream()
                .map(v -> new MeetingService.VoteRequest(v.getSlotId(), v.getStatus().getValue()))
                .collect(Collectors.toList());
        
        meetingService.submitVotes(meetingId, req.getGuestName(), votes);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // GET /meetings/{meetingId}/votes - Export votes
    @Override
    public ResponseEntity<MeetingsMeetingIdVotesGet200Response> meetingsMeetingIdVotesGet(Long meetingId) {
        Meeting meeting = meetingService.getMeeting(meetingId);

        List<MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions = meeting.getSlots().stream()
                .map(slot -> {
                    List<MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> voteList = 
                            slot.getVotes().stream()
                                .map(v -> new MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner()
                                        .guestName(v.getGuestName())
                                        .status(mapStatus(v.getStatus())))
                                .collect(Collectors.toList());
                    
                    return new MeetingsMeetingIdVotesGet200ResponseSubmissionsInner()
                            .slot(slot.getStart() + "-" + slot.getEnd())
                            .votes(voteList);
                })
                .filter(sub -> !sub.getVotes().isEmpty())
                .collect(Collectors.toList());

        return ResponseEntity.ok(new MeetingsMeetingIdVotesGet200Response()
                .meetingTitle(meeting.getTitle())
                .submissions(submissions));
    }

    // Helper: Build HATEOAS links for meeting detail
    private Map<String, Link> buildMeetingLinks(Long meetingId) {
        Map<String, Link> links = new HashMap<>();
        links.put("self", new Link("/meetings/" + meetingId));
        links.put("slots", new Link("/meetings/" + meetingId + "/slots"));
        links.put("publish", new Link("/meetings/" + meetingId + "/publish"));
        links.put("votes", new Link("/meetings/" + meetingId + "/votes"));
        links.put("poll", new Link("/meetings/" + meetingId + "/poll"));
        return links;
    }

    // Helper: Map status string to enum
    private MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum mapStatus(String status) {
        switch (status) {
            case "true": return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.TRUE;
            case "false": return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.FALSE;
            case "maybe": return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.MAYBE;
            default: return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.MAYBE;
        }
    }
}
