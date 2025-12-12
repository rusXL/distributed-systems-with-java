package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdPollGet200ResponseSlotsInner
 */

@JsonTypeName("_meetings__meetingId__poll_get_200_response_slots_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T10:50:30.197851718+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdPollGet200ResponseSlotsInner {

  private Long id;

  private String start;

  private String end;

  public MeetingsMeetingIdPollGet200ResponseSlotsInner() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdPollGet200ResponseSlotsInner(Long id, String start, String end) {
    this.id = id;
    this.start = start;
    this.end = end;
  }

  public MeetingsMeetingIdPollGet200ResponseSlotsInner id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @NotNull 
  @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public MeetingsMeetingIdPollGet200ResponseSlotsInner start(String start) {
    this.start = start;
    return this;
  }

  /**
   * Get start
   * @return start
   */
  @NotNull 
  @Schema(name = "start", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("start")
  public String getStart() {
    return start;
  }

  public void setStart(String start) {
    this.start = start;
  }

  public MeetingsMeetingIdPollGet200ResponseSlotsInner end(String end) {
    this.end = end;
    return this;
  }

  /**
   * Get end
   * @return end
   */
  @NotNull 
  @Schema(name = "end", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("end")
  public String getEnd() {
    return end;
  }

  public void setEnd(String end) {
    this.end = end;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsMeetingIdPollGet200ResponseSlotsInner meetingsMeetingIdPollGet200ResponseSlotsInner = (MeetingsMeetingIdPollGet200ResponseSlotsInner) o;
    return Objects.equals(this.id, meetingsMeetingIdPollGet200ResponseSlotsInner.id) &&
        Objects.equals(this.start, meetingsMeetingIdPollGet200ResponseSlotsInner.start) &&
        Objects.equals(this.end, meetingsMeetingIdPollGet200ResponseSlotsInner.end);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, start, end);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdPollGet200ResponseSlotsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    start: ").append(toIndentedString(start)).append("\n");
    sb.append("    end: ").append(toIndentedString(end)).append("\n");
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

