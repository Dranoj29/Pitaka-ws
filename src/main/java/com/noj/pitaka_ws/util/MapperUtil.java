package com.noj.pitaka_ws.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import tools.jackson.databind.ObjectMapper;

public class MapperUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String toJson(Object obj) {
        if (obj == null) return null;
        return objectMapper.writeValueAsString(obj);
    }
}
