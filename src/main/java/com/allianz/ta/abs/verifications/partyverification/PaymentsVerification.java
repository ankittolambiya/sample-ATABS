package com.allianz.ta.abs.verifications.partyverification;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class PaymentsVerification extends ApiVerification<PaymentsVerification> {

  public PaymentsVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  public String getSelf() {
    return getFieldJsonPath("$.self");
  }
}
