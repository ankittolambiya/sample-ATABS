package com.allianz.ta.abs.model.coreassginments;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@JsonIgnoreProperties(ignoreUnknown = true)
public class AbsCoreAssignmentsResponseModel {
  public String assignmentNumber;
  public String relatedClaim;
}
