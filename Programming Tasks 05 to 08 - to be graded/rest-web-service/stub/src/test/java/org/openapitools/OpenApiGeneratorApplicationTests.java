package org.openapitools;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.openapitools.model.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OpenApiGeneratorApplicationTests {

        @Autowired
        private TestRestTemplate testRestTemplate;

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

                // 2. Get all meetings
                ResponseEntity<MeetingsGet200Response> allMeetingsResponse = testRestTemplate.getForEntity("/meetings",
                                MeetingsGet200Response.class);
                assertEquals(HttpStatus.OK, allMeetingsResponse.getStatusCode());
                assertNotNull(allMeetingsResponse.getBody());
                assertTrue(allMeetingsResponse.getBody().getIds().contains(meetingId));

                // 3. Get meeting details and verify HATEOAS links
                ResponseEntity<MeetingsMeetingIdGet200Response> detailsResponse = testRestTemplate
                                .getForEntity("/meetings/" + meetingId, MeetingsMeetingIdGet200Response.class);
                assertEquals(HttpStatus.OK, detailsResponse.getStatusCode());
                assertNotNull(detailsResponse.getBody());
                assertEquals(meetingId, detailsResponse.getBody().getId());
                assertEquals("Test Meeting", detailsResponse.getBody().getTitle());
                assertFalse(detailsResponse.getBody().getPublished());

                // Verify HATEOAS links
                assertNotNull(detailsResponse.getBody().getLinks());
                assertTrue(detailsResponse.getBody().getLinks().containsKey("self"));
                assertTrue(detailsResponse.getBody().getLinks().containsKey("slots"));
                assertTrue(detailsResponse.getBody().getLinks().containsKey("publish"));
                assertFalse(detailsResponse.getBody().getLinks().containsKey("votes")); // Not published yet

                // 4. Add a time slot
                MeetingsMeetingIdSlotsPostRequest addSlotRequest = new MeetingsMeetingIdSlotsPostRequest();
                addSlotRequest.setStart("10:00");
                addSlotRequest.setEnd("11:00");

                ResponseEntity<MeetingsPost201Response> addSlotResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", addSlotRequest,
                                MeetingsPost201Response.class);
                assertEquals(HttpStatus.CREATED, addSlotResponse.getStatusCode());
                assertNotNull(addSlotResponse.getBody());
                Long slotId1 = addSlotResponse.getBody().getId();
                assertNotNull(slotId1);

                // 5. Get meeting details to verify slots
                detailsResponse = testRestTemplate.getForEntity("/meetings/" + meetingId,
                                MeetingsMeetingIdGet200Response.class);
                assertEquals(HttpStatus.OK, detailsResponse.getStatusCode());
                assertEquals(1, detailsResponse.getBody().getSlots().size());

                // 6. Delete the time slot
                ResponseEntity<Void> deleteResponse = testRestTemplate.exchange(
                                "/meetings/" + meetingId + "/slots/" + slotId1,
                                HttpMethod.DELETE, null, Void.class);
                assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());

                // 7. Add two slots for voting
                addSlotRequest.setStart("14:00");
                addSlotRequest.setEnd("15:00");
                ResponseEntity<MeetingsPost201Response> slot2Res = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", addSlotRequest,
                                MeetingsPost201Response.class);
                assertEquals(HttpStatus.CREATED, slot2Res.getStatusCode());
                Long slotId2 = slot2Res.getBody().getId();

                addSlotRequest.setStart("16:00");
                addSlotRequest.setEnd("17:00");
                ResponseEntity<MeetingsPost201Response> slot3Res = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", addSlotRequest,
                                MeetingsPost201Response.class);
                assertEquals(HttpStatus.CREATED, slot3Res.getStatusCode());
                Long slotId3 = slot3Res.getBody().getId();

                // 8. Publish the meeting
                ResponseEntity<MeetingsMeetingIdPublishPost200Response> publishResponse = testRestTemplate
                                .postForEntity(
                                                "/meetings/" + meetingId + "/publish",
                                                null, MeetingsMeetingIdPublishPost200Response.class);
                assertEquals(HttpStatus.OK, publishResponse.getStatusCode());
                assertTrue(publishResponse.getBody().getLinks().containsKey("votes"));

                // 9. Verify meeting is published
                detailsResponse = testRestTemplate.getForEntity("/meetings/" + meetingId,
                                MeetingsMeetingIdGet200Response.class);
                assertTrue(detailsResponse.getBody().getPublished());
                assertTrue(detailsResponse.getBody().getLinks().containsKey("votes"));
                assertFalse(detailsResponse.getBody().getLinks().containsKey("publish")); // Publish link gone

                // 10. Post votes
                MeetingsMeetingIdVotesPostRequest votesRequest = new MeetingsMeetingIdVotesPostRequest();
                votesRequest.setGuestName("Test Voter");

                MeetingsMeetingIdVotesPostRequestVotesInner vote1 = new MeetingsMeetingIdVotesPostRequestVotesInner();
                vote1.setSlotId(slotId2);
                vote1.setStatus(MeetingsMeetingIdVotesPostRequestVotesInner.StatusEnum.TRUE);

                MeetingsMeetingIdVotesPostRequestVotesInner vote2 = new MeetingsMeetingIdVotesPostRequestVotesInner();
                vote2.setSlotId(slotId3);
                vote2.setStatus(MeetingsMeetingIdVotesPostRequestVotesInner.StatusEnum.FALSE);

                votesRequest.setVotes(List.of(vote1, vote2));

                ResponseEntity<MeetingsMeetingIdPublishPost200Response> voteResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/votes",
                                votesRequest, MeetingsMeetingIdPublishPost200Response.class);
                assertEquals(HttpStatus.CREATED, voteResponse.getStatusCode());
                assertTrue(voteResponse.getBody().getLinks().containsKey("results"));

                // 11. Get votes to verify
                ResponseEntity<MeetingsMeetingIdVotesGet200Response> votesGetResponse = testRestTemplate
                                .getForEntity("/meetings/" + meetingId + "/votes",
                                                MeetingsMeetingIdVotesGet200Response.class);
                assertEquals(HttpStatus.OK, votesGetResponse.getStatusCode());
                assertEquals("Test Meeting", votesGetResponse.getBody().getMeetingTitle());
                assertEquals(2, votesGetResponse.getBody().getSubmissions().size()); // 2 slots have votes
        }

        @Test
        void testSlotOverlapValidation() {
                // Create a meeting
                MeetingsPostRequest createRequest = new MeetingsPostRequest();
                createRequest.setTitle("Overlap Test");
                createRequest.setDate(LocalDate.now());

                ResponseEntity<MeetingsPost201Response> createResponse = testRestTemplate.postForEntity("/meetings",
                                createRequest, MeetingsPost201Response.class);
                Long meetingId = createResponse.getBody().getId();

                // Add a slot
                MeetingsMeetingIdSlotsPostRequest slotRequest = new MeetingsMeetingIdSlotsPostRequest();
                slotRequest.setStart("10:00");
                slotRequest.setEnd("12:00");
                testRestTemplate.postForEntity("/meetings/" + meetingId + "/slots", slotRequest,
                                MeetingsPost201Response.class);

                // Try to add overlapping slot - should fail
                slotRequest.setStart("11:00");
                slotRequest.setEnd("13:00");
                ResponseEntity<ErrorResponse> overlapResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", slotRequest, ErrorResponse.class);
                assertEquals(HttpStatus.CONFLICT, overlapResponse.getStatusCode());
        }

        @Test
        void testCannotDeleteSlotAfterPublish() {
                // Create and setup meeting
                MeetingsPostRequest createRequest = new MeetingsPostRequest();
                createRequest.setTitle("Delete Test");
                createRequest.setDate(LocalDate.now());

                ResponseEntity<MeetingsPost201Response> createResponse = testRestTemplate.postForEntity("/meetings",
                                createRequest, MeetingsPost201Response.class);
                Long meetingId = createResponse.getBody().getId();

                // Add a slot
                MeetingsMeetingIdSlotsPostRequest slotRequest = new MeetingsMeetingIdSlotsPostRequest();
                slotRequest.setStart("10:00");
                slotRequest.setEnd("11:00");
                ResponseEntity<MeetingsPost201Response> slotResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", slotRequest,
                                MeetingsPost201Response.class);
                Long slotId = slotResponse.getBody().getId();

                // Publish
                testRestTemplate.postForEntity("/meetings/" + meetingId + "/publish", null, Void.class);

                // Try to delete slot - should fail
                ResponseEntity<ErrorResponse> deleteResponse = testRestTemplate.exchange(
                                "/meetings/" + meetingId + "/slots/" + slotId, HttpMethod.DELETE, null,
                                ErrorResponse.class);
                assertEquals(HttpStatus.CONFLICT, deleteResponse.getStatusCode());
        }

        @Test
        void testMeetingNotFound() {
                ResponseEntity<ErrorResponse> response = testRestTemplate.getForEntity("/meetings/99999",
                                ErrorResponse.class);
                assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        }
}