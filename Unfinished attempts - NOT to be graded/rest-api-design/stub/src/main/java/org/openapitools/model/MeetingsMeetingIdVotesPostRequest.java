package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.MeetingsMeetingIdVotesPostRequestVotesInner;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdVotesPostRequest
 */

@JsonTypeName("_meetings__meetingId__votes_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:17:22.206991177+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdVotesPostRequest {

  private String guestName;

  @Valid
  private List<@Valid MeetingsMeetingIdVotesPostRequestVotesInner> votes = new ArrayList<>();

  public MeetingsMeetingIdVotesPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdVotesPostRequest(String guestName, List<@Valid MeetingsMeetingIdVotesPostRequestVotesInner> votes) {
    this.guestName = guestName;
    this.votes = votes;
  }

  public MeetingsMeetingIdVotesPostRequest guestName(String guestName) {
    this.guestName = guestName;
    return this;
  }

  /**
   * Get guestName
   * @return guestName
   */
  @NotNull 
  @Schema(name = "guestName", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("guestName")
  public String getGuestName() {
    return guestName;
  }

  public void setGuestName(String guestName) {
    this.guestName = guestName;
  }

  public MeetingsMeetingIdVotesPostRequest votes(List<@Valid MeetingsMeetingIdVotesPostRequestVotesInner> votes) {
    this.votes = votes;
    return this;
  }

  public MeetingsMeetingIdVotesPostRequest addVotesItem(MeetingsMeetingIdVotesPostRequestVotesInner votesItem) {
    if (this.votes == null) {
      this.votes = new ArrayList<>();
    }
    this.votes.add(votesItem);
    return this;
  }

  /**
   * Get votes
   * @return votes
   */
  @NotNull @Valid @Size(min = 1) 
  @Schema(name = "votes", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("votes")
  public List<@Valid MeetingsMeetingIdVotesPostRequestVotesInner> getVotes() {
    return votes;
  }

  public void setVotes(List<@Valid MeetingsMeetingIdVotesPostRequestVotesInner> votes) {
    this.votes = votes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsMeetingIdVotesPostRequest meetingsMeetingIdVotesPostRequest = (MeetingsMeetingIdVotesPostRequest) o;
    return Objects.equals(this.guestName, meetingsMeetingIdVotesPostRequest.guestName) &&
        Objects.equals(this.votes, meetingsMeetingIdVotesPostRequest.votes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(guestName, votes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdVotesPostRequest {\n");
    sb.append("    guestName: ").append(toIndentedString(guestName)).append("\n");
    sb.append("    votes: ").append(toIndentedString(votes)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

