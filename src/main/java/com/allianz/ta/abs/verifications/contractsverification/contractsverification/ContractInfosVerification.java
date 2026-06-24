package com.allianz.ta.abs.verifications.contractsverification.contractsverification;

import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.List;

public class ContractInfosVerification extends ApiVerification<ContractInfosVerification> {
  public ContractInfosVerification(Response response) {
    super(response);
  }

  public List<String> getContractLinks() {
    List<String> stringLinks = new ArrayList<>();
    Object links = JsonUtils.getFieldValueJsonPath(getResponseBody(), "$[*].contractLink");
    if (links instanceof JsonArray) {
      for (JsonElement link : (JsonArray) links) {
        stringLinks.add(link.getAsJsonObject().getAsString());
      }
    } else {
      stringLinks.add(links.toString());
    }
    return stringLinks;
  }
}
