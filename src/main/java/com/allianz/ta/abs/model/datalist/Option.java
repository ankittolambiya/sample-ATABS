package com.allianz.ta.abs.model.datalist;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class Option {

  public String value;
  public String label;

  public Option(String value) {
    this.value = value;
  }
}
