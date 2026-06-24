package com.allianz.ta.abs.requests;

import static com.allianz.ta.abs.requests.AbsRsaCislRequest.Endpoints.ASSISTANCE_CASES;
import static com.allianz.ta.abs.requests.AbsRsaCislRequest.Endpoints.CORE_ASSIGNMENTS;

import com.allianz.requests.services.backends.BaseApigeeRequest;
import com.allianz.ta.abs.verifications.AssistanceCaseVerification;
import com.allianz.ta.abs.verifications.CoreAssignmentsVerification;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.Collections;
import java.util.Map;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class AbsRsaCislRequest extends BaseApigeeRequest {

  AbsRsaCislRequest(String clientIdProperty, String clientIdSecretProperty) {
    super(clientIdProperty, clientIdSecretProperty);
  }

  public AssistanceCaseVerification getAssistanceCase(String assistanceCase) {
    Response response = get(String.format("%s/%s", ASSISTANCE_CASES, assistanceCase));
    return new AssistanceCaseVerification(response);
  }

  public AssistanceCaseVerification getAssistanceCase(
      String assistanceCase, Map<String, Object> headers) {
    Response response =
        get(
            String.format("%s/%s", ASSISTANCE_CASES, assistanceCase),
            headers,
            Collections.emptyMap());
    return new AssistanceCaseVerification(response);
  }

  public CoreAssignmentsVerification getCoreAssignment(String assistanceCaseId) {
    Response response =
        RestAssured.given()
            .spec(requestSpecification)
            .queryParam("assistanceCaseId", assistanceCaseId)
            .get(CORE_ASSIGNMENTS)
            .andReturn();
    return new CoreAssignmentsVerification(response);
  }

  protected static class Endpoints {

    protected static final String RSA_RESOURCE_PATH = "/RSA/cisl2";
    protected static final String ASSISTANCE_CASES = RSA_RESOURCE_PATH + "/assistancecases";
    protected static final String CORE_ASSIGNMENTS = RSA_RESOURCE_PATH + "/coreassignments";

    private Endpoints() {}
  }
}
