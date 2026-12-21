package com.learn.api.payload;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class PatchBookingRequestPayloadUsingMap {

    public static Map<String, Object> patchBookingRequestPayload(){

        Map<String, Object> patchBookingMap = new HashMap<>();
        patchBookingMap.put("firstname", "Anandi");
        patchBookingMap.put("lastname", "Pankajkumar");
        return patchBookingMap;
    }
}
