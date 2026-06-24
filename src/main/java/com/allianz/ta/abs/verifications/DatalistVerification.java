package com.allianz.ta.abs.verifications;

import static org.testng.Assert.assertFalse;

import com.allianz.exceptions.ResponseProcessingException;
import com.allianz.ta.abs.model.datalist.ABSDataListResponseModel;
import com.allianz.ta.abs.model.datalist.Option;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DatalistVerification extends ApiVerification<DatalistVerification> {

  private ABSDataListResponseModel dataList;

  public DatalistVerification(Response response) {
    super(response);
    dataList = JsonUtils.deserialize(getResponseBody(), ABSDataListResponseModel.class);
    checkUnexpectedErrorCodes();
  }

  public DatalistVerification checkDataListNotContainsValue(String value) {
    log.info("Checking that the data list doesn't contain {}", value);
    boolean isFound = dataList.options.contains(new Option(value));
    assertFalse(isFound, String.format("The value %s is found in data list: %s", value, dataList));
    return this;
  }

  public String getRandomDataListValue() {
    return dataList.options.stream()
        .map(it -> it.value)
        .findAny()
        .orElseThrow(() -> new ResponseProcessingException("The data list is empty"));
  }

  /**
   * Returns a random label or value from datalist.
   *
   * @param byLabel if true then returns a 'label', otherwise returns a 'value' as a degree code
   * @return randomly selected label or value
   */
  public String getRandomDatalistItem(boolean byLabel) {
    List<Option> options = dataList.options;
    if (options == null || options.isEmpty()) {
      throw new ResponseProcessingException("The data list is empty");
    }

    @SuppressWarnings("java:S2245")
    Option randomOpt = options.get(ThreadLocalRandom.current().nextInt(options.size()));
    return byLabel ? randomOpt.label : randomOpt.value;
  }

  public ABSDataListResponseModel getDataList() {
    return dataList;
  }

  public String getLabelByValue(String value) {
    return dataList.options.stream()
        .filter(option -> option.value.equals(value))
        .map(option -> option.label)
        .findFirst()
        .orElse(null);
  }

  public String getValueByLabel(String label) {
    return dataList.options.stream()
        .filter(option -> option.label.equals(label))
        .map(option -> option.value)
        .findFirst()
        .orElse(null);
  }
}
