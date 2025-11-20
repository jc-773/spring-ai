package org.springframework.ai.openai.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface Tool {
    @JsonProperty("type")
    String type();
}
