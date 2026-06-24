package com.allianz.ta.abs.requests;

import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.CLAIMS;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.CLAIM_CLASSES;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.CLAIM_INFOS;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.CONTRACTS;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.CONTRACT_INFOS;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.DOCUMENTS;
import static com.allianz.ta.abs.requests.AbsTravelRequest.Endpoints.PARTIES;
import static java.util.Map.entry;

import com.allianz.requests.services.backends.BaseApigeeRequest;
import com.allianz.ta.abs.verifications.AbsVerification;
import com.allianz.ta.abs.verifications.AmendmentVerification;
import com.allianz.ta.abs.verifications.DocumentsVerification;
import com.allianz.ta.abs.verifications.ProcessTransitionVerification;
import com.allianz.ta.abs.verifications.claimsverifiocation.ClaimClassesVerification;
import com.allianz.ta.abs.verifications.claimsverifiocation.ClaimInfosVerification;
import com.allianz.ta.abs.verifications.claimsverifiocation.ClaimsVerification;
import com.allianz.ta.abs.verifications.contractsverification.contractsverification.ContractInfosVerification;
import com.allianz.ta.abs.verifications.contractsverification.contractsverification.CreateContractVerification;
import com.allianz.ta.abs.verifications.contractsverification.contractsverification.GetContractsVerification;
import com.allianz.ta.abs.verifications.partyverification.AddressesVerification;
import com.allianz.ta.abs.verifications.partyverification.ContactChannelsVerification;
import com.allianz.ta.abs.verifications.partyverification.PartyVerification;
import com.allianz.ta.abs.verifications.partyverification.PaymentsVerification;
import com.allianz.utils.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@EqualsAndHashCode(callSuper = true)
public class AbsTravelRequest extends BaseApigeeRequest {

  AbsTravelRequest(String clientIdProperty, String clientIdSecretProperty) {
    super(clientIdProperty, clientIdSecretProperty);
  }

  // ------------------------------ CONTRACTS ------------------------------

  public CreateContractVerification createContract(
      String jsonBody, Map<String, Object> queryParams, Map<String, ?> cookies) {
    Response response =
        defaultPostSpecification()
            .queryParams(queryParams)
            .cookies(cookies)
            .body(jsonBody)
            .post(CONTRACTS)
            .then()
            .extract()
            .response();
    return new CreateContractVerification(response);
  }

  public CreateContractVerification createContract(String jsonBody) {
    return createContract(jsonBody, new HashMap<>(), new HashMap<>());
  }

  public AbsVerification getContracts(Map<String, Object> queryParams) {
    return new AbsVerification(get(CONTRACTS, queryParams));
  }

  public AbsVerification getContracts(String policyNumber) {
    return getContracts(Map.ofEntries(entry("contractNumber", policyNumber), entry("phases", "3")));
  }

  public GetContractsVerification getContractByContractLink(
      String contractLink, List<String> resolveParams, Map<String, ?> queryParams) {
    Response response =
        RestAssured.given()
            .spec(requestSpecification)
            .accept(defaultContentType)
            .queryParam("resolve", resolveParams)
            .queryParams(queryParams)
            .get(String.format("%s/%s", CONTRACTS, contractLink));
    return new GetContractsVerification(response);
  }

  public GetContractsVerification getContractByContractLink(String contractLink) {
    return getContractByContractLink(
        contractLink,
        List.of("parties.roles", "externalReferences"),
        Map.ofEntries(entry("logicalSection", "VERTRAG")));
  }

  // ------------------------------ CONTRACT INFOS ------------------------------

  public ContractInfosVerification getContractInfos(String externalContractNumber) {
    return getContractInfos(
        Map.ofEntries(entry("contractNumber", externalContractNumber), entry("phases", 3)));
  }

  public ContractInfosVerification getContractInfos(Map<String, Object> queryParams) {
    return new ContractInfosVerification(get(CONTRACT_INFOS, queryParams));
  }

  public ContractInfosVerification getContractCoverage(
      String contractLink,
      String tariffModel,
      String riskClass,
      String productPackage,
      String coverageItem) {
    return new ContractInfosVerification(
        get(
            (String.format(
                Endpoints.BENEFIT_CATALOGUES,
                contractLink,
                tariffModel,
                riskClass,
                productPackage,
                coverageItem)),
            Map.ofEntries(entry("logicalSection", "V_GRP"))));
  }

  public ProcessTransitionVerification postProcessTransitions(
      String body, String applicationId, String workflowId, Map<String, ?> cookies) {
    Response response =
        defaultPostSpecification()
            .queryParam("workflowId", workflowId)
            .cookies(cookies)
            .body(body)
            .post(String.format("%s/%s/processtransition", CONTRACTS, applicationId))
            .then()
            .extract()
            .response();
    return new ProcessTransitionVerification(response);
  }

  // ------------------------------ PARTIES ------------------------------

  public PartyVerification createParty(String body, String workflow, Map<String, ?> cookies) {
    Response response =
        defaultPostSpecification()
            .queryParam("workflowId", workflow)
            .cookies(cookies)
            .body(body)
            .post(PARTIES)
            .then()
            .extract()
            .response();
    return new PartyVerification(response);
  }

