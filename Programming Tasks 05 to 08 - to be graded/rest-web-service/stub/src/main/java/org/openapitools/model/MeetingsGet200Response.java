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
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingsGet200Response
 */

@JsonTypeName("_meetings_get_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-12T11:55:53.724742916+01:00[Europe/Berlin]", comments = "Generator version: 7.17.0")
public class MeetingsGet200Response {

  @Valid
  private List<Long> ids = new ArrayList<>();

  @Valid
  private Map<String, Link> links = new HashMap<>();

  public MeetingsGet200Response() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingsGet200Response(List<Long> ids, Map<String, Link> links) {
    this.ids = ids;
    this.links = links;
  }

  public MeetingsGet200Response ids(List<Long> ids) {
    this.ids = ids;
    return this;
  }

  public MeetingsGet200Response addIdsItem(Long idsItem) {
    if (this.ids == null) {
      this.ids = new ArrayList<>();
    }
    this.ids.add(idsItem);
    return this;
  }

  /**
   * Get ids
   * @return ids
   */
  @NotNull 
  @Schema(name = "ids", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("ids")
  public List<Long> getIds() {
    return ids;
  }

  public void setIds(List<Long> ids) {
    this.ids = ids;
  }

  public MeetingsGet200Response links(Map<String, Link> links) {
    this.links = links;
    return this;
  }

  public MeetingsGet200Response putLinksItem(String key, Link linksItem) {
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
    MeetingsGet200Response meetingsGet200Response = (MeetingsGet200Response) o;
    return Objects.equals(this.ids, meetingsGet200Response.ids) &&
        Objects.equals(this.links, meetingsGet200Response.links);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ids, links);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingsGet200Response {\n");
    sb.append("    ids: ").append(toIndentedString(ids)).append("\n");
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

