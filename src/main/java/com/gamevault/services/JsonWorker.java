package com.gamevault.services;

import com.gamevault.api.RawgGameDTO;
import com.gamevault.api.RawgGameResponse;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

public class JsonWorker {
    private final ObjectMapper objectMapper;

    public JsonWorker(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    public List<RawgGameDTO> fromJson(String json) {
        RawgGameResponse responseApiObject = objectMapper.readValue(json, RawgGameResponse.class);
        if (!responseApiObject.results().isEmpty()){
            return responseApiObject.results();
        }
        return null;
    }


}
