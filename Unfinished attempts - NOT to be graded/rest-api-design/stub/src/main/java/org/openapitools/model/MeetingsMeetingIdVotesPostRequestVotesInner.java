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
 * MeetingsMeetingIdVotesPostRequestVotesInner
 */

@JsonTypeName("_meetings__meetingId__votes_post_request_votes_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-24T13:17:22.206991177+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdVotesPostRequestVotesInner {

  private Long slotId;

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

  public MeetingsMeetingIdVotesPostRequestVotesInner() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdVotesPostRequestVotesInner(Long slotId, StatusEnum status) {
    this.slotId = slotId;
    this.status = status;
  }

  public MeetingsMeetingIdVotesPostRequestVotesInner slotId(Long slotId) {
    this.slotId = slotId;
    return this;
  }

  /**
   * Get slotId
   * @return slotId
   */
  @NotNull 
  @Schema(name = "slotId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slotId")
  public Long getSlotId() {
    return slotId;
  }

  public void setSlotId(Long slotId) {
    this.slotId = slotId;
  }

  public MeetingsMeetingIdVotesPostRequestVotesInner status(StatusEnum status) {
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
    MeetingsMeetingIdVotesPostRequestVotesInner meetingsMeetingIdVotesPostRequestVotesInner = (MeetingsMeetingIdVotesPostRequestVotesInner) o;
    return Objects.equals(this.slotId, meetingsMeetingIdVotesPostRequestVotesInner.slotId) &&
        Objects.equals(this.status, meetingsMeetingIdVotesPostRequestVotesInner.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(slotId, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdVotesPostRequestVotesInner {\n");
    sb.append("    slotId: ").append(toIndentedString(slotId)).append("\n");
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

