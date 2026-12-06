package com.gamevault.services;

import com.gamevault.api.RawgGameDTO;
import com.gamevault.api.RawgGameResponse;
import tools.jackson.databind.ObjectMapper;

public class JsonWorker {
    private final ObjectMapper objectMapper;

    public JsonWorker(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    public RawgGameDTO fromJson(String json) {
        RawgGameResponse responseApiObject = objectMapper.readValue(json, RawgGameResponse.class);
        return responseApiObject.results().getFirst();
    }


}