  public PartyVerification createPerson(String body) {
    return new PartyVerification(post(PARTIES, body));
  }

  public PartyVerification getHolderContract(String policyNumber) {
    log.info("Get contract holder party by policyNumber - '{}'", policyNumber);
    String party = getContracts(policyNumber).getFieldJsonPath("$[0].contractHolders[0].self");
    return getParty(party, Collections.emptyMap());
  }

  public AddressesVerification getHolderAddresses(String policyNumber) {
    log.info("Get contract holder addresses by policyNumber - '{}'", policyNumber);
    String party = getContracts(policyNumber).getFieldJsonPath("$[0].contractHolders[0].self");
    return getAddresses(party);
  }

  public ContactChannelsVerification getHolderContactChannels(String policyNumber) {
    log.info("Get contract holder contact channels by policyNumber - '{}'", policyNumber);
    String party = getContracts(policyNumber).getFieldJsonPath("$[0].contractHolders[0].self");
    return getContactChannels(party);
  }

  public GetContractsVerification getTravelContractByPolicyNumber(String policyNumber) {
    String contractLink =
        JsonUtils.getFieldValueJsonPath(getContracts(policyNumber).getResponseBody(), "$[0].self")
            .toString();
    return getContractByContractLink(contractLink);
  }

  public PartyVerification getParty(String holderSelf, Map<String, Object> queryParams) {
    log.info(
        "Get contract holder party by holderSelf - '{}' with queryParams - '{}'",
        holderSelf,
        queryParams);
    Response response = get(String.format("%s/%s", PARTIES, holderSelf), queryParams);
    return new PartyVerification(response);
  }

  public PaymentsVerification createPartyPaymentData(String partyId, String body) {
    log.info("Create payment data on a party - '{}'", partyId);
    Response response = post(String.format("%s/%s/paymentdatalist", PARTIES, partyId), body);
    return new PaymentsVerification(response);
  }

  private AddressesVerification getAddresses(String holderSelf) {
    log.info("Get contract holder addresses by holderSelf - '{}'", holderSelf);
    Response response = get(String.format("%s/%s/addresses", PARTIES, holderSelf));
    return new AddressesVerification(response);
  }

  private ContactChannelsVerification getContactChannels(String holderSelf) {
    log.info("Get contract holder emails by holderSelf - '{}'", holderSelf);
    Response response = get(String.format("%s/%s/contactchannels", PARTIES, holderSelf));
    return new ContactChannelsVerification(response);
  }

  // ------------------------------ CLAIMS ------------------------------

  public ClaimsVerification createClaim(String body) {
    return new ClaimsVerification(post(CLAIMS, body, defaultContentType, defaultContentType));
  }

  public ClaimClassesVerification getClaimClasses(Map<String, Object> queryParams) {
    return new ClaimClassesVerification(get(CLAIM_CLASSES, queryParams));
  }

  public ClaimsVerification getClaims(String claimNumber) {
    return new ClaimsVerification(
        get(String.format("%s/%s", CLAIMS, claimNumber), Map.of("resolve", "*")));
  }

  public ClaimInfosVerification getClaimInfos(String claimNumber) {
    return new ClaimInfosVerification(get(CLAIM_INFOS, Map.of("claimNumber", claimNumber)));
  }

  // ------------------------------ DOCUMENTS ------------------------------

  public DocumentsVerification getDocuments(String contractId) {
    return new DocumentsVerification(get(DOCUMENTS, Map.of("contractId", contractId)));
  }

  public DocumentsVerification getDocumentsFromAssistanceCase(String assistanceCaseId) {
    return new DocumentsVerification(get(DOCUMENTS, Map.of("assistanceCaseId", assistanceCaseId)));
  }

  // ------------------------------ AMENDMENTS ------------------------------

  public AmendmentVerification createAmendment(
      String body, String workflowId, String contractLink, Map<String, ?> cookies) {
    Response response =
        defaultPostSpecification()
            .queryParam("workflowId", workflowId)
            .cookies(cookies)
            .body(body)
            .post(String.format("%s/%s/amendments", CONTRACTS, contractLink))
            .then()
            .extract()
            .response();
    return new AmendmentVerification(response);
  }

  protected static class Endpoints {

    protected static final String TRAVEL_RESOURCE_PATH = "/Travel/cisl2";
    protected static final String CONTRACTS = TRAVEL_RESOURCE_PATH + "/contracts";
    protected static final String BENEFIT_CATALOGUES =
        CONTRACTS
            + "/%s/tariffmodels/%s/riskclasses/%s/productpackages/%s/coverages/%s/benefitcatalogues";
    protected static final String PARTIES = TRAVEL_RESOURCE_PATH + "/parties";
    protected static final String CLAIMS = TRAVEL_RESOURCE_PATH + "/claims";
    protected static final String CLAIM_CLASSES = TRAVEL_RESOURCE_PATH + "/claimclasses";
    protected static final String CLAIM_INFOS = TRAVEL_RESOURCE_PATH + "/claiminfos";
    protected static final String CONTRACT_INFOS = TRAVEL_RESOURCE_PATH + "/contractinfos";
    protected static final String DOCUMENTS = TRAVEL_RESOURCE_PATH + "/documents";

    private Endpoints() {}
  }
}
