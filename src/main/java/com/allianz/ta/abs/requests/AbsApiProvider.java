package com.allianz.ta.abs.requests;

import com.allianz.requests.IRequestProvider;

public class AbsApiProvider implements IRequestProvider {

  public static final String CLIENT_ID_PROPERTY_NAME = "apigee_client_id";
  public static final String CLIENT_SECRET_PROPERTY_NAME = "apigee_client_secret";

  public AbsTravelRequest getAbsContractsRequest() {
    return getRequest(new AbsTravelRequest(CLIENT_ID_PROPERTY_NAME, CLIENT_SECRET_PROPERTY_NAME));
  }

  public AbsRsaCislRequest getAbsRsaCislRequest() {
    return getRequest(new AbsRsaCislRequest(CLIENT_ID_PROPERTY_NAME, CLIENT_SECRET_PROPERTY_NAME));
  }

  public AbsSharedRequest getAbsSharedRequest() {
    return getRequest(new AbsSharedRequest(CLIENT_ID_PROPERTY_NAME, CLIENT_SECRET_PROPERTY_NAME));
  }
}
