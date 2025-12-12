package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.model.Link;
import org.openapitools.model.MeetingsMeetingIdGet200ResponseSlotsInner;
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
 * MeetingsMeetingIdGet200Response
 */

@JsonTypeName("_meetings__meetingId__get_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T11:55:53.724742916+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsMeetingIdGet200Response {

  private Long id;

  private String title;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate date;

  private @Nullable String description;

  private Boolean published;

  @Valid
  private List<@Valid MeetingsMeetingIdGet200ResponseSlotsInner> slots = new ArrayList<>();

  @Valid
  private Map<String, Link> links = new HashMap<>();

  public MeetingsMeetingIdGet200Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsMeetingIdGet200Response(Long id, String title, LocalDate date, Boolean published, List<@Valid MeetingsMeetingIdGet200ResponseSlotsInner> slots, Map<String, Link> links) {
    this.id = id;
    this.title = title;
    this.date = date;
    this.published = published;
    this.slots = slots;
    this.links = links;
  }

  public MeetingsMeetingIdGet200Response id(Long id) {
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

  public MeetingsMeetingIdGet200Response title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   */
  @NotNull 
  @Schema(name = "title", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public MeetingsMeetingIdGet200Response date(LocalDate date) {
    this.date = date;
    return this;
  }

  /**
   * Get date
   * @return date
   */
  @NotNull @Valid 
  @Schema(name = "date", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("date")
  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public MeetingsMeetingIdGet200Response description(@Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  
  @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public @Nullable String getDescription() {
    return description;
  }

  public void setDescription(@Nullable String description) {
    this.description = description;
  }

  public MeetingsMeetingIdGet200Response published(Boolean published) {
    this.published = published;
    return this;
  }

  /**
   * Get published
   * @return published
   */
  @NotNull 
  @Schema(name = "published", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("published")
  public Boolean getPublished() {
    return published;
  }

  public void setPublished(Boolean published) {
    this.published = published;
  }

  public MeetingsMeetingIdGet200Response slots(List<@Valid MeetingsMeetingIdGet200ResponseSlotsInner> slots) {
    this.slots = slots;
    return this;
  }

  public MeetingsMeetingIdGet200Response addSlotsItem(MeetingsMeetingIdGet200ResponseSlotsInner slotsItem) {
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
  public List<@Valid MeetingsMeetingIdGet200ResponseSlotsInner> getSlots() {
    return slots;
  }

  public void setSlots(List<@Valid MeetingsMeetingIdGet200ResponseSlotsInner> slots) {
    this.slots = slots;
  }

  public MeetingsMeetingIdGet200Response links(Map<String, Link> links) {
    this.links = links;
    return this;
  }

  public MeetingsMeetingIdGet200Response putLinksItem(String key, Link linksItem) {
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
    MeetingsMeetingIdGet200Response meetingsMeetingIdGet200Response = (MeetingsMeetingIdGet200Response) o;
    return Objects.equals(this.id, meetingsMeetingIdGet200Response.id) &&
        Objects.equals(this.title, meetingsMeetingIdGet200Response.title) &&
        Objects.equals(this.date, meetingsMeetingIdGet200Response.date) &&
        Objects.equals(this.description, meetingsMeetingIdGet200Response.description) &&
        Objects.equals(this.published, meetingsMeetingIdGet200Response.published) &&
        Objects.equals(this.slots, meetingsMeetingIdGet200Response.slots) &&
        Objects.equals(this.links, meetingsMeetingIdGet200Response.links);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, date, description, published, slots, links);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsMeetingIdGet200Response {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    published: ").append(toIndentedString(published)).append("\n");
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

