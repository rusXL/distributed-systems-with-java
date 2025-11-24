package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdVotesGet200ResponseSubmissionsInner
 */

@JsonTypeName("_meetings__meetingId__votes_get_200_response_submissions_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:24:27.341844198+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdVotesGet200ResponseSubmissionsInner {

  private String slot;

  @Valid
  private List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> votes = new ArrayList<>();

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInner() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInner(String slot, List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> votes) {
    this.slot = slot;
    this.votes = votes;
  }

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInner slot(String slot) {
    this.slot = slot;
    return this;
  }

  /**
   * Get slot
   * @return slot
   */
  @NotNull 
  @Schema(name = "slot", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slot")
  public String getSlot() {
    return slot;
  }

  public void setSlot(String slot) {
    this.slot = slot;
  }

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInner votes(List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> votes) {
    this.votes = votes;
    return this;
  }

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInner addVotesItem(MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner votesItem) {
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
  @NotNull @Valid 
  @Schema(name = "votes", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("votes")
  public List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> getVotes() {
    return votes;
  }

  public void setVotes(List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner> votes) {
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
    MeetingsMeetingIdVotesGet200ResponseSubmissionsInner meetingsMeetingIdVotesGet200ResponseSubmissionsInner = (MeetingsMeetingIdVotesGet200ResponseSubmissionsInner) o;
    return Objects.equals(this.slot, meetingsMeetingIdVotesGet200ResponseSubmissionsInner.slot) &&
        Objects.equals(this.votes, meetingsMeetingIdVotesGet200ResponseSubmissionsInner.votes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(slot, votes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdVotesGet200ResponseSubmissionsInner {\n");
    sb.append("    slot: ").append(toIndentedString(slot)).append("\n");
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

