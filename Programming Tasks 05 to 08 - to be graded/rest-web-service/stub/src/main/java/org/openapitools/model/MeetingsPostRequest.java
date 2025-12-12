package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsPostRequest
 */

@JsonTypeName("_meetings_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T10:50:30.197851718+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsPostRequest {

  private String title;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate date;

  private @Nullable String description;

  public MeetingsPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsPostRequest(String title, LocalDate date) {
    this.title = title;
    this.date = date;
  }

  public MeetingsPostRequest title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Meeting title
   * @return title
   */
  @NotNull 
  @Schema(name = "title", description = "Meeting title", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public MeetingsPostRequest date(LocalDate date) {
    this.date = date;
    return this;
  }

  /**
   * Meeting date
   * @return date
   */
  @NotNull @Valid 
  @Schema(name = "date", description = "Meeting date", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("date")
  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public MeetingsPostRequest description(@Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Optional description
   * @return description
   */
  
  @Schema(name = "description", description = "Optional description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public @Nullable String getDescription() {
    return description;
  }

  public void setDescription(@Nullable String description) {
    this.description = description;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingsPostRequest meetingsPostRequest = (MeetingsPostRequest) o;
    return Objects.equals(this.title, meetingsPostRequest.title) &&
        Objects.equals(this.date, meetingsPostRequest.date) &&
        Objects.equals(this.description, meetingsPostRequest.description);
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, date, description);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsPostRequest {\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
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

