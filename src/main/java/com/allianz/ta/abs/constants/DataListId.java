package com.allianz.ta.abs.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum DataListId {
  CLASS_PRODUCT_TYPE("com.cislapi.coreinsurance.core.datalists.ClassProductType"),
  INCIDENT_TYPE("com.cislapi.coreinsurance.core.datalists.AssistanceCaseCause"),
  INCIDENT_FAULT("com.cislapi.coreinsurance.core.datalists.AssistanceCaseSubCause"),
  COUNTRY_CODE("com.cislapi.coreinsurance.core.datalists.CountryCode"),
  NOTE_CATEGORIZATION("com.cislapi.coreinsurance.core.datalists.NoteCategorization"),
  PERSONAL_TITLE("com.cislapi.coreinsurance.core.datalists.PersonalTitle"),
  DEGREE("com.cislapi.coreinsurance.core.datalists.Degree"),
  DOCUMENT_TYPE("com.cislapi.coreinsurance.core.datalists.DocumentType");

  private final String id;
}
