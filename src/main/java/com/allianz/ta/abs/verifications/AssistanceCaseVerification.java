package com.allianz.ta.abs.verifications;

import com.allianz.exceptions.ResponseProcessingException;
import com.allianz.ta.abs.model.assistancecases.AbsAssistanceCasesResponseModel;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonParseException;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.testng.asserts.SoftAssert;

@Slf4j
public class AssistanceCaseVerification extends ApiVerification<AssistanceCaseVerification> {

  private AbsAssistanceCasesResponseModel responseModel;

  public AssistanceCaseVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
    try {
      responseModel =
          JsonUtils.deserialize(getResponseBody(), AbsAssistanceCasesResponseModel.class);
    } catch (JsonParseException exception) {
      throw new ResponseProcessingException(
          String.format(
              "Cannot deserialize response. Service has return %s status code. Response - %s",
              getResponse().getStatusCode(), getResponseBody()));
    }
  }

  public AssistanceCaseVerification checkAssistanceCaseExists(String id, String caseNumber) {
    log.info("Checking that the assistance case exists in ABS");
    SoftAssert softAssert = new SoftAssert();
    softAssert.assertEquals(responseModel.self, id, "'self' doesn't match");
    softAssert.assertEquals(responseModel.caseNumber, caseNumber, "'caseNumber' doesn't match");
    softAssert.assertAll();
    return this;
  }

  public AssistanceCaseVerification checkAssistanceCaseNumberExists(String caseNumber) {
    log.info("Checking that the assistance case number exists in ABS");
    Assertions.assertThat(responseModel.caseNumber)
        .withFailMessage("'caseNumber' doesn't match")
        .isEqualTo(caseNumber);
    return this;
  }
}
