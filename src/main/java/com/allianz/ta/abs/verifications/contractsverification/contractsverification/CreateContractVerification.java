package com.allianz.ta.abs.verifications.contractsverification.contractsverification;

import com.allianz.service.contractcreationstrategy.IContractCreation;
import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CreateContractVerification extends ApiVerification<CreateContractVerification>
    implements IContractCreation {

  public CreateContractVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  @Override
  public String getPolicyNumber() {
    log.info("Extracting 'contractNumber'");
    return getResponse().jsonPath().get("contractNumber");
  }

  @Override
  public String getContractNumber() {
    log.info("Extracting 'externalContractNumber'");
    return getResponse().jsonPath().get("externalContractNumber");
  }

  public String getApplicationId() {
    log.info("Extracting 'externalContractNumber'");
    return getResponse().jsonPath().get("self");
  }
}
