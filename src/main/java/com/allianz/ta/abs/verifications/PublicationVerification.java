package com.allianz.ta.abs.verifications;

import com.allianz.service.contractcreationstrategy.IContractCreation;
import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class PublicationVerification extends ApiVerification<PublicationVerification>
    implements IContractCreation {
  public PublicationVerification(Response response) {
    super(response);
  }

  @Override
  public String getPolicyNumber() {
    return getFieldJsonPath("$.contractNumbers[0]");
  }

  @Override
  public String getContractNumber() {
    return null;
  }
}
