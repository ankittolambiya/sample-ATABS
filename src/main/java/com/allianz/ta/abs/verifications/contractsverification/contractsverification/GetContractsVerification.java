package com.allianz.ta.abs.verifications.contractsverification.contractsverification;

import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonElement;
import io.restassured.response.Response;

public class GetContractsVerification extends ApiVerification<GetContractsVerification> {
  public GetContractsVerification(Response response) {
    super(response);
  }

  public String getPartySelf() {
    return getFieldJsonPath("$.parties[0].self");
  }

  public JsonElement getPaymentDataLink() {
    return JsonUtils.getJsonElement(getResponseBody(), "paymentDataLink");
  }
}
