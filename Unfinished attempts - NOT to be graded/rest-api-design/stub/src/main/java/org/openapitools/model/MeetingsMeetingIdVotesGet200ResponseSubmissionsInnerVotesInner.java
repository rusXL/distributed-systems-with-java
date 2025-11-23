package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner
 */

@JsonTypeName("_meetings__meetingId__votes_get_200_response_submissions_inner_votes_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-23T22:24:29.700358694+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner {

  private String guestName;

  /**
   * Gets or Sets status
   */
  public enum StatusEnum {
    TRUE("true"),
    
    FALSE("false"),
    
    MAYBE("maybe");

    private final String value;

    StatusEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static StatusEnum fromValue(String value) {
      for (StatusEnum b : StatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private StatusEnum status;

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner(String guestName, StatusEnum status) {
    this.guestName = guestName;
    this.status = status;
  }

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner guestName(String guestName) {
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

  public MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner status(StatusEnum status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @NotNull 
  @Schema(name = "status", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public StatusEnum getStatus() {
    return status;
  }

  public void setStatus(StatusEnum status) {
    this.status = status;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner meetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner = (MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner) o;
    return Objects.equals(this.guestName, meetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.guestName) &&
        Objects.equals(this.status, meetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(guestName, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdVotesGet200ResponseSubmissionsInnerVotesInner {\n");
    sb.append("    guestName: ").append(toIndentedString(guestName)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

