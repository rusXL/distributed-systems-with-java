package org.openapitools.api;

import org.openapitools.model.*;
import org.openapitools.service.MeetingService;
import org.openapitools.service.MeetingService.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("${openapi.meetingSchedulerMinimal.base-path:}")
public class MeetingsApiController implements MeetingsApi {

    private final MeetingService svc;
    private final NativeWebRequest request;

    @Autowired
    public MeetingsApiController(NativeWebRequest request, MeetingService svc) {
        this.request = request;
        this.svc = svc;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

    // POST /meetings
    @Override
    public ResponseEntity<MeetingsPost201Response> meetingsPost(MeetingsPostRequest req) {
        Long id = svc.createMeeting(req.getTitle(), req.getDate(), req.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new MeetingsPost201Response().id(id).links(links("self", "/meetings/" + id)));
    }

    // GET /meetings
    @Override
    public ResponseEntity<MeetingsGet200Response> meetingsGet() {
        return ResponseEntity.ok(
                new MeetingsGet200Response().ids(svc.getAllMeetingIds()).links(links("self", "/meetings")));
    }

    // GET /meetings/{meetingId} - includes slots
    @Override
    public ResponseEntity<MeetingsMeetingIdGet200Response> meetingsMeetingIdGet(Long meetingId) {
        Meeting m = svc.getMeeting(meetingId);

        List<MeetingsMeetingIdGet200ResponseSlotsInner> slots = m.slots.stream()
                .map(s -> new MeetingsMeetingIdGet200ResponseSlotsInner().id(s.id).start(s.start).end(s.end))
                .collect(Collectors.toList());

        Map<String, Link> lnk = new HashMap<>();
        lnk.put("self", new Link("/meetings/" + meetingId));
        lnk.put("slots", new Link("/meetings/" + meetingId + "/slots"));
        if (!m.published)
            lnk.put("publish", new Link("/meetings/" + meetingId + "/publish"));
        if (m.published)
            lnk.put("votes", new Link("/meetings/" + meetingId + "/votes"));

        return ResponseEntity.ok(new MeetingsMeetingIdGet200Response()
                .id(m.id).title(m.title).date(m.date).description(m.description)
                .published(m.published).slots(slots).links(lnk));
    }

    // POST /meetings/{meetingId}/slots - returns MeetingsPost201Response (generator
    // quirk)
    @Override
    public ResponseEntity<MeetingsPost201Response> meetingsMeetingIdSlotsPost(
            Long meetingId, MeetingsMeetingIdSlotsPostRequest req) {
        Long slotId = svc.addSlot(meetingId, req.getStart(), req.getEnd());
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new MeetingsPost201Response().id(slotId).links(links("meeting", "/meetings/" + meetingId)));
    }

    // DELETE /meetings/{meetingId}/slots/{slotId}
    @Override
    public ResponseEntity<Void> meetingsMeetingIdSlotsSlotIdDelete(Long meetingId, Long slotId) {
        svc.deleteSlot(meetingId, slotId);
        return ResponseEntity.noContent().build();
    }

    // POST /meetings/{meetingId}/publish
    @Override
    public ResponseEntity<MeetingsMeetingIdPublishPost200Response> meetingsMeetingIdPublishPost(Long meetingId) {
        svc.publish(meetingId);
        return ResponseEntity.ok(new MeetingsMeetingIdPublishPost200Response()
                .links(links("votes", "/meetings/" + meetingId + "/votes")));
    }

    // POST /meetings/{meetingId}/votes - returns
    // MeetingsMeetingIdPublishPost200Response
    @Override
    public ResponseEntity<MeetingsMeetingIdPublishPost200Response> meetingsMeetingIdVotesPost(
            Long meetingId, MeetingsMeetingIdVotesPostRequest req) {
        List<VoteInput> votes = req.getVotes().stream()
                .map(v -> new VoteInput(v.getSlotId(), v.getStatus().getValue()))
                .collect(Collectors.toList());
        svc.submitVotes(meetingId, req.getGuestName(), votes);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new MeetingsMeetingIdPublishPost200Response()
                        .links(links("results", "/meetings/" + meetingId + "/votes")));
    }

    // GET /meetings/{meetingId}/votes
    @Override
    public ResponseEntity<MeetingsMeetingIdVotesGet200Response> meetingsMeetingIdVotesGet(Long meetingId) {
        Meeting m = svc.getMeeting(meetingId);

        List<MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> subs = m.slots.stream()
                .filter(s -> !s.votes.isEmpty())
                .map(s -> {
                    List<MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> voteList = s.votes.stream()
                            .map(v -> new MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner()
                                    .guestName(v.guestName).status(mapStatus(v.status)))
                            .collect(Collectors.toList());
                    return new MeetingsMeetingIdVotesGet200ResponseSubmissionsInner()
                            .slot(s.start + "-" + s.end).votes(voteList);
                }).collect(Collectors.toList());

        return ResponseEntity.ok(new MeetingsMeetingIdVotesGet200Response()
                .meetingTitle(m.title).submissions(subs)
                .links(links("meeting", "/meetings/" + meetingId)));
    }

    // Helpers
    private Map<String, Link> links(String rel, String href) {
        Map<String, Link> m = new HashMap<>();
        m.put(rel, new Link(href));
        return m;
    }

    private MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum mapStatus(String s) {
        switch (s) {
            case "true":
                return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.TRUE;
            case "false":
                return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.FALSE;
            default:
                return MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.MAYBE;
        }
    }
}
