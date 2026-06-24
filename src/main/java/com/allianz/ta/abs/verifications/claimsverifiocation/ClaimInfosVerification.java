package com.allianz.ta.abs.verifications.claimsverifiocation;

import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class ClaimInfosVerification extends ApiVerification<ClaimsVerification> {
  public ClaimInfosVerification(Response response) {
    super(response);
  }

  public String getClaimId() {
    return JsonUtils.getFieldValueJsonPath(getResponseBody(), "$[0].claim").toString();
  }
}
