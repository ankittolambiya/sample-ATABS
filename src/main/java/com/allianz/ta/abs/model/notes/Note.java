package com.allianz.ta.abs.model.notes;

import lombok.Getter;

@Getter
public class Note {
  private String classId;
  private String categorization;
  private String creationDateTime;
  private String creator;
  private String origin;
  private String partyLink;
  private String self;
  private String summaryText;
  private String text;
  private Validity validity;
}
