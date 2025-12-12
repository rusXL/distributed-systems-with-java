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
import org.openapitools.model.MeetingsMeetingIdPollGet200ResponseSlotsInner;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdSlotsGet200Response
 */

@JsonTypeName("_meetings__meetingId__slots_get_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T10:50:30.197851718+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdSlotsGet200Response {

  @Valid
  private List<@Valid MeetingsMeetingIdPollGet200ResponseSlotsInner> slots = new ArrayList<>();

  @Valid
  private Map<String, Link> links = new HashMap<>();

  public MeetingsMeetingIdSlotsGet200Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdSlotsGet200Response(List<@Valid MeetingsMeetingIdPollGet200ResponseSlotsInner> slots, Map<String, Link> links) {
    this.slots = slots;
    this.links = links;
  }

  public MeetingsMeetingIdSlotsGet200Response slots(List<@Valid MeetingsMeetingIdPollGet200ResponseSlotsInner> slots) {
    this.slots = slots;
    return this;
  }

  public MeetingsMeetingIdSlotsGet200Response addSlotsItem(MeetingsMeetingIdPollGet200ResponseSlotsInner slotsItem) {
    if (this.slots == null) {
      this.slots = new ArrayList<>();
    }
    this.slots.add(slotsItem);
    return this;
  }

  /**
   * Get slots
   * @return slots
   */
  @NotNull @Valid 
  @Schema(name = "slots", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slots")
  public List<@Valid MeetingsMeetingIdPollGet200ResponseSlotsInner> getSlots() {
    return slots;
  }

  public void setSlots(List<@Valid MeetingsMeetingIdPollGet200ResponseSlotsInner> slots) {
    this.slots = slots;
  }

  public MeetingsMeetingIdSlotsGet200Response links(Map<String, Link> links) {
    this.links = links;
    return this;
  }

  public MeetingsMeetingIdSlotsGet200Response putLinksItem(String key, Link linksItem) {
    if (this.links == null) {
      this.links = new HashMap<>();
    }
    this.links.put(key, linksItem);
    return this;
  }

  /**
   * HATEOAS navigation links
   * @return links
   */
  @NotNull @Valid 
  @Schema(name = "_links", description = "HATEOAS navigation links", requiredMode = Schema.RequiredMode.REQUIRED)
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
    MeetingsMeetingIdSlotsGet200Response meetingsMeetingIdSlotsGet200Response = (MeetingsMeetingIdSlotsGet200Response) o;
    return Objects.equals(this.slots, meetingsMeetingIdSlotsGet200Response.slots) &&
        Objects.equals(this.links, meetingsMeetingIdSlotsGet200Response.links);
  }

  @Override
  public int hashCode() {
    return Objects.hash(slots, links);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdSlotsGet200Response {\n");
    sb.append("    slots: ").append(toIndentedString(slots)).append("\n");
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

