package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.model.Link;
import org.openapitools.model.MeetingsMeetingIdVotesGet200ResponseSubmissionsInner;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdVotesGet200Response
 */

@JsonTypeName("_meetings__meetingId__votes_get_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T11:55:53.724742916+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdVotesGet200Response {

  private String meetingTitle;

  @Valid
  private List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions = new ArrayList<>();

  @Valid
  private Map<String, Link> links = new HashMap<>();

  public MeetingsMeetingIdVotesGet200Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdVotesGet200Response(String meetingTitle, List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions, Map<String, Link> links) {
    this.meetingTitle = meetingTitle;
    this.submissions = submissions;
    this.links = links;
  }

  public MeetingsMeetingIdVotesGet200Response meetingTitle(String meetingTitle) {
    this.meetingTitle = meetingTitle;
    return this;
  }

  /**
   * Get meetingTitle
   * @return meetingTitle
   */
  @NotNull 
  @Schema(name = "meetingTitle", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("meetingTitle")
  public String getMeetingTitle() {
    return meetingTitle;
  }

  public void setMeetingTitle(String meetingTitle) {
    this.meetingTitle = meetingTitle;
  }

  public MeetingsMeetingIdVotesGet200Response submissions(List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions) {
    this.submissions = submissions;
    return this;
  }

  public MeetingsMeetingIdVotesGet200Response addSubmissionsItem(MeetingsMeetingIdVotesGet200ResponseSubmissionsInner submissionsItem) {
    if (this.submissions == null) {
      this.submissions = new ArrayList<>();
    }
    this.submissions.add(submissionsItem);
    return this;
  }

  /**
   * Get submissions
   * @return submissions
   */
  @NotNull @Valid 
  @Schema(name = "submissions", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("submissions")
  public List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> getSubmissions() {
    return submissions;
  }

  public void setSubmissions(List<@Valid MeetingsMeetingIdVotesGet200ResponseSubmissionsInner> submissions) {
    this.submissions = submissions;
  }

  public MeetingsMeetingIdVotesGet200Response links(Map<String, Link> links) {
    this.links = links;
    return this;
  }

  public MeetingsMeetingIdVotesGet200Response putLinksItem(String key, Link linksItem) {
    if (this.links == null) {
      this.links = new HashMap<>();
    }
    this.links.put(key, linksItem);
    return this;
  }

  /**
   * Get links
   * @return links
   */
  @NotNull @Valid 
  @Schema(name = "_links", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("_links")
  public Map<String, Link> getLinks() {
    return links;
  }

  public void setLinks(Map<String, Link> links) {
    this.links = links;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsMeetingIdVotesGet200Response meetingsMeetingIdVotesGet200Response = (MeetingsMeetingIdVotesGet200Response) o;
    return Objects.equals(this.meetingTitle, meetingsMeetingIdVotesGet200Response.meetingTitle) &&
        Objects.equals(this.submissions, meetingsMeetingIdVotesGet200Response.submissions) &&
        Objects.equals(this.links, meetingsMeetingIdVotesGet200Response.links);
  }

  @Override
  public int hashCode() {
    return Objects.hash(meetingTitle, submissions, links);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdVotesGet200Response {\n");
    sb.append("    meetingTitle: ").append(toIndentedString(meetingTitle)).append("\n");
    sb.append("    submissions: ").append(toIndentedString(submissions)).append("\n");
    sb.append("    links: ").append(toIndentedString(links)).append("\n");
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

