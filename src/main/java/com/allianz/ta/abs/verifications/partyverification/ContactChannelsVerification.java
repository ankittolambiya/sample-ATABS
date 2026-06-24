package com.allianz.ta.abs.verifications.partyverification;

import com.allianz.constants.requestenums.PhoneTypes;
import com.allianz.model.common.Email;
import com.allianz.model.common.PhoneNumber;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.List;

public class ContactChannelsVerification extends ApiVerification<ContactChannelsVerification> {

  public ContactChannelsVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
  }

  public List<Email> getEmails() {
    List<Email> emails = new ArrayList<>();
    JsonArray contractChannels =
        ((JsonArray) JsonUtils.getFieldValueJsonPath(getResponseBody(), "$.[*]"));
    for (JsonElement channel : contractChannels) {
      if (channel.getAsJsonObject().get("classId").getAsString().contains("EmailChannel")) {
        emails.add(JsonUtils.deserialize(JsonUtils.serialize(channel), Email.class));
      }
    }
    return emails;
  }

  public List<PhoneNumber> getPhoneNumbers() {
    List<PhoneNumber> phoneNumbers = new ArrayList<>();
    JsonArray contractChannels =
        ((JsonArray) JsonUtils.getFieldValueJsonPath(getResponseBody(), "$.[*]"));
    for (JsonElement channel : contractChannels) {
      JsonObject jsonObject = channel.getAsJsonObject();
      if (jsonObject.get("classId").getAsString().contains("PhoneChannel")) {
        String phoneNumber =
            jsonObject.get("phoneNumber") != null
                ? jsonObject.get("phoneNumber").getAsString()
                : null;
        String prefix =
            jsonObject.get("countryPrefix") != null
                ? jsonObject.get("countryPrefix").getAsString()
                : null;
        phoneNumber = prefix + phoneNumber;
        JsonElement phoneChannelTypeObject = jsonObject.get("contactChannelType");
        PhoneTypes phoneType =
            phoneChannelTypeObject != null
                ? PhoneTypes.parseByInternalName(phoneChannelTypeObject.getAsString())
                : null;
        String phoneTypeString = phoneType != null ? phoneType.getBfiName() : null;
        phoneNumbers.add(new PhoneNumber(phoneNumber, phoneTypeString));
      }
    }
    return phoneNumbers;
  }
}
