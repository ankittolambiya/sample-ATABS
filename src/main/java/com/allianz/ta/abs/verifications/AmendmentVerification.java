package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class AmendmentVerification extends ApiVerification<AmendmentVerification> {
  public AmendmentVerification(Response response) {
    super(response);
  }

  public String getApplicationId() {
    return getFieldJsonPath("$.contract");
  }
}
