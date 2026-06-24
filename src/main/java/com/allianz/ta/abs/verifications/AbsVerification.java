package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AbsVerification extends ApiVerification<AbsVerification> {

  public AbsVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  public String getContractNumber() {
    log.info("Extracting 'externalContractNumber'");
    return getResponse().jsonPath().get("externalContractNumber");
  }

  public String getContracts() {
    log.info("Extracting response body as string");
    return getResponseBody();
  }
}
