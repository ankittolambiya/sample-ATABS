package com.allianz.ta.abs.verifications.claimsverifiocation;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class ClaimClassesVerification extends ApiVerification<ClaimsVerification> {
  public ClaimClassesVerification(Response response) {
    super(response);
  }

  public String getSelf(int index) {
    return getFieldJsonPath(String.format("[%d].self", index));
  }

  public String getLossTypesSelf(int entryIndex, int lossTypeIndex) {
    return getFieldJsonPath(String.format("[%d].lossTypes[%d].self", entryIndex, lossTypeIndex));
  }

  public String getLossCausesIndex(int entryIndex, int lossTypeIndex, int lossCausesIndex) {
    return getFieldJsonPath(
        String.format(
            "[%d].lossTypes[%d].lossCauses[%d].self", entryIndex, lossTypeIndex, lossCausesIndex));
  }
}
