package com.allianz.ta.abs.verifications.claimsverifiocation;

import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonArray;
import io.restassured.response.Response;

public class ClaimsVerification extends ApiVerification<ClaimsVerification> {

  public ClaimsVerification(Response response) {
    super(response);
  }

  /**
   * For some reason $.documents is being parsed as JsonArray which first element is a true
   * JsonArray
   *
   * @return documents as JsonArray
   */
  public JsonArray getDocuments() {
    return (JsonArray)
        ((JsonArray) JsonUtils.getFieldValueJsonPath(getResponseBody(), "$.documents")).get(0);
  }
}
