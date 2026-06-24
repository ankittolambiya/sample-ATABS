package com.allianz.ta.abs.requests;

import static com.allianz.ta.abs.requests.AbsSharedRequest.Endpoints.DATA_LISTS;
import static com.allianz.ta.abs.requests.AbsSharedRequest.Endpoints.NOTES;
import static com.allianz.ta.abs.requests.AbsSharedRequest.Endpoints.PUBLICATION;
import static com.allianz.ta.abs.requests.AbsSharedRequest.Endpoints.WORKFLOWS;

import com.allianz.requests.services.backends.BaseApigeeRequest;
import com.allianz.ta.abs.verifications.DatalistVerification;
import com.allianz.ta.abs.verifications.NotesVerification;
import com.allianz.ta.abs.verifications.PublicationVerification;
import com.allianz.ta.abs.verifications.WorkflowVerification;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

@Slf4j
@EqualsAndHashCode(callSuper = true)
public class AbsSharedRequest extends BaseApigeeRequest {

  AbsSharedRequest(String clientIdProperty, String clientIdSecretProperty) {
    super(clientIdProperty, clientIdSecretProperty);
  }

  public WorkflowVerification createWorkflow(String body) {
    return new WorkflowVerification(post(WORKFLOWS, body));
  }

  public WorkflowVerification deleteWorkflow(String workflowId) {
    return new WorkflowVerification(
        delete(String.format("%s/%s", WORKFLOWS, workflowId), StringUtils.EMPTY));
  }

  public PublicationVerification postPublication(
      String body, String workflowId, Map<String, ?> cookies) {
    Response response =
        defaultPostSpecification()
            .cookies(cookies)
            .body(body)
            .post(String.format("%s/%s%s", WORKFLOWS, workflowId, PUBLICATION))
            .then()
            .extract()
            .response();
    return new PublicationVerification(response);
  }

  public DatalistVerification getDataLists(String dataListId) {
    log.info("Get datalist with id '{}'", dataListId);
    Response response = get(String.format("%s/%s", DATA_LISTS, dataListId));
    return new DatalistVerification(response);
  }

  public NotesVerification getNotes(String contractId) {
    Response response =
        RestAssured.given()
            .spec(requestSpecification)
            .accept(defaultContentType)
            .queryParam("contractId", contractId)
            .get(NOTES);

    return new NotesVerification(response);
  }

  protected static class Endpoints {

    protected static final String SHARED_RESOURCE_PATH = "/Shared/cisl2";
    protected static final String DATA_LISTS = SHARED_RESOURCE_PATH + "/datalists";
    protected static final String WORKFLOWS = SHARED_RESOURCE_PATH + "/workflows";
    protected static final String PUBLICATION = "/publication";
    protected static final String NOTES = SHARED_RESOURCE_PATH + "/notes";

    private Endpoints() {}
  }
}
