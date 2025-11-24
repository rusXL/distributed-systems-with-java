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
 * MeetingsMeetingIdSlotsGet200ResponseSlotsInner
 */

@JsonTypeName("_meetings__meetingId__slots_get_200_response_slots_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:17:22.206991177+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdSlotsGet200ResponseSlotsInner {

  private Long id;

  private String start;

  private String end;

  public MeetingsMeetingIdSlotsGet200ResponseSlotsInner() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdSlotsGet200ResponseSlotsInner(Long id, String start, String end) {
    this.id = id;
    this.start = start;
    this.end = end;
  }

  public MeetingsMeetingIdSlotsGet200ResponseSlotsInner id(Long id) {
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

  public MeetingsMeetingIdSlotsGet200ResponseSlotsInner start(String start) {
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

  public MeetingsMeetingIdSlotsGet200ResponseSlotsInner end(String end) {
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
    MeetingsMeetingIdSlotsGet200ResponseSlotsInner meetingsMeetingIdSlotsGet200ResponseSlotsInner = (MeetingsMeetingIdSlotsGet200ResponseSlotsInner) o;
    return Objects.equals(this.id, meetingsMeetingIdSlotsGet200ResponseSlotsInner.id) &&
        Objects.equals(this.start, meetingsMeetingIdSlotsGet200ResponseSlotsInner.start) &&
        Objects.equals(this.end, meetingsMeetingIdSlotsGet200ResponseSlotsInner.end);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, start, end);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdSlotsGet200ResponseSlotsInner {\n");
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

