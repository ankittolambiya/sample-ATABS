package com.allianz.ta.abs.verifications;

import com.allianz.exceptions.ResponseProcessingException;
import com.allianz.ta.abs.model.coreassginments.AbsCoreAssignmentsResponseModel;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonParseException;
import io.restassured.response.Response;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;

@Slf4j
public class CoreAssignmentsVerification extends ApiVerification<CoreAssignmentsVerification> {

  private List<AbsCoreAssignmentsResponseModel> responseModel;

  public CoreAssignmentsVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
    try {
      responseModel =
          JsonUtils.deserializeFromUnnamedArray(
              getResponseBody(), AbsCoreAssignmentsResponseModel.class);
    } catch (JsonParseException exception) {
      throw new ResponseProcessingException(
          String.format(
              "Cannot deserialize response. Service has return %s status code. Response - %s",
              getResponse().getStatusCode(), getResponseBody()));
    }
  }

  public CoreAssignmentsVerification checkAssignmentExists(String assignmentNumber) {
    log.info("Checking that the assignment number exists in ABS");
    Assertions.assertThat(responseModel.get(0).assignmentNumber)
        .withFailMessage("'assignmentNumber' doesn't match")
        .isEqualTo(assignmentNumber);
    return this;
  }
}
