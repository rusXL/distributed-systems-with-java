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
                assertTrue(detailsResponse.getBody().getLinks().containsKey("votes"));
                assertTrue(detailsResponse.getBody().getLinks().containsKey("poll"));

                // 4. Add a time slot
                MeetingsMeetingIdSlotsPostRequest addSlotRequest = new MeetingsMeetingIdSlotsPostRequest();
                addSlotRequest.setStart("10:00");
                addSlotRequest.setEnd("11:00");

                ResponseEntity<MeetingsMeetingIdSlotsPost201Response> addSlotResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", addSlotRequest,
                                MeetingsMeetingIdSlotsPost201Response.class);
                assertEquals(HttpStatus.CREATED, addSlotResponse.getStatusCode());
                assertNotNull(addSlotResponse.getBody());
                Long slotId1 = addSlotResponse.getBody().getId();
                assertNotNull(slotId1);

                // 5. Get meeting slots and verify HATEOAS links
                ResponseEntity<MeetingsMeetingIdSlotsGet200Response> slotsResponse = testRestTemplate
                                .getForEntity("/meetings/" + meetingId + "/slots",
                                                MeetingsMeetingIdSlotsGet200Response.class);
                assertEquals(HttpStatus.OK, slotsResponse.getStatusCode());
                assertNotNull(slotsResponse.getBody());
                assertEquals(1, slotsResponse.getBody().getSlots().size());

                // Verify slots HATEOAS links
                assertTrue(slotsResponse.getBody().getLinks().containsKey("self"));
                assertTrue(slotsResponse.getBody().getLinks().containsKey("meeting"));

                // 6. Delete the time slot
                ResponseEntity<Void> deleteResponse = testRestTemplate.exchange(
                                "/meetings/" + meetingId + "/slots/" + slotId1,
                                HttpMethod.DELETE, null, Void.class);
                assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());

                // 7. Add two slots for voting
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

                // 8. Publish the meeting
                ResponseEntity<Void> publishResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/publish",
                                null, Void.class);
                assertEquals(HttpStatus.OK, publishResponse.getStatusCode());

                // 9. Verify meeting is published
                detailsResponse = testRestTemplate.getForEntity("/meetings/" + meetingId,
                                MeetingsMeetingIdGet200Response.class);
                assertTrue(detailsResponse.getBody().getPublished());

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

                ResponseEntity<Void> voteResponse = testRestTemplate.postForEntity("/meetings/" + meetingId + "/votes",
                                votesRequest, Void.class);
                assertEquals(HttpStatus.CREATED, voteResponse.getStatusCode());

                // 11. Get votes to verify
                ResponseEntity<MeetingsMeetingIdVotesGet200Response> votesGetResponse = testRestTemplate
                                .getForEntity("/meetings/" + meetingId + "/votes",
                                                MeetingsMeetingIdVotesGet200Response.class);
                assertEquals(HttpStatus.OK, votesGetResponse.getStatusCode());
                assertNotNull(votesGetResponse.getBody());
                assertEquals("Test Meeting", votesGetResponse.getBody().getMeetingTitle());
                assertEquals(2, votesGetResponse.getBody().getSubmissions().size());
        }

        @Test
        void testShareablePollEndpoint() {
                // Create a meeting
                MeetingsPostRequest createRequest = new MeetingsPostRequest();
                createRequest.setTitle("Poll Test Meeting");
                createRequest.setDate(LocalDate.now().plusDays(7));

                ResponseEntity<MeetingsPost201Response> createResponse = testRestTemplate.postForEntity("/meetings",
                                createRequest, MeetingsPost201Response.class);
                Long meetingId = createResponse.getBody().getId();

                // Add slots
                MeetingsMeetingIdSlotsPostRequest slotRequest = new MeetingsMeetingIdSlotsPostRequest();
                slotRequest.setStart("09:00");
                slotRequest.setEnd("10:00");
                testRestTemplate.postForEntity("/meetings/" + meetingId + "/slots", slotRequest,
                                MeetingsMeetingIdSlotsPost201Response.class);

                slotRequest.setStart("11:00");
                slotRequest.setEnd("12:00");
                testRestTemplate.postForEntity("/meetings/" + meetingId + "/slots", slotRequest,
                                MeetingsMeetingIdSlotsPost201Response.class);

                // Try to access poll before publishing - should fail
                ResponseEntity<ErrorResponse> pollBeforePublish = testRestTemplate
                                .getForEntity("/meetings/" + meetingId + "/poll", ErrorResponse.class);
                assertEquals(HttpStatus.CONFLICT, pollBeforePublish.getStatusCode());

                // Publish the meeting
                testRestTemplate.postForEntity("/meetings/" + meetingId + "/publish", null, Void.class);

                // Access the shareable poll - should succeed
                ResponseEntity<MeetingsMeetingIdPollGet200Response> pollResponse = testRestTemplate
                                .getForEntity("/meetings/" + meetingId + "/poll",
                                                MeetingsMeetingIdPollGet200Response.class);
                assertEquals(HttpStatus.OK, pollResponse.getStatusCode());
                assertNotNull(pollResponse.getBody());

                // Verify poll content
                assertEquals("Poll Test Meeting", pollResponse.getBody().getTitle());
                assertEquals(2, pollResponse.getBody().getSlots().size());

                // Verify HATEOAS links on poll
                assertNotNull(pollResponse.getBody().getLinks());
                assertTrue(pollResponse.getBody().getLinks().containsKey("self"));
                assertTrue(pollResponse.getBody().getLinks().containsKey("vote"));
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
                                MeetingsMeetingIdSlotsPost201Response.class);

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
                ResponseEntity<MeetingsMeetingIdSlotsPost201Response> slotResponse = testRestTemplate.postForEntity(
                                "/meetings/" + meetingId + "/slots", slotRequest,
                                MeetingsMeetingIdSlotsPost201Response.class);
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