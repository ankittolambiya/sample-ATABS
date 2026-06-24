package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class ProcessTransitionVerification extends ApiVerification<ProcessTransitionVerification> {

  public ProcessTransitionVerification(Response response) {
    super(response);
  }
}
