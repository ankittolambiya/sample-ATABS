package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class TravelContractVerification extends ApiVerification<TravelContractVerification> {

  public TravelContractVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }
}
