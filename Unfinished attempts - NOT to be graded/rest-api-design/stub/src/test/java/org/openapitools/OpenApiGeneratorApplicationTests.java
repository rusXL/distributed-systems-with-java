package org.openapitools;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.openapitools.model.MeetingsGet200Response;
import org.openapitools.model.MeetingsMeetingIdGet200Response;
import org.openapitools.model.MeetingsMeetingIdSlotsGet200Response;
import org.openapitools.model.MeetingsMeetingIdSlotsPost201Response;
import org.openapitools.model.MeetingsMeetingIdSlotsPostRequest;
import org.openapitools.model.MeetingsMeetingIdVotesGet200Response;
import org.openapitools.model.MeetingsMeetingIdVotesGet200ResponseSubmissionsInner;
import org.openapitools.model.MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner;
import org.openapitools.model.MeetingsMeetingIdVotesPostRequest;
import org.openapitools.model.MeetingsMeetingIdVotesPostRequestVotesInner;
import org.openapitools.model.MeetingsPost201Response;
import org.openapitools.model.MeetingsPostRequest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OpenApiGeneratorApplicationTests {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Test
    void contextLoads() {
    }

    @Test
    void testMeetingLifecycle() {
        // 1. Create a new meeting
        MeetingsPostRequest createMeetingRequest = new MeetingsPostRequest();
        createMeetingRequest.setTitle("Test Meeting");
        createMeetingRequest.setDate(LocalDate.now().plusDays(1));
        createMeetingRequest.setDescription("A meeting for testing purposes.");

        ResponseEntity<MeetingsPost201Response> createResponse = testRestTemplate.postForEntity("/meetings",
                createMeetingRequest, MeetingsPost201Response.class);
        assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());
        assertNotNull(createResponse.getBody());
        Long meetingId = createResponse.getBody().getId();
        assertNotNull(meetingId);

        // 2. Get all meetings and check if our new meeting is there
        ResponseEntity<MeetingsGet200Response> allMeetingsResponse = testRestTemplate.getForEntity("/meetings",
                MeetingsGet200Response.class);
        assertEquals(HttpStatus.OK, allMeetingsResponse.getStatusCode());
        assertNotNull(allMeetingsResponse.getBody());
        assertTrue(allMeetingsResponse.getBody().getIds().contains(meetingId));

        // 3. Get meeting details
        ResponseEntity<MeetingsMeetingIdGet200Response> detailsResponse = testRestTemplate
                .getForEntity("/meetings/" + meetingId, MeetingsMeetingIdGet200Response.class);
        assertEquals(HttpStatus.OK, detailsResponse.getStatusCode());
        assertNotNull(detailsResponse.getBody());
        assertEquals(meetingId, detailsResponse.getBody().getId());
        assertEquals("Test Meeting", detailsResponse.getBody().getTitle());
        assertFalse(detailsResponse.getBody().getPublished());

        // 4. Add a time slot
        MeetingsMeetingIdSlotsPostRequest addSlotRequest = new MeetingsMeetingIdSlotsPostRequest();
        addSlotRequest.setStart("10:00");
        addSlotRequest.setEnd("11:00");

        ResponseEntity<MeetingsMeetingIdSlotsPost201Response> addSlotResponse = testRestTemplate.postForEntity(
                "/meetings/" + meetingId + "/slots", addSlotRequest, MeetingsMeetingIdSlotsPost201Response.class);
        assertEquals(HttpStatus.CREATED, addSlotResponse.getStatusCode());
        assertNotNull(addSlotResponse.getBody());
        Long slotId1 = addSlotResponse.getBody().getId();
        assertNotNull(slotId1);

        // 5. Get meeting slots to verify
        ResponseEntity<MeetingsMeetingIdSlotsGet200Response> slotsResponse = testRestTemplate
                .getForEntity("/meetings/" + meetingId + "/slots", MeetingsMeetingIdSlotsGet200Response.class);
        assertEquals(HttpStatus.OK, slotsResponse.getStatusCode());
        assertNotNull(slotsResponse.getBody());
        assertEquals(1, slotsResponse.getBody().getSlots().size());
        assertEquals(slotId1, slotsResponse.getBody().getSlots().get(0).getId());
        assertEquals("10:00", slotsResponse.getBody().getSlots().get(0).getStart());

        // 6. Delete the time slot
        ResponseEntity<Void> deleteResponse = testRestTemplate.exchange("/meetings/" + meetingId + "/slots/" + slotId1,
                HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());

        // 7. Get meeting slots again to verify deletion
        slotsResponse = testRestTemplate.getForEntity("/meetings/" + meetingId + "/slots",
                MeetingsMeetingIdSlotsGet200Response.class);
        assertEquals(HttpStatus.OK, slotsResponse.getStatusCode());
        assertNotNull(slotsResponse.getBody());
        assertTrue(slotsResponse.getBody().getSlots().isEmpty());

        // 8. Add two slots for voting
        addSlotRequest.setStart("14:00");
        addSlotRequest.setEnd("15:00");
        addSlotResponse = testRestTemplate.postForEntity("/meetings/" + meetingId + "/slots", addSlotRequest,
                MeetingsMeetingIdSlotsPost201Response.class);
        assertEquals(HttpStatus.CREATED, addSlotResponse.getStatusCode());
        Long slotId2 = addSlotResponse.getBody().getId();

        addSlotRequest.setStart("16:00");
        addSlotRequest.setEnd("17:00");
        addSlotResponse = testRestTemplate.postForEntity("/meetings/" + meetingId + "/slots", addSlotRequest,
                MeetingsMeetingIdSlotsPost201Response.class);
        assertEquals(HttpStatus.CREATED, addSlotResponse.getStatusCode());
        Long slotId3 = addSlotResponse.getBody().getId();

        // 9. Publish the meeting
        ResponseEntity<Void> publishResponse = testRestTemplate.postForEntity("/meetings/" + meetingId + "/publish",
                null, Void.class);
        assertEquals(HttpStatus.OK, publishResponse.getStatusCode());

        // 10. Verify meeting is published
        detailsResponse = testRestTemplate.getForEntity("/meetings/" + meetingId,
                MeetingsMeetingIdGet200Response.class);
        assertEquals(HttpStatus.OK, detailsResponse.getStatusCode());
        assertNotNull(detailsResponse.getBody());
        assertTrue(detailsResponse.getBody().getPublished());

        // 11. Post votes
        MeetingsMeetingIdVotesPostRequest votesRequest = new MeetingsMeetingIdVotesPostRequest();
        votesRequest.setGuestName("Test Voter");

        MeetingsMeetingIdVotesPostRequestVotesInner vote1 = new MeetingsMeetingIdVotesPostRequestVotesInner();
        vote1.setSlotId(slotId2);
        vote1.setStatus(MeetingsMeetingIdVotesPostRequestVotesInner.StatusEnum.TRUE);

        MeetingsMeetingIdVotesPostRequestVotesInner vote2 = new MeetingsMeetingIdVotesPostRequestVotesInner();
        vote2.setSlotId(slotId3);
        vote2.setStatus(MeetingsMeetingIdVotesPostRequestVotesInner.StatusEnum.FALSE);

        votesRequest.setVotes(List.of(vote1, vote2));

        ResponseEntity<Void> voteResponse = testRestTemplate.postForEntity("/meetings/" + meetingId + "/votes",
                votesRequest, Void.class);
        assertEquals(HttpStatus.CREATED, voteResponse.getStatusCode());

        // 12. Get votes to verify
        ResponseEntity<MeetingsMeetingIdVotesGet200Response> votesGetResponse = testRestTemplate
                .getForEntity("/meetings/" + meetingId + "/votes", MeetingsMeetingIdVotesGet200Response.class);
        assertEquals(HttpStatus.OK, votesGetResponse.getStatusCode());
        assertNotNull(votesGetResponse.getBody());
        assertEquals("Test Meeting", votesGetResponse.getBody().getMeetingTitle());

        List<MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions = votesGetResponse.getBody()
                .getSubmissions();
        assertNotNull(submissions);
        assertEquals(2, submissions.size());

        // Note: The order of submissions is not guaranteed by the API spec. We should
        // check both.
        MeetingsMeetingIdVotesGet200ResponseSubmissionsInner submission1 = submissions.stream()
                .filter(s -> s.getSlot().equals("14:00-15:00")).findFirst().orElse(null);
        assertNotNull(submission1);
        assertEquals(1, submission1.getVotes().size());
        assertEquals("Test Voter", submission1.getVotes().get(0).getGuestName());
        assertEquals(MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.TRUE,
                submission1.getVotes().get(0).getStatus());

        MeetingsMeetingIdVotesGet200ResponseSubmissionsInner submission2 = submissions.stream()
                .filter(s -> s.getSlot().equals("16:00-17:00")).findFirst().orElse(null);
        assertNotNull(submission2);
        assertEquals(1, submission2.getVotes().size());
        assertEquals("Test Voter", submission2.getVotes().get(0).getGuestName());
        assertEquals(MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.StatusEnum.FALSE,
                submission2.getVotes().get(0).getStatus());
    }
}