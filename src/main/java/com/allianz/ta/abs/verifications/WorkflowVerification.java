package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class WorkflowVerification extends ApiVerification<WorkflowVerification> {

  public WorkflowVerification(Response response) {
    super(response);
  }

  public String getWorkflowId() {
    return getFieldJsonPath("$.self");
  }
}
