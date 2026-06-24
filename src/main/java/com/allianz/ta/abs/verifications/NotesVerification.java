package com.allianz.ta.abs.verifications;

import com.allianz.ta.abs.model.notes.Note;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NotesVerification extends ApiVerification<NotesVerification> {
  private List<Note> notes;

  public NotesVerification(Response response) {
    super(response);
    checkUnexpectedErrorCodes();
    parseResponse(response);
  }

  private void parseResponse(Response response) {
    try {
      notes = JsonUtils.deserializeFromUnnamedArray(response.getBody().asString(), Note.class);
    } catch (Exception e) {
      log.error("Failed to parse response", e);
      throw new RuntimeException("Failed to parse response", e);
    }
  }

  public List<Note> getNotes() {
    return notes;
  }
}
