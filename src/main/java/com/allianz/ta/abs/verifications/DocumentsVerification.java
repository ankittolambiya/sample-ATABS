package com.allianz.ta.abs.verifications;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DocumentsVerification extends ApiVerification<DocumentsVerification> {
  public DocumentsVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  public List<String> getFileNameList() {
    log.info("Extracting 'fileName'");
    return getResponse().jsonPath().getList("fileName");
  }

  public List<String> getSelfList() {
    log.info("Extracting 'self'");
    return getResponse().jsonPath().getList("self");
  }
}
