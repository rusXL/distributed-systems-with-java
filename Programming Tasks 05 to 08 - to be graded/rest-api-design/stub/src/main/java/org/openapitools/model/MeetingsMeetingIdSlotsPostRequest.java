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
 * MeetingsMeetingIdSlotsPostRequest
 */

@JsonTypeName("_meetings__meetingId__slots_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:24:27.341844198+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdSlotsPostRequest {

  private String start;

  private String end;

  public MeetingsMeetingIdSlotsPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdSlotsPostRequest(String start, String end) {
    this.start = start;
    this.end = end;
  }

  public MeetingsMeetingIdSlotsPostRequest start(String start) {
    this.start = start;
    return this;
  }

  /**
   * Start time in 24-hour format HH:MM
   * @return start
   */
  @NotNull @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$") 
  @Schema(name = "start", description = "Start time in 24-hour format HH:MM", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("start")
  public String getStart() {
    return start;
  }

  public void setStart(String start) {
    this.start = start;
  }

  public MeetingsMeetingIdSlotsPostRequest end(String end) {
    this.end = end;
    return this;
  }

  /**
   * End time in 24-hour format HH:MM (must be after start)
   * @return end
   */
  @NotNull @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$") 
  @Schema(name = "end", description = "End time in 24-hour format HH:MM (must be after start)", requiredMode = Schema.RequiredMode.REQUIRED)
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
    MeetingsMeetingIdSlotsPostRequest meetingsMeetingIdSlotsPostRequest = (MeetingsMeetingIdSlotsPostRequest) o;
    return Objects.equals(this.start, meetingsMeetingIdSlotsPostRequest.start) &&
        Objects.equals(this.end, meetingsMeetingIdSlotsPostRequest.end);
  }

  @Override
  public int hashCode() {
    return Objects.hash(start, end);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdSlotsPostRequest {\n");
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

