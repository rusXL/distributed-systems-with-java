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
 * MeetingsPost201Response
 */

@JsonTypeName("_meetings_post_201_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-23T22:24:29.700358694+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsPost201Response {

  private Long id;

  public MeetingsPost201Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsPost201Response(Long id) {
    this.id = id;
  }

  public MeetingsPost201Response id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * ID of the created meeting
   * @return id
   */
  @NotNull 
  @Schema(name = "id", description = "ID of the created meeting", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsPost201Response meetingsPost201Response = (MeetingsPost201Response) o;
    return Objects.equals(this.id, meetingsPost201Response.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsPost201Response {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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

