package com.allianz.ta.abs.verifications.partyverification;

import com.allianz.model.common.Address;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class AddressesVerification extends ApiVerification<AddressesVerification> {

  public AddressesVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  public String getSelf() {
    return getFieldJsonPath("$.self");
  }

  public List<String> getAddressSelf() {
    return getAddresses(address -> address.getAsJsonObject().get("self").getAsString());
  }

  public List<Address> getAddresses() {
    return getAddresses(
        address -> {
          Address parsedAddress =
              JsonUtils.deserialize(JsonUtils.serialize(address), Address.class);
          parsedAddress.state = null;
          return parsedAddress;
        });
  }

  private <T> List<T> getAddresses(Function<JsonElement, T> supplier) {
    List<T> addresses = new ArrayList<>();
    JsonArray responseAddresses =
        ((JsonArray) JsonUtils.getFieldValueJsonPath(getResponseBody(), "$.[*]"));
    for (JsonElement address : responseAddresses) {
      addresses.add(supplier.apply(address));
    }
    return addresses;
  }
}
