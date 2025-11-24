package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.MeetingsMeetingIdSlotsGet200ResponseSlotsInner;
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
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:24:27.341844198+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdSlotsGet200Response {

  @Valid
  private List<@Valid MeetingsMeetingIdSlotsGet200ResponseSlotsInner> slots = new ArrayList<>();

  public MeetingsMeetingIdSlotsGet200Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdSlotsGet200Response(List<@Valid MeetingsMeetingIdSlotsGet200ResponseSlotsInner> slots) {
    this.slots = slots;
  }

  public MeetingsMeetingIdSlotsGet200Response slots(List<@Valid MeetingsMeetingIdSlotsGet200ResponseSlotsInner> slots) {
    this.slots = slots;
    return this;
  }

  public MeetingsMeetingIdSlotsGet200Response addSlotsItem(MeetingsMeetingIdSlotsGet200ResponseSlotsInner slotsItem) {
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
  public List<@Valid MeetingsMeetingIdSlotsGet200ResponseSlotsInner> getSlots() {
    return slots;
  }

  public void setSlots(List<@Valid MeetingsMeetingIdSlotsGet200ResponseSlotsInner> slots) {
    this.slots = slots;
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
    return Objects.equals(this.slots, meetingsMeetingIdSlotsGet200Response.slots);
  }

  @Override
  public int hashCode() {
    return Objects.hash(slots);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdSlotsGet200Response {\n");
    sb.append("    slots: ").append(toIndentedString(slots)).append("\n");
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

